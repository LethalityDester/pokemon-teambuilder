package com.teambuilder.model;

import java.util.List;

public class SavedTeam {
    private final String id;
    private final String name;
    private final String gameId;
    private final List<Integer> pokemonIds;
    private final String createdAt;
    private final String notes;

    public SavedTeam(String id, String name, String gameId, List<Integer> pokemonIds,
                     String createdAt, String notes) {
        this.id = id;
        this.name = name;
        this.gameId = gameId;
        this.pokemonIds = pokemonIds;
        this.createdAt = createdAt;
        this.notes = notes == null ? "" : notes;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getGameId() { return gameId; }
    public List<Integer> getPokemonIds() { return pokemonIds; }
    public String getCreatedAt() { return createdAt; }
    public String getNotes() { return notes; }
}
