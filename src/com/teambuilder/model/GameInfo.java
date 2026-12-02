package com.teambuilder.model;

import java.util.List;

public class GameInfo {
    private final String id;
    private final String name;
    private final String region;
    private final int generation;
    private final boolean hasFairyType;
    private final String accentColor;
    private final String description;
    private final List<Integer> nativeStarterIds;
    private final List<GymLeader> bosses;

    public GameInfo(String id, String name, String region, int generation,
                    boolean hasFairyType, String accentColor, String description,
                    List<Integer> nativeStarterIds, List<GymLeader> bosses) {
        this.id = id;
        this.name = name;
        this.region = region;
        this.generation = generation;
        this.hasFairyType = hasFairyType;
        this.accentColor = accentColor;
        this.description = description;
        this.nativeStarterIds = nativeStarterIds;
        this.bosses = bosses;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRegion() { return region; }
    public int getGeneration() { return generation; }
    public boolean hasFairyType() { return hasFairyType; }
    public String getAccentColor() { return accentColor; }
    public String getDescription() { return description; }
    public List<Integer> getNativeStarterIds() { return nativeStarterIds; }
    public List<GymLeader> getBosses() { return bosses; }
}
