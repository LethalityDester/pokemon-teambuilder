package com.teambuilder.model;

public enum PokemonType {
    NORMAL("Normal", "#A8A77A"),
    FUEGO("Fuego", "#EE8130"),
    AGUA("Agua", "#6390F0"),
    PLANTA("Planta", "#7AC74C"),
    ELECTRICO("Eléctrico", "#F7D02C"),
    HIELO("Hielo", "#96D9D6"),
    LUCHA("Lucha", "#C22E28"),
    VENENO("Veneno", "#A33EA1"),
    TIERRA("Tierra", "#E2BF65"),
    VOLADOR("Volador", "#A98FF3"),
    PSIQUICO("Psíquico", "#F95587"),
    BICHO("Bicho", "#A6B91A"),
    ROCA("Roca", "#B6A136"),
    FANTASMA("Fantasma", "#735797"),
    DRAGON("Dragón", "#6F35FC"),
    SINIESTRO("Siniestro", "#705746"),
    ACERO("Acero", "#B7B7CE"),
    HADA("Hada", "#D685AD");

    private final String displayName;
    private final String color;

    PokemonType(String displayName, String color) {
        this.displayName = displayName;
        this.color = color;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getColor() {
        return color;
    }

    public static PokemonType fromName(String name) {
        if (name == null) return null;
        String upper = name.trim().toUpperCase()
                .replace("É", "E").replace("Í", "I").replace("Ó", "O");
        for (PokemonType t : values()) {
            if (t.name().equals(upper) || t.displayName.equalsIgnoreCase(name.trim())) {
                return t;
            }
        }
        return null;
    }
}
