package com.teambuilder.engine;

import com.teambuilder.model.GameInfo;
import com.teambuilder.model.GymLeader;
import com.teambuilder.model.Move;
import com.teambuilder.model.Pokemon;
import com.teambuilder.model.PokemonType;

import java.util.*;

public class TeamAnalysis {
    public record TypeDefenseSummary(PokemonType type, int weakCount, int quadWeakCount,
                                     int resistCount, int immuneCount) {}

    public record BossMatchup(String bossName, String title, PokemonType specialtyType,
                              int counters, int weakMembers, String rating) {}

    public record Result(
            int synergyScore,
            String grade,
            int avgBst,
            int avgHp, int avgAtk, int avgDef, int avgSpa, int avgSpd, int avgSpe,
            int physicalCount,
            int specialCount,
            List<TypeDefenseSummary> defense,
            Map<PokemonType, Integer> offenseCoverage,
            List<BossMatchup> bossMatchups,
            List<String> recommendations
    ) {}

    public static Result analyze(List<Pokemon> team, GameInfo game) {
        boolean hasFairy = game.hasFairyType();
        List<PokemonType> activeTypes = TypeChart.getActiveTypes(hasFairy);

        List<TypeDefenseSummary> defenseList = new ArrayList<>();
        Map<PokemonType, Integer> offenseMap = new LinkedHashMap<>();
        List<BossMatchup> bossList = new ArrayList<>();
        List<String> recs = new ArrayList<>();

        if (team == null || team.isEmpty()) {
            for (PokemonType t : activeTypes) {
                defenseList.add(new TypeDefenseSummary(t, 0, 0, 0, 0));
                offenseMap.put(t, 0);
            }
            for (GymLeader boss : game.getBosses()) {
                bossList.add(new BossMatchup(boss.name(), boss.title(), boss.specialtyType(), 0, 0, "Sin equipo"));
            }
            recs.add("Añade Pokémon manualmente o pulsa 'Auto-Generar Equipo' para crear un equipo optimizado para " + game.getName() + ".");
            return new Result(0, "-", 0, 0, 0, 0, 0, 0, 0, 0, 0, defenseList, offenseMap, bossList, recs);
        }

        // Defensive breakdown
        int severeWeaknesses = 0;
        List<String> stackedWeakTypes = new ArrayList<>();
        for (PokemonType atkType : activeTypes) {
            int weak = 0, quad = 0, resist = 0, immune = 0;
            for (Pokemon p : team) {
                double mult = TypeChart.getDefensiveMultiplier(atkType, p, hasFairy);
                if (mult == 0.0) immune++;
                else if (mult < 1.0) resist++;
                else if (mult >= 4.0) { weak++; quad++; }
                else if (mult > 1.0) weak++;
            }
            defenseList.add(new TypeDefenseSummary(atkType, weak, quad, resist, immune));
            if (weak >= 3 && (resist + immune) == 0) {
                severeWeaknesses += 2;
                stackedWeakTypes.add(atkType.getDisplayName());
            } else if (weak >= 3) {
                severeWeaknesses += 1;
                stackedWeakTypes.add(atkType.getDisplayName());
            }
        }

        // Offensive coverage (STAB + damaging moves)
        int coveredTypes = 0;
        List<String> uncoveredTypes = new ArrayList<>();
        for (PokemonType defType : activeTypes) {
            int seCount = 0;
            for (Pokemon p : team) {
                if (canHitSuperEffective(p, defType, hasFairy)) {
                    seCount++;
                }
            }
            offenseMap.put(defType, seCount);
            if (seCount > 0) coveredTypes++;
            else uncoveredTypes.add(defType.getDisplayName());
        }

        // Boss matchups
        int favorableBosses = 0;
        List<String> hardBosses = new ArrayList<>();
        for (GymLeader boss : game.getBosses()) {
            PokemonType bType = boss.specialtyType();
            int counters = 0;
            int weakMembers = 0;
            for (Pokemon p : team) {
                if (canHitSuperEffective(p, bType, hasFairy)) counters++;
                if (TypeChart.getDefensiveMultiplier(bType, p, hasFairy) > 1.0) weakMembers++;
            }
            String rating;
            if (counters >= 2 && weakMembers <= 2) {
                rating = "Favorable";
                favorableBosses++;
            } else if (counters >= 1 && weakMembers <= 3) {
                rating = "Equilibrado";
                favorableBosses++;
            } else {
                rating = "Difícil";
                hardBosses.add(boss.name() + " (" + bType.getDisplayName() + ")");
            }
            bossList.add(new BossMatchup(boss.name(), boss.title(), bType, counters, weakMembers, rating));
        }

        // Stats & Physical/Special split
        int sumBst = 0, sumHp = 0, sumAtk = 0, sumDef = 0, sumSpa = 0, sumSpd = 0, sumSpe = 0;
        int phys = 0, spec = 0;
        Set<PokemonType> uniqueTypes = new HashSet<>();
        int duplicateTypeCount = 0;
        Map<PokemonType, Integer> typeFreq = new EnumMap<>(PokemonType.class);

        for (Pokemon p : team) {
            sumBst += p.getBst();
            sumHp += p.getHp();
            sumAtk += p.getAtk();
            sumDef += p.getDef();
            sumSpa += p.getSpa();
            sumSpd += p.getSpd();
            sumSpe += p.getSpe();
            if (p.getAtk() >= p.getSpa()) phys++; else spec++;

            PokemonType t1 = p.getEffectiveType1(hasFairy);
            PokemonType t2 = p.getEffectiveType2(hasFairy);
            if (!uniqueTypes.add(t1)) duplicateTypeCount++;
            typeFreq.merge(t1, 1, Integer::sum);
            if (t2 != null) {
                if (!uniqueTypes.add(t2)) duplicateTypeCount++;
                typeFreq.merge(t2, 1, Integer::sum);
            }
        }

        int n = team.size();
        int avgBst = sumBst / n;
        int avgHp = sumHp / n;
        int avgAtk = sumAtk / n;
        int avgDef = sumDef / n;
        int avgSpa = sumSpa / n;
        int avgSpd = sumSpd / n;
        int avgSpe = sumSpe / n;

        // Calculate synergy score (0 - 100)
        double score = 0;
        // 1. Offensive coverage (up to 35 pts)
        score += 35.0 * ((double) coveredTypes / activeTypes.size());
        // 2. Boss readiness (up to 25 pts)
        if (!game.getBosses().isEmpty()) {
            score += 25.0 * ((double) favorableBosses / game.getBosses().size());
        } else {
            score += 25.0;
        }
        // 3. Defensive balance (up to 20 pts)
        score += Math.max(0.0, 20.0 - severeWeaknesses * 5.0);
        // 4. Type diversity & team completeness (up to 12 pts)
        double completeness = Math.min(1.0, n / 6.0);
        double diversity = Math.max(0.0, 12.0 - duplicateTypeCount * 3.0);
        score += diversity * completeness;
        // 5. Physical / Special balance (up to 8 pts)
        if (n >= 2) {
            int diff = Math.abs(phys - spec);
            score += Math.max(0.0, 8.0 - Math.max(0, diff - 2) * 3.0);
        }

        int finalScore = (int) Math.round(Math.max(0, Math.min(100, score)));
        String grade = finalScore >= 90 ? "S" : finalScore >= 80 ? "A" : finalScore >= 68 ? "B" : finalScore >= 52 ? "C" : "D";

        // Recommendations in Spanish
        if (n < 6) {
            recs.add("Tu equipo tiene " + n + "/6 Pokémon. Completa los " + (6 - n) + " huecos restantes o usa 'Auto-Generar' para rellenarlos.");
        }
        if (!stackedWeakTypes.isEmpty()) {
            recs.add("Debilidad acumulada frente a: " + String.join(", ", stackedWeakTypes.subList(0, Math.min(3, stackedWeakTypes.size()))) + ". Conviene añadir una resistencia o inmunidad.");
        }
        if (!uncoveredTypes.isEmpty()) {
            recs.add("Falta cobertura supereficaz contra: " + String.join(", ", uncoveredTypes.subList(0, Math.min(4, uncoveredTypes.size()))) + ".");
        }
        if (n >= 4 && (phys == 0 || spec == 0)) {
            recs.add(phys == 0 ? "Todo tu equipo es Especial; añade al menos un atacante Físico." : "Todo tu equipo es Físico; añade al menos un atacante Especial.");
        }
        if (!hardBosses.isEmpty()) {
            recs.add("Combates complicados en " + game.getName() + ": " + String.join(", ", hardBosses.subList(0, Math.min(3, hardBosses.size()))) + ".");
        }
        if (recs.isEmpty()) {
            recs.add("¡Excelente sinergia! Tu equipo cubre casi todos los tipos y está listo para conquistar " + game.getRegion() + ".");
        }

        return new Result(finalScore, grade, avgBst, avgHp, avgAtk, avgDef, avgSpa, avgSpd, avgSpe,
                phys, spec, defenseList, offenseMap, bossList, recs);
    }

    public static boolean canHitSuperEffective(Pokemon p, PokemonType targetType, boolean hasFairy) {
        PokemonType t1 = p.getEffectiveType1(hasFairy);
        PokemonType t2 = p.getEffectiveType2(hasFairy);
        if (TypeChart.getEffectiveness(t1, targetType, hasFairy) > 1.0) return true;
        if (t2 != null && TypeChart.getEffectiveness(t2, targetType, hasFairy) > 1.0) return true;
        for (Move mv : p.getMoves()) {
            if (mv.power() > 0) {
                PokemonType mType = (!hasFairy && mv.type() == PokemonType.HADA) ? PokemonType.NORMAL : mv.type();
                if (TypeChart.getEffectiveness(mType, targetType, hasFairy) > 1.0) {
                    return true;
                }
            }
        }
        return false;
    }
}
