package com.teambuilder.engine;

import com.teambuilder.model.Pokemon;
import com.teambuilder.model.PokemonType;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static com.teambuilder.model.PokemonType.*;

public class TypeChart {
    private static final Map<PokemonType, Map<PokemonType, Double>> CHART_GEN6 = new EnumMap<>(PokemonType.class);

    static {
        for (PokemonType atk : PokemonType.values()) {
            CHART_GEN6.put(atk, new EnumMap<>(PokemonType.class));
        }

        // NORMAL
        set(NORMAL, ROCA, 0.5); set(NORMAL, ACERO, 0.5); set(NORMAL, FANTASMA, 0.0);

        // FUEGO
        set(FUEGO, FUEGO, 0.5); set(FUEGO, AGUA, 0.5); set(FUEGO, PLANTA, 2.0);
        set(FUEGO, HIELO, 2.0); set(FUEGO, BICHO, 2.0); set(FUEGO, ROCA, 0.5);
        set(FUEGO, DRAGON, 0.5); set(FUEGO, ACERO, 2.0);

        // AGUA
        set(AGUA, FUEGO, 2.0); set(AGUA, AGUA, 0.5); set(AGUA, PLANTA, 0.5);
        set(AGUA, TIERRA, 2.0); set(AGUA, ROCA, 2.0); set(AGUA, DRAGON, 0.5);

        // PLANTA
        set(PLANTA, FUEGO, 0.5); set(PLANTA, AGUA, 2.0); set(PLANTA, PLANTA, 0.5);
        set(PLANTA, VENENO, 0.5); set(PLANTA, TIERRA, 2.0); set(PLANTA, VOLADOR, 0.5);
        set(PLANTA, BICHO, 0.5); set(PLANTA, ROCA, 2.0); set(PLANTA, DRAGON, 0.5);
        set(PLANTA, ACERO, 0.5);

        // ELECTRICO
        set(ELECTRICO, AGUA, 2.0); set(ELECTRICO, PLANTA, 0.5); set(ELECTRICO, ELECTRICO, 0.5);
        set(ELECTRICO, TIERRA, 0.0); set(ELECTRICO, VOLADOR, 2.0); set(ELECTRICO, DRAGON, 0.5);

        // HIELO
        set(HIELO, FUEGO, 0.5); set(HIELO, AGUA, 0.5); set(HIELO, PLANTA, 2.0);
        set(HIELO, HIELO, 0.5); set(HIELO, TIERRA, 2.0); set(HIELO, VOLADOR, 2.0);
        set(HIELO, DRAGON, 2.0); set(HIELO, ACERO, 0.5);

        // LUCHA
        set(LUCHA, NORMAL, 2.0); set(LUCHA, HIELO, 2.0); set(LUCHA, VENENO, 0.5);
        set(LUCHA, VOLADOR, 0.5); set(LUCHA, PSIQUICO, 0.5); set(LUCHA, BICHO, 0.5);
        set(LUCHA, ROCA, 2.0); set(LUCHA, FANTASMA, 0.0); set(LUCHA, SINIESTRO, 2.0);
        set(LUCHA, ACERO, 2.0); set(LUCHA, HADA, 0.5);

        // VENENO
        set(VENENO, PLANTA, 2.0); set(VENENO, VENENO, 0.5); set(VENENO, TIERRA, 0.5);
        set(VENENO, ROCA, 0.5); set(VENENO, FANTASMA, 0.5); set(VENENO, ACERO, 0.0);
        set(VENENO, HADA, 2.0);

        // TIERRA
        set(TIERRA, FUEGO, 2.0); set(TIERRA, PLANTA, 0.5); set(TIERRA, ELECTRICO, 2.0);
        set(TIERRA, VENENO, 2.0); set(TIERRA, VOLADOR, 0.0); set(TIERRA, BICHO, 0.5);
        set(TIERRA, ROCA, 2.0); set(TIERRA, ACERO, 2.0);

        // VOLADOR
        set(VOLADOR, PLANTA, 2.0); set(VOLADOR, ELECTRICO, 0.5); set(VOLADOR, LUCHA, 2.0);
        set(VOLADOR, BICHO, 2.0); set(VOLADOR, ROCA, 0.5); set(VOLADOR, ACERO, 0.5);

        // PSIQUICO
        set(PSIQUICO, LUCHA, 2.0); set(PSIQUICO, VENENO, 2.0); set(PSIQUICO, PSIQUICO, 0.5);
        set(PSIQUICO, SINIESTRO, 0.0); set(PSIQUICO, ACERO, 0.5);

        // BICHO
        set(BICHO, FUEGO, 0.5); set(BICHO, PLANTA, 2.0); set(BICHO, LUCHA, 0.5);
        set(BICHO, VENENO, 0.5); set(BICHO, VOLADOR, 0.5); set(BICHO, PSIQUICO, 2.0);
        set(BICHO, FANTASMA, 0.5); set(BICHO, SINIESTRO, 2.0); set(BICHO, ACERO, 0.5);
        set(BICHO, HADA, 0.5);

        // ROCA
        set(ROCA, FUEGO, 2.0); set(ROCA, HIELO, 2.0); set(ROCA, LUCHA, 0.5);
        set(ROCA, TIERRA, 0.5); set(ROCA, VOLADOR, 2.0); set(ROCA, BICHO, 2.0);
        set(ROCA, ACERO, 0.5);

        // FANTASMA
        set(FANTASMA, NORMAL, 0.0); set(FANTASMA, PSIQUICO, 2.0);
        set(FANTASMA, FANTASMA, 2.0); set(FANTASMA, SINIESTRO, 0.5);

        // DRAGON
        set(DRAGON, DRAGON, 2.0); set(DRAGON, ACERO, 0.5); set(DRAGON, HADA, 0.0);

        // SINIESTRO
        set(SINIESTRO, LUCHA, 0.5); set(SINIESTRO, PSIQUICO, 2.0);
        set(SINIESTRO, FANTASMA, 2.0); set(SINIESTRO, SINIESTRO, 0.5);
        set(SINIESTRO, HADA, 0.5);

        // ACERO
        set(ACERO, FUEGO, 0.5); set(ACERO, AGUA, 0.5); set(ACERO, ELECTRICO, 0.5);
        set(ACERO, HIELO, 2.0); set(ACERO, ROCA, 2.0); set(ACERO, ACERO, 0.5);
        set(ACERO, HADA, 2.0);

        // HADA
        set(HADA, FUEGO, 0.5); set(HADA, LUCHA, 2.0); set(HADA, VENENO, 0.5);
        set(HADA, DRAGON, 2.0); set(HADA, SINIESTRO, 2.0); set(HADA, ACERO, 0.5);
    }

    private static void set(PokemonType atk, PokemonType def, double mult) {
        CHART_GEN6.get(atk).put(def, mult);
    }

    public static double getEffectiveness(PokemonType attackType, PokemonType defendType, boolean hasFairy) {
        if (attackType == null || defendType == null) return 1.0;
        if (!hasFairy) {
            // Pre-Gen 6 Steel resisted Ghost and Dark
            if ((attackType == FANTASMA || attackType == SINIESTRO) && defendType == ACERO) {
                return 0.5;
            }
            if (attackType == HADA || defendType == HADA) {
                return 1.0;
            }
        }
        return CHART_GEN6.get(attackType).getOrDefault(defendType, 1.0);
    }

    public static double getDefensiveMultiplier(PokemonType attackType, Pokemon pokemon, boolean hasFairy) {
        PokemonType t1 = pokemon.getEffectiveType1(hasFairy);
        PokemonType t2 = pokemon.getEffectiveType2(hasFairy);
        double m1 = getEffectiveness(attackType, t1, hasFairy);
        double m2 = t2 != null ? getEffectiveness(attackType, t2, hasFairy) : 1.0;
        return m1 * m2;
    }

    public static List<PokemonType> getActiveTypes(boolean hasFairy) {
        List<PokemonType> list = new ArrayList<>();
        for (PokemonType t : PokemonType.values()) {
            if (!hasFairy && t == HADA) continue;
            list.add(t);
        }
        return list;
    }
}
