package com.teambuilder.model;

import java.util.List;
import java.util.Set;

public class Pokemon {
    private final int id;
    private final String name;
    private final PokemonType type1;
    private final PokemonType type2; // nullable
    private final int hp;
    private final int atk;
    private final int def;
    private final int spa;
    private final int spd;
    private final int spe;
    private final String role;
    private final boolean starter;
    private final boolean legendary;
    private final Set<String> games;
    private final List<Move> moves;

    public Pokemon(int id, String name, PokemonType type1, PokemonType type2,
                   int hp, int atk, int def, int spa, int spd, int spe,
                   String role, boolean starter, boolean legendary,
                   Set<String> games, List<Move> moves) {
        this.id = id;
        this.name = name;
        this.type1 = type1;
        this.type2 = type2;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.spa = spa;
        this.spd = spd;
        this.spe = spe;
        this.role = role;
        this.starter = starter;
        this.legendary = legendary;
        this.games = games;
        this.moves = moves;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public PokemonType getType1() { return type1; }
    public PokemonType getType2() { return type2; }
    public int getHp() { return hp; }
    public int getAtk() { return atk; }
    public int getDef() { return def; }
    public int getSpa() { return spa; }
    public int getSpd() { return spd; }
    public int getSpe() { return spe; }
    public int getBst() { return hp + atk + def + spa + spd + spe; }
    public String getRole() { return role; }
    public boolean isStarter() { return starter; }
    public boolean isLegendary() { return legendary; }
    public Set<String> getGames() { return games; }
    public List<Move> getMoves() { return moves; }

    public PokemonType getEffectiveType1(boolean hasFairy) {
        if (!hasFairy && type1 == PokemonType.HADA) {
            return PokemonType.NORMAL;
        }
        return type1;
    }

    public PokemonType getEffectiveType2(boolean hasFairy) {
        if (!hasFairy && type2 == PokemonType.HADA) {
            return null;
        }
        return type2;
    }

    public boolean hasType(PokemonType t, boolean hasFairy) {
        PokemonType t1 = getEffectiveType1(hasFairy);
        PokemonType t2 = getEffectiveType2(hasFairy);
        return t1 == t || t2 == t;
    }

    public String getSpriteUrl() {
        return "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/" + id + ".png";
    }
}
