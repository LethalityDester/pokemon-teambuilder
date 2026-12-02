package com.teambuilder.engine;

import com.teambuilder.data.PokemonDatabase;
import com.teambuilder.model.GameInfo;
import com.teambuilder.model.GymLeader;
import com.teambuilder.model.Pokemon;
import com.teambuilder.model.PokemonType;

import java.util.*;

public class TeamGenerator {
    private static final Random RNG = new Random();

    public static List<Pokemon> generateTeam(GameInfo game, List<Integer> lockedIds,
                                             String starterPref, boolean includeLegendaries,
                                             String style) {
        List<Pokemon> pool = new ArrayList<>();
        for (Pokemon p : PokemonDatabase.getByGame(game.getId())) {
            if (!includeLegendaries && p.isLegendary()) continue;
            pool.add(p);
        }

        List<Pokemon> team = new ArrayList<>();
        Set<Integer> usedIds = new HashSet<>();

        // 1. Add locked Pokémon first (up to 6)
        if (lockedIds != null) {
            for (Integer id : lockedIds) {
                if (team.size() >= 6) break;
                Pokemon p = PokemonDatabase.getById(id);
                if (p != null && p.getGames().contains(game.getId()) && usedIds.add(id)) {
                    team.add(p);
                }
            }
        }

        // 2. If no starter in locked team and user requested a starter, pick one (prioritizing game's native starters)
        boolean hasStarter = team.stream().anyMatch(Pokemon::isStarter);
        if (!hasStarter && team.size() < 6 && !"NONE".equalsIgnoreCase(starterPref)) {
            List<Pokemon> nativeStarters = new ArrayList<>();
            List<Pokemon> otherStarters = new ArrayList<>();
            Set<Integer> nativeIds = new HashSet<>(game.getNativeStarterIds());
            for (Pokemon p : pool) {
                if (!p.isStarter() || usedIds.contains(p.getId())) continue;
                boolean matchesPref = "ANY".equalsIgnoreCase(starterPref) || starterPref == null || starterPref.isBlank();
                if (!matchesPref) {
                    PokemonType prefType = PokemonType.fromName(starterPref);
                    matchesPref = prefType != null && p.hasType(prefType, game.hasFairyType());
                }
                if (matchesPref) {
                    if (nativeIds.contains(p.getId())) nativeStarters.add(p);
                    else otherStarters.add(p);
                }
            }
            List<Pokemon> starterCandidates = !nativeStarters.isEmpty() ? nativeStarters : otherStarters;
            if (!starterCandidates.isEmpty()) {
                Pokemon chosen = starterCandidates.get(RNG.nextInt(starterCandidates.size()));
                team.add(chosen);
                usedIds.add(chosen.getId());
            }
        }

        // 3. Iteratively pick the best synergistic candidate until 6 members
        while (team.size() < 6) {
            List<ScoredCandidate> candidates = new ArrayList<>();
            for (Pokemon candidate : pool) {
                if (usedIds.contains(candidate.getId())) continue;
                // Avoid picking multiple starters unless pool is tiny
                if (candidate.isStarter() && team.stream().anyMatch(Pokemon::isStarter) && pool.size() > 15) {
                    continue;
                }
                double score = scoreCandidate(candidate, team, game, style);
                candidates.add(new ScoredCandidate(candidate, score));
            }
            if (candidates.isEmpty()) break;

            candidates.sort((a, b) -> Double.compare(b.score, a.score));

            // Pick among top candidates with slight randomness so each click creates fresh great teams
            int topK = "RANDOM".equalsIgnoreCase(style) ? Math.min(12, candidates.size()) : Math.min(4, candidates.size());
            Pokemon chosen = candidates.get(RNG.nextInt(topK)).pokemon;
            team.add(chosen);
            usedIds.add(chosen.getId());
        }

        return team;
    }

    private static double scoreCandidate(Pokemon cand, List<Pokemon> current, GameInfo game, String style) {
        boolean hasFairy = game.hasFairyType();
        double score = 0.0;

        // A. Type diversity: strongly penalize repeating types already in team
        PokemonType c1 = cand.getEffectiveType1(hasFairy);
        PokemonType c2 = cand.getEffectiveType2(hasFairy);
        int overlap = 0;
        for (Pokemon p : current) {
            if (p.hasType(c1, hasFairy)) overlap++;
            if (c2 != null && p.hasType(c2, hasFairy)) overlap++;
        }
        score -= overlap * 26.0;
        if (c2 != null) score += 6.0; // Dual types provide richer coverage

        // B. Defensive synergy: reward resisting weaknesses of current team, penalize stacking weaknesses
        List<PokemonType> activeTypes = TypeChart.getActiveTypes(hasFairy);
        for (PokemonType atk : activeTypes) {
            int teamWeak = 0;
            int teamResist = 0;
            for (Pokemon p : current) {
                double m = TypeChart.getDefensiveMultiplier(atk, p, hasFairy);
                if (m > 1.0) teamWeak++;
                else if (m < 1.0) teamResist++;
            }
            double candMult = TypeChart.getDefensiveMultiplier(atk, cand, hasFairy);
            if (candMult > 1.0) {
                if (teamWeak >= 2) score -= 18.0;
                else if (teamWeak == 1) score -= 4.0;
                if (candMult >= 4.0) score -= 5.0;
            } else if (candMult == 0.0) {
                score += (teamWeak >= 1) ? 14.0 : 5.0;
            } else if (candMult < 1.0) {
                if (teamWeak >= 1 && teamResist == 0) score += 9.0;
                else if (teamWeak >= 2) score += 7.0;
            }
        }

        // C. Offensive coverage gain against uncovered types & game's Gym Leaders / Champion
        for (PokemonType def : activeTypes) {
            boolean alreadyCovered = current.stream().anyMatch(p -> TeamAnalysis.canHitSuperEffective(p, def, hasFairy));
            if (!alreadyCovered && TeamAnalysis.canHitSuperEffective(cand, def, hasFairy)) {
                score += 11.0;
            }
        }
        for (GymLeader boss : game.getBosses()) {
            long currentCounters = current.stream()
                    .filter(p -> TeamAnalysis.canHitSuperEffective(p, boss.specialtyType(), hasFairy))
                    .count();
            if (currentCounters < 2 && TeamAnalysis.canHitSuperEffective(cand, boss.specialtyType(), hasFairy)) {
                score += 8.0;
            }
        }

        // D. Physical / Special balance
        long phys = current.stream().filter(p -> p.getAtk() >= p.getSpa()).count();
        long spec = current.size() - phys;
        boolean candPhys = cand.getAtk() >= cand.getSpa();
        if (phys > spec + 1 && !candPhys) score += 12.0;
        if (spec > phys + 1 && candPhys) score += 12.0;

        // E. Style-specific weighting
        String st = style == null ? "BALANCED" : style.toUpperCase();
        switch (st) {
            case "OFFENSIVE" -> {
                score += (Math.max(cand.getAtk(), cand.getSpa()) * 0.25) + (cand.getSpe() * 0.22);
            }
            case "DEFENSIVE" -> {
                score += (cand.getHp() * 0.20) + (cand.getDef() * 0.18) + (cand.getSpd() * 0.18);
            }
            case "RANDOM" -> {
                score += RNG.nextDouble() * 45.0;
            }
            default -> { // BALANCED
                score += cand.getBst() * 0.06;
                // Slight bonus for having at least one fast and one bulky member
                boolean hasTank = current.stream().anyMatch(p -> "Tanque".equals(p.getRole()));
                boolean hasFast = current.stream().anyMatch(p -> p.getSpe() >= 100);
                if (!hasTank && "Tanque".equals(cand.getRole())) score += 10.0;
                if (!hasFast && cand.getSpe() >= 100) score += 10.0;
            }
        }

        // Small jitter for variety
        score += RNG.nextDouble() * 6.0;
        return score;
    }

    private record ScoredCandidate(Pokemon pokemon, double score) {}
}
