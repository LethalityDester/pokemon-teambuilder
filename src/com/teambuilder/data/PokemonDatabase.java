package com.teambuilder.data;

import com.teambuilder.model.Move;
import com.teambuilder.model.Pokemon;
import com.teambuilder.model.PokemonType;

import java.util.*;

import static com.teambuilder.model.PokemonType.*;

public class PokemonDatabase {
    private static final Map<Integer, Pokemon> BY_ID = new LinkedHashMap<>();

    static {
        // ==================== KANTO (GEN 1) ====================
        add(3, "Venusaur", PLANTA, VENENO, 80, 82, 83, 100, 100, 80, "Equilibrado", true, false,
                g("frlg", "xy", "swsh", "sv"),
                m("Gigadrenado", PLANTA, "Especial", 75), m("Bomba Lodo", VENENO, "Especial", 90),
                m("Somnífero", PLANTA, "Estado", 0), m("Tierra Viva", TIERRA, "Especial", 90));

        add(6, "Charizard", FUEGO, VOLADOR, 78, 84, 78, 109, 85, 100, "Atacante Especial", true, false,
                g("frlg", "xy", "swsh", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Tajo Aéreo", VOLADOR, "Especial", 75),
                m("Pulso Dragón", DRAGON, "Especial", 85), m("Onda Certera", LUCHA, "Especial", 120));

        add(9, "Blastoise", AGUA, null, 79, 83, 100, 85, 105, 78, "Tanque", true, false,
                g("frlg", "xy", "swsh", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Rayo Hielo", HIELO, "Especial", 90),
                m("Pulso Umbrío", SINIESTRO, "Especial", 80), m("Esfera Aural", LUCHA, "Especial", 80));

        add(18, "Pidgeot", NORMAL, VOLADOR, 83, 80, 75, 70, 70, 101, "Veloz", false, false,
                g("frlg", "hgss", "xy"),
                m("Vuelo", VOLADOR, "Físico", 90), m("Retribución", NORMAL, "Físico", 102),
                m("Ida y Vuelta", BICHO, "Físico", 70), m("Respiro", VOLADOR, "Estado", 0));

        add(26, "Raichu", ELECTRICO, null, 60, 90, 55, 90, 80, 110, "Veloz", false, false,
                g("frlg", "emerald", "platinum", "hgss", "xy", "swsh", "sv"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Hierba Lazo", PLANTA, "Especial", 80),
                m("Onda Certera", LUCHA, "Especial", 120), m("Maquinación", SINIESTRO, "Estado", 0));

        add(31, "Nidoqueen", VENENO, TIERRA, 90, 92, 87, 75, 85, 76, "Tanque", false, false,
                g("frlg", "hgss", "xy", "swsh"),
                m("Tierra Viva", TIERRA, "Especial", 90), m("Bomba Lodo", VENENO, "Especial", 90),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Lanzallamas", FUEGO, "Especial", 90));

        add(34, "Nidoking", VENENO, TIERRA, 81, 102, 77, 85, 75, 85, "Atacante Físico", false, false,
                g("frlg", "hgss", "xy", "swsh"),
                m("Terremoto", TIERRA, "Físico", 100), m("Puya Nociva", VENENO, "Físico", 80),
                m("Megacuerno", BICHO, "Físico", 120), m("Avalancha", ROCA, "Físico", 75));

        add(36, "Clefable", HADA, null, 95, 70, 73, 95, 90, 60, "Tanque", false, false,
                g("frlg", "platinum", "hgss", "bw2", "swsh", "sv"),
                m("Fuerza Lunar", HADA, "Especial", 95), m("Lanzallamas", FUEGO, "Especial", 90),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Paz Mental", PSIQUICO, "Estado", 0));

        add(38, "Ninetales", FUEGO, null, 73, 76, 75, 81, 100, 100, "Atacante Especial", false, false,
                g("frlg", "emerald", "hgss", "bw2", "swsh", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Energibola", PLANTA, "Especial", 90),
                m("Paranormal", PSIQUICO, "Especial", 80), m("Maquinación", SINIESTRO, "Estado", 0));

        add(45, "Vileplume", PLANTA, VENENO, 75, 80, 85, 110, 90, 50, "Atacante Especial", false, false,
                g("frlg", "emerald", "hgss", "xy", "swsh", "sv"),
                m("Gigadrenado", PLANTA, "Especial", 75), m("Bomba Lodo", VENENO, "Especial", 90),
                m("Fuerza Lunar", HADA, "Especial", 95), m("Somnífero", PLANTA, "Estado", 0));

        add(59, "Arcanine", FUEGO, null, 90, 110, 80, 100, 80, 95, "Atacante Físico", false, false,
                g("frlg", "hgss", "bw2", "swsh", "sv"),
                m("Envite Ígneo", FUEGO, "Físico", 120), m("Velocidad Extrema", NORMAL, "Físico", 80),
                m("Voltio Cruel", ELECTRICO, "Físico", 90), m("Triturar", SINIESTRO, "Físico", 80));

        add(62, "Poliwrath", AGUA, LUCHA, 90, 95, 95, 70, 90, 70, "Equilibrado", false, false,
                g("frlg", "hgss", "xy", "swsh", "sv"),
                m("Cascada", AGUA, "Físico", 80), m("Demolición", LUCHA, "Físico", 75),
                m("Puño Hielo", HIELO, "Físico", 75), m("Terremoto", TIERRA, "Físico", 100));

        add(65, "Alakazam", PSIQUICO, null, 55, 50, 45, 135, 95, 120, "Atacante Especial", false, false,
                g("frlg", "emerald", "platinum", "hgss", "xy", "swsh"),
                m("Psíquico", PSIQUICO, "Especial", 90), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Onda Certera", LUCHA, "Especial", 120), m("Brillo Mágico", HADA, "Especial", 80));

        add(68, "Machamp", LUCHA, null, 90, 130, 80, 65, 85, 55, "Atacante Físico", false, false,
                g("frlg", "emerald", "platinum", "hgss", "xy", "swsh"),
                m("Puño Dinámico", LUCHA, "Físico", 100), m("Roca Afilada", ROCA, "Físico", 100),
                m("Puño Hielo", HIELO, "Físico", 75), m("Desarme", SINIESTRO, "Físico", 65));

        add(73, "Tentacruel", AGUA, VENENO, 80, 70, 65, 80, 120, 100, "Tanque", false, false,
                g("frlg", "emerald", "platinum", "hgss", "xy", "swsh", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Bomba Lodo", VENENO, "Especial", 90),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Brillo Mágico", HADA, "Especial", 80));

        add(76, "Golem", ROCA, TIERRA, 80, 120, 130, 55, 65, 45, "Tanque", false, false,
                g("frlg", "emerald", "platinum", "hgss", "xy", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Roca Afilada", ROCA, "Físico", 100),
                m("Puño Fuego", FUEGO, "Físico", 75), m("Golpe Bajo", SINIESTRO, "Físico", 70));

        add(80, "Slowbro", AGUA, PSIQUICO, 95, 75, 110, 100, 80, 30, "Tanque", false, false,
                g("frlg", "hgss", "xy", "swsh", "sv"),
                m("Escaldar", AGUA, "Especial", 80), m("Psíquico", PSIQUICO, "Especial", 90),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Lanzallamas", FUEGO, "Especial", 90));

        add(82, "Magneton", ELECTRICO, ACERO, 50, 60, 95, 120, 70, 70, "Atacante Especial", false, false,
                g("frlg", "emerald", "hgss"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Foco Resplandor", ACERO, "Especial", 80),
                m("Triataque", NORMAL, "Especial", 80), m("Onda Trueno", ELECTRICO, "Estado", 0));

        add(91, "Cloyster", AGUA, HIELO, 50, 95, 180, 85, 45, 70, "Atacante Físico", false, false,
                g("frlg", "hgss", "xy", "swsh", "sv"),
                m("Carámbano", HIELO, "Físico", 125), m("Pedrada", ROCA, "Físico", 125),
                m("Concha Filo", AGUA, "Físico", 75), m("Rompecoraza", NORMAL, "Estado", 0));

        add(94, "Gengar", FANTASMA, VENENO, 60, 65, 60, 130, 75, 110, "Atacante Especial", false, false,
                g("frlg", "platinum", "hgss", "xy", "swsh", "sv"),
                m("Bola Sombra", FANTASMA, "Especial", 80), m("Bomba Lodo", VENENO, "Especial", 90),
                m("Rayo", ELECTRICO, "Especial", 90), m("Onda Certera", LUCHA, "Especial", 120));

        add(103, "Exeggutor", PLANTA, PSIQUICO, 95, 95, 85, 125, 75, 55, "Atacante Especial", false, false,
                g("frlg", "hgss", "xy", "swsh", "sv"),
                m("Gigadrenado", PLANTA, "Especial", 75), m("Psíquico", PSIQUICO, "Especial", 90),
                m("Bomba Lodo", VENENO, "Especial", 90), m("Somnífero", PLANTA, "Estado", 0));

        add(121, "Starmie", AGUA, PSIQUICO, 60, 75, 85, 100, 85, 115, "Veloz", false, false,
                g("frlg", "emerald", "hgss", "bw2", "xy", "swsh"),
                m("Surf", AGUA, "Especial", 90), m("Psíquico", PSIQUICO, "Especial", 90),
                m("Rayo", ELECTRICO, "Especial", 90), m("Rayo Hielo", HIELO, "Especial", 90));

        add(130, "Gyarados", AGUA, VOLADOR, 95, 125, 79, 60, 100, 81, "Atacante Físico", false, false,
                g("frlg", "emerald", "platinum", "hgss", "xy", "swsh", "sv"),
                m("Cascada", AGUA, "Físico", 80), m("Terremoto", TIERRA, "Físico", 100),
                m("Colmillo Hielo", HIELO, "Físico", 65), m("Danza Dragón", DRAGON, "Estado", 0));

        add(131, "Lapras", AGUA, HIELO, 130, 85, 80, 85, 95, 60, "Tanque", false, false,
                g("frlg", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Rayo Hielo", HIELO, "Especial", 90),
                m("Rayo", ELECTRICO, "Especial", 90), m("Psíquico", PSIQUICO, "Especial", 90));

        add(134, "Vaporeon", AGUA, null, 130, 65, 60, 110, 95, 65, "Tanque", false, false,
                g("frlg", "platinum", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Rayo Hielo", HIELO, "Especial", 90),
                m("Bola Sombra", FANTASMA, "Especial", 80), m("Deseo", NORMAL, "Estado", 0));

        add(135, "Jolteon", ELECTRICO, null, 65, 65, 60, 110, 95, 130, "Veloz", false, false,
                g("frlg", "platinum", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Voltiocambio", ELECTRICO, "Especial", 70), m("Doble Patada", LUCHA, "Físico", 60));

        add(142, "Aerodactyl", ROCA, VOLADOR, 80, 105, 65, 60, 75, 130, "Veloz", false, false,
                g("frlg", "hgss", "xy", "swsh"),
                m("Avalancha", ROCA, "Físico", 75), m("Vuelo", VOLADOR, "Físico", 90),
                m("Terremoto", TIERRA, "Físico", 100), m("Triturar", SINIESTRO, "Físico", 80));

        add(143, "Snorlax", NORMAL, null, 160, 110, 65, 65, 110, 30, "Tanque", false, false,
                g("frlg", "platinum", "hgss", "xy", "swsh", "sv"),
                m("Golpe Cuerpo", NORMAL, "Físico", 85), m("Terremoto", TIERRA, "Físico", 100),
                m("Triturar", SINIESTRO, "Físico", 80), m("Cuerpo Pesado", ACERO, "Físico", 100));

        add(145, "Zapdos", ELECTRICO, VOLADOR, 90, 90, 85, 125, 90, 100, "Atacante Especial", false, true,
                g("frlg", "hgss", "xy", "swsh"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Onda Ígnea", FUEGO, "Especial", 95),
                m("Vendaval", VOLADOR, "Especial", 110), m("Respiro", VOLADOR, "Estado", 0));

        add(149, "Dragonite", DRAGON, VOLADOR, 91, 134, 95, 100, 100, 80, "Atacante Físico", false, false,
                g("frlg", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Garra Dragón", DRAGON, "Físico", 80), m("Terremoto", TIERRA, "Físico", 100),
                m("Puño Fuego", FUEGO, "Físico", 75), m("Velocidad Extrema", NORMAL, "Físico", 80));

        // ==================== JOHTO (GEN 2) ====================
        add(154, "Meganium", PLANTA, null, 80, 82, 100, 83, 100, 80, "Tanque", true, false,
                g("hgss", "sv"),
                m("Gigadrenado", PLANTA, "Especial", 75), m("Terremoto", TIERRA, "Físico", 100),
                m("Golpe Cuerpo", NORMAL, "Físico", 85), m("Síntesis", PLANTA, "Estado", 0));

        add(157, "Typhlosion", FUEGO, null, 78, 84, 78, 109, 85, 100, "Atacante Especial", true, false,
                g("hgss", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Estallido", FUEGO, "Especial", 150),
                m("Paranormal", PSIQUICO, "Especial", 80), m("Onda Certera", LUCHA, "Especial", 120));

        add(160, "Feraligatr", AGUA, null, 85, 105, 100, 79, 83, 78, "Atacante Físico", true, false,
                g("hgss", "sv"),
                m("Cascada", AGUA, "Físico", 80), m("Colmillo Hielo", HIELO, "Físico", 65),
                m("Triturar", SINIESTRO, "Físico", 80), m("Danza Dragón", DRAGON, "Estado", 0));

        add(169, "Crobat", VENENO, VOLADOR, 85, 90, 80, 70, 80, 130, "Veloz", false, false,
                g("emerald", "platinum", "hgss", "bw2", "xy", "swsh"),
                m("Acróbata", VOLADOR, "Físico", 110), m("Veneno X", VENENO, "Físico", 70),
                m("Ida y Vuelta", BICHO, "Físico", 70), m("Mordisco", SINIESTRO, "Físico", 60));

        add(171, "Lanturn", AGUA, ELECTRICO, 125, 58, 58, 76, 76, 67, "Tanque", false, false,
                g("emerald", "hgss", "xy", "swsh", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Rayo", ELECTRICO, "Especial", 90),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Onda Trueno", ELECTRICO, "Estado", 0));

        add(181, "Ampharos", ELECTRICO, null, 90, 75, 85, 115, 90, 55, "Atacante Especial", false, false,
                g("hgss", "bw2", "xy", "sv"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Joya de Luz", ROCA, "Especial", 80),
                m("Pulso Dragón", DRAGON, "Especial", 85), m("Onda Certera", LUCHA, "Especial", 120));

        add(184, "Azumarill", AGUA, HADA, 100, 100, 80, 60, 80, 50, "Atacante Físico", false, false,
                g("emerald", "platinum", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Cascada", AGUA, "Físico", 80), m("Carantoña", HADA, "Físico", 90),
                m("Fuerza Bruta", LUCHA, "Físico", 120), m("Acua Jet", AGUA, "Físico", 40));

        add(196, "Espeon", PSIQUICO, null, 65, 65, 60, 130, 95, 110, "Atacante Especial", false, false,
                g("platinum", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Psíquico", PSIQUICO, "Especial", 90), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Brillo Mágico", HADA, "Especial", 80), m("Paz Mental", PSIQUICO, "Estado", 0));

        add(197, "Umbreon", SINIESTRO, null, 95, 65, 110, 60, 130, 65, "Tanque", false, false,
                g("platinum", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Juego Sucio", SINIESTRO, "Físico", 95), m("Tóxico", VENENO, "Estado", 0),
                m("Luz Lunar", HADA, "Estado", 0), m("Protección", NORMAL, "Estado", 0));

        add(212, "Scizor", BICHO, ACERO, 70, 130, 100, 55, 80, 65, "Atacante Físico", false, false,
                g("platinum", "hgss", "xy", "swsh", "sv"),
                m("Puño Bala", ACERO, "Físico", 40), m("Tijera X", BICHO, "Físico", 80),
                m("Fuerza Bruta", LUCHA, "Físico", 120), m("Danza Espada", NORMAL, "Estado", 0));

        add(214, "Heracross", BICHO, LUCHA, 80, 125, 75, 40, 95, 85, "Atacante Físico", false, false,
                g("emerald", "platinum", "hgss", "xy", "swsh", "sv"),
                m("A Bocajarro", LUCHA, "Físico", 120), m("Megacuerno", BICHO, "Físico", 120),
                m("Roca Afilada", ROCA, "Físico", 100), m("Tajo Umbrío", SINIESTRO, "Físico", 70));

        add(227, "Skarmory", ACERO, VOLADOR, 65, 80, 140, 40, 70, 70, "Tanque", false, false,
                g("emerald", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Pájaro Osado", VOLADOR, "Físico", 120), m("Cabeza de Hierro", ACERO, "Físico", 80),
                m("Púas", TIERRA, "Estado", 0), m("Respiro", VOLADOR, "Estado", 0));

        add(229, "Houndoom", SINIESTRO, FUEGO, 75, 90, 50, 110, 80, 95, "Atacante Especial", false, false,
                g("platinum", "hgss", "xy", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Pulso Umbrío", SINIESTRO, "Especial", 80),
                m("Bomba Lodo", VENENO, "Especial", 90), m("Maquinación", SINIESTRO, "Estado", 0));

        add(230, "Kingdra", AGUA, DRAGON, 75, 95, 95, 95, 95, 85, "Equilibrado", false, false,
                g("emerald", "hgss", "xy", "swsh", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Pulso Dragón", DRAGON, "Especial", 85),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Foco Resplandor", ACERO, "Especial", 80));

        add(232, "Donphan", TIERRA, null, 90, 120, 120, 60, 60, 50, "Tanque", false, false,
                g("emerald", "hgss", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Canto Helado", HIELO, "Físico", 40),
                m("Roca Afilada", ROCA, "Físico", 100), m("Carantoña", HADA, "Físico", 90));

        add(248, "Tyranitar", ROCA, SINIESTRO, 100, 134, 110, 95, 100, 61, "Atacante Físico", false, false,
                g("hgss", "bw2", "xy", "swsh", "sv"),
                m("Roca Afilada", ROCA, "Físico", 100), m("Triturar", SINIESTRO, "Físico", 80),
                m("Terremoto", TIERRA, "Físico", 100), m("Puño Hielo", HIELO, "Físico", 75));

        add(249, "Lugia", PSIQUICO, VOLADOR, 106, 90, 130, 90, 154, 110, "Tanque", false, true,
                g("hgss"),
                m("Aerochorro", VOLADOR, "Especial", 100), m("Psíquico", PSIQUICO, "Especial", 90),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Tierra Viva", TIERRA, "Especial", 90));

        add(250, "Ho-Oh", FUEGO, VOLADOR, 106, 130, 90, 110, 154, 90, "Atacante Físico", false, true,
                g("hgss"),
                m("Fuego Sagrado", FUEGO, "Físico", 100), m("Pájaro Osado", VOLADOR, "Físico", 120),
                m("Terremoto", TIERRA, "Físico", 100), m("Respiro", VOLADOR, "Estado", 0));

        // ==================== HOENN (GEN 3) ====================
        add(254, "Sceptile", PLANTA, null, 70, 85, 65, 105, 85, 120, "Veloz", true, false,
                g("emerald", "sv"),
                m("Hoja Aguda", PLANTA, "Físico", 90), m("Pulso Dragón", DRAGON, "Especial", 85),
                m("Onda Certera", LUCHA, "Especial", 120), m("Terremoto", TIERRA, "Físico", 100));

        add(257, "Blaziken", FUEGO, LUCHA, 80, 120, 70, 110, 70, 80, "Atacante Físico", true, false,
                g("emerald", "sv"),
                m("Envite Ígneo", FUEGO, "Físico", 120), m("A Bocajarro", LUCHA, "Físico", 120),
                m("Pájaro Osado", VOLADOR, "Físico", 120), m("Avalancha", ROCA, "Físico", 75));

        add(260, "Swampert", AGUA, TIERRA, 100, 110, 90, 85, 90, 60, "Equilibrado", true, false,
                g("emerald", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Cascada", AGUA, "Físico", 80),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Avalancha", ROCA, "Físico", 75));

        add(272, "Ludicolo", AGUA, PLANTA, 80, 70, 70, 90, 100, 70, "Equilibrado", false, false,
                g("emerald", "xy", "swsh", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Gigadrenado", PLANTA, "Especial", 75),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Onda Certera", LUCHA, "Especial", 120));

        add(277, "Swellow", NORMAL, VOLADOR, 60, 85, 60, 75, 50, 125, "Veloz", false, false,
                g("emerald", "xy"),
                m("Imagen", NORMAL, "Físico", 70), m("Pájaro Osado", VOLADOR, "Físico", 120),
                m("Ida y Vuelta", BICHO, "Físico", 70), m("Ataque Rápido", NORMAL, "Físico", 40));

        add(282, "Gardevoir", PSIQUICO, HADA, 68, 65, 65, 125, 115, 80, "Atacante Especial", false, false,
                g("emerald", "platinum", "xy", "swsh", "sv"),
                m("Psíquico", PSIQUICO, "Especial", 90), m("Fuerza Lunar", HADA, "Especial", 95),
                m("Rayo", ELECTRICO, "Especial", 90), m("Bola Sombra", FANTASMA, "Especial", 80));

        add(286, "Breloom", PLANTA, LUCHA, 60, 130, 80, 60, 60, 70, "Atacante Físico", false, false,
                g("emerald", "sv"),
                m("Espora", PLANTA, "Estado", 0), m("Ultrapuño", LUCHA, "Físico", 40),
                m("Bomba Germen", PLANTA, "Físico", 80), m("Tumba Rocas", ROCA, "Físico", 60));

        add(297, "Hariyama", LUCHA, null, 144, 120, 60, 40, 60, 50, "Atacante Físico", false, false,
                g("emerald", "xy", "sv"),
                m("A Bocajarro", LUCHA, "Físico", 120), m("Desarme", SINIESTRO, "Físico", 65),
                m("Terremoto", TIERRA, "Físico", 100), m("Cuerpo Pesado", ACERO, "Físico", 100));

        add(306, "Aggron", ACERO, ROCA, 70, 110, 180, 60, 60, 50, "Tanque", false, false,
                g("emerald", "bw2", "xy", "swsh"),
                m("Cabeza de Hierro", ACERO, "Físico", 80), m("Avalancha", ROCA, "Físico", 75),
                m("Terremoto", TIERRA, "Físico", 100), m("Puño Hielo", HIELO, "Físico", 75));

        add(310, "Manectric", ELECTRICO, null, 70, 75, 60, 105, 60, 105, "Veloz", false, false,
                g("emerald", "xy", "swsh"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Lanzallamas", FUEGO, "Especial", 90),
                m("Voltiocambio", ELECTRICO, "Especial", 70), m("Alarido", SINIESTRO, "Especial", 55));

        add(324, "Torkoal", FUEGO, null, 70, 85, 140, 85, 70, 20, "Tanque", false, false,
                g("emerald", "xy", "swsh", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Tierra Viva", TIERRA, "Especial", 90),
                m("Rayo Solar", PLANTA, "Especial", 120), m("Bostezo", NORMAL, "Estado", 0));

        add(330, "Flygon", TIERRA, DRAGON, 80, 100, 80, 80, 80, 100, "Equilibrado", false, false,
                g("emerald", "bw2", "xy", "swsh", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Garra Dragón", DRAGON, "Físico", 80),
                m("Avalancha", ROCA, "Físico", 75), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(334, "Altaria", DRAGON, VOLADOR, 75, 70, 90, 70, 105, 80, "Tanque", false, false,
                g("emerald", "platinum", "bw2", "xy", "swsh", "sv"),
                m("Pulso Dragón", DRAGON, "Especial", 85), m("Lanzallamas", FUEGO, "Especial", 90),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Respiro", VOLADOR, "Estado", 0));

        add(350, "Milotic", AGUA, null, 95, 60, 79, 100, 125, 81, "Tanque", false, false,
                g("emerald", "platinum", "swsh", "sv"),
                m("Escaldar", AGUA, "Especial", 80), m("Rayo Hielo", HIELO, "Especial", 90),
                m("Recuperación", NORMAL, "Estado", 0), m("Pulso Dragón", DRAGON, "Especial", 85));

        add(359, "Absol", SINIESTRO, null, 65, 130, 60, 75, 60, 75, "Atacante Físico", false, false,
                g("emerald", "platinum", "bw2", "xy", "swsh"),
                m("Tajo Umbrío", SINIESTRO, "Físico", 70), m("Psicocorte", PSIQUICO, "Físico", 70),
                m("Fuerza Bruta", LUCHA, "Físico", 120), m("Danza Espada", NORMAL, "Estado", 0));

        add(365, "Walrein", HIELO, AGUA, 110, 80, 90, 95, 90, 65, "Tanque", false, false,
                g("emerald", "bw2", "swsh"),
                m("Surf", AGUA, "Especial", 90), m("Rayo Hielo", HIELO, "Especial", 90),
                m("Golpe Cuerpo", NORMAL, "Físico", 85), m("Terremoto", TIERRA, "Físico", 100));

        add(373, "Salamence", DRAGON, VOLADOR, 95, 135, 80, 110, 80, 100, "Atacante Físico", false, false,
                g("emerald", "xy", "swsh", "sv"),
                m("Garra Dragón", DRAGON, "Físico", 80), m("Vuelo", VOLADOR, "Físico", 90),
                m("Terremoto", TIERRA, "Físico", 100), m("Lanzallamas", FUEGO, "Especial", 90));

        add(376, "Metagross", ACERO, PSIQUICO, 80, 135, 130, 95, 90, 70, "Atacante Físico", false, false,
                g("emerald", "bw2", "swsh", "sv"),
                m("Puño Meteoro", ACERO, "Físico", 90), m("Cabezazo Zen", PSIQUICO, "Físico", 80),
                m("Terremoto", TIERRA, "Físico", 100), m("Puño Hielo", HIELO, "Físico", 75));

        add(384, "Rayquaza", DRAGON, VOLADOR, 105, 150, 90, 150, 90, 95, "Atacante Físico", false, true,
                g("emerald"),
                m("Ascenso Draco", DRAGON, "Físico", 120), m("Terremoto", TIERRA, "Físico", 100),
                m("Velocidad Extrema", NORMAL, "Físico", 80), m("Danza Dragón", DRAGON, "Estado", 0));

        // ==================== SINNOH (GEN 4) ====================
        add(389, "Torterra", PLANTA, TIERRA, 95, 109, 105, 75, 85, 56, "Tanque", true, false,
                g("platinum", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Mazazo", PLANTA, "Físico", 120),
                m("Roca Afilada", ROCA, "Físico", 100), m("Triturar", SINIESTRO, "Físico", 80));

        add(392, "Infernape", FUEGO, LUCHA, 76, 104, 71, 104, 71, 108, "Veloz", true, false,
                g("platinum", "sv"),
                m("Envite Ígneo", FUEGO, "Físico", 120), m("A Bocajarro", LUCHA, "Físico", 120),
                m("Puño Trueno", ELECTRICO, "Físico", 75), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(395, "Empoleon", AGUA, ACERO, 84, 86, 88, 111, 101, 60, "Atacante Especial", true, false,
                g("platinum", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Foco Resplandor", ACERO, "Especial", 80),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Hierba Lazo", PLANTA, "Especial", 80));

        add(398, "Staraptor", NORMAL, VOLADOR, 85, 120, 70, 50, 60, 100, "Atacante Físico", false, false,
                g("platinum", "xy", "sv"),
                m("Pájaro Osado", VOLADOR, "Físico", 120), m("A Bocajarro", LUCHA, "Físico", 120),
                m("Retribución", NORMAL, "Físico", 102), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(405, "Luxray", ELECTRICO, null, 80, 120, 79, 95, 79, 70, "Atacante Físico", false, false,
                g("platinum", "swsh", "sv"),
                m("Voltio Cruel", ELECTRICO, "Físico", 90), m("Triturar", SINIESTRO, "Físico", 80),
                m("Colmillo Hielo", HIELO, "Físico", 65), m("Fuerza Bruta", LUCHA, "Físico", 120));

        add(407, "Roserade", PLANTA, VENENO, 60, 70, 65, 125, 105, 90, "Atacante Especial", false, false,
                g("platinum", "bw2", "xy", "swsh"),
                m("Gigadrenado", PLANTA, "Especial", 75), m("Bomba Lodo", VENENO, "Especial", 90),
                m("Bola Sombra", FANTASMA, "Especial", 80), m("Brillo Mágico", HADA, "Especial", 80));

        add(419, "Floatzel", AGUA, null, 85, 105, 55, 85, 50, 115, "Veloz", false, false,
                g("platinum", "bw2", "xy", "sv"),
                m("Cascada", AGUA, "Físico", 80), m("Colmillo Hielo", HIELO, "Físico", 65),
                m("Triturar", SINIESTRO, "Físico", 80), m("Demolición", LUCHA, "Físico", 75));

        add(430, "Honchkrow", SINIESTRO, VOLADOR, 100, 125, 52, 105, 52, 71, "Atacante Físico", false, false,
                g("hgss", "xy", "sv"),
                m("Pájaro Osado", VOLADOR, "Físico", 120), m("Golpe Bajo", SINIESTRO, "Físico", 70),
                m("Fuerza Bruta", LUCHA, "Físico", 120), m("Onda Ígnea", FUEGO, "Especial", 95));

        add(445, "Garchomp", DRAGON, TIERRA, 108, 130, 95, 80, 85, 102, "Atacante Físico", false, false,
                g("platinum", "xy", "swsh", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Garra Dragón", DRAGON, "Físico", 80),
                m("Avalancha", ROCA, "Físico", 75), m("Colmillo Ígneo", FUEGO, "Físico", 65));

        add(448, "Lucario", LUCHA, ACERO, 70, 110, 70, 115, 70, 90, "Equilibrado", false, false,
                g("platinum", "bw2", "xy", "swsh", "sv"),
                m("Esfera Aural", LUCHA, "Especial", 80), m("Foco Resplandor", ACERO, "Especial", 80),
                m("Velocidad Extrema", NORMAL, "Físico", 80), m("Bola Sombra", FANTASMA, "Especial", 80));

        add(452, "Drapion", VENENO, SINIESTRO, 70, 90, 110, 60, 75, 95, "Equilibrado", false, false,
                g("platinum", "bw2", "xy", "swsh"),
                m("Tajo Umbrío", SINIESTRO, "Físico", 70), m("Veneno X", VENENO, "Físico", 70),
                m("Terremoto", TIERRA, "Físico", 100), m("Colmillo Hielo", HIELO, "Físico", 65));

        add(454, "Toxicroak", VENENO, LUCHA, 83, 106, 65, 86, 65, 85, "Atacante Físico", false, false,
                g("platinum", "bw2", "xy", "swsh", "sv"),
                m("Puya Nociva", VENENO, "Físico", 80), m("Puño Drenaje", LUCHA, "Físico", 75),
                m("Golpe Bajo", SINIESTRO, "Físico", 70), m("Terremoto", TIERRA, "Físico", 100));

        add(461, "Weavile", SINIESTRO, HIELO, 70, 120, 65, 45, 85, 125, "Veloz", false, false,
                g("platinum", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Chuzos", HIELO, "Físico", 85), m("Tajo Umbrío", SINIESTRO, "Físico", 70),
                m("Demolición", LUCHA, "Físico", 75), m("Canto Helado", HIELO, "Físico", 40));

        add(462, "Magnezone", ELECTRICO, ACERO, 70, 70, 115, 130, 90, 60, "Atacante Especial", false, false,
                g("platinum", "bw2", "xy", "swsh", "sv"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Foco Resplandor", ACERO, "Especial", 80),
                m("Voltiocambio", ELECTRICO, "Especial", 70), m("Triataque", NORMAL, "Especial", 80));

        add(466, "Electivire", ELECTRICO, null, 75, 123, 67, 95, 85, 95, "Atacante Físico", false, false,
                g("platinum", "bw2", "swsh", "sv"),
                m("Puño Trueno", ELECTRICO, "Físico", 75), m("Puño Hielo", HIELO, "Físico", 75),
                m("Terremoto", TIERRA, "Físico", 100), m("Tajo Cruzado", LUCHA, "Físico", 100));

        add(468, "Togekiss", HADA, VOLADOR, 85, 50, 95, 120, 115, 80, "Atacante Especial", false, false,
                g("platinum", "hgss", "swsh"),
                m("Tajo Aéreo", VOLADOR, "Especial", 75), m("Brillo Mágico", HADA, "Especial", 80),
                m("Esfera Aural", LUCHA, "Especial", 80), m("Lanzallamas", FUEGO, "Especial", 90));

        add(472, "Gliscor", TIERRA, VOLADOR, 75, 95, 125, 45, 75, 95, "Tanque", false, false,
                g("platinum", "bw2", "xy", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Acróbata", VOLADOR, "Físico", 110),
                m("Colmillo Hielo", HIELO, "Físico", 65), m("Tijera X", BICHO, "Físico", 80));

        add(473, "Mamoswine", HIELO, TIERRA, 110, 130, 80, 70, 60, 80, "Atacante Físico", false, false,
                g("platinum", "hgss", "bw2", "xy", "swsh", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Chuzos", HIELO, "Físico", 85),
                m("Canto Helado", HIELO, "Físico", 40), m("Roca Afilada", ROCA, "Físico", 100));

        add(475, "Gallade", PSIQUICO, LUCHA, 68, 125, 65, 65, 115, 80, "Atacante Físico", false, false,
                g("platinum", "xy", "swsh", "sv"),
                m("A Bocajarro", LUCHA, "Físico", 120), m("Psicocorte", PSIQUICO, "Físico", 70),
                m("Hoja Aguda", PLANTA, "Físico", 90), m("Tajo Umbrío", SINIESTRO, "Físico", 70));

        add(487, "Giratina", FANTASMA, DRAGON, 150, 100, 120, 100, 120, 90, "Tanque", false, true,
                g("platinum"),
                m("Bola Sombra", FANTASMA, "Especial", 80), m("Pulso Dragón", DRAGON, "Especial", 85),
                m("Esfera Aural", LUCHA, "Especial", 80), m("Tierra Viva", TIERRA, "Especial", 90));

        // ==================== UNOVA / TESELIA (GEN 5) ====================
        add(497, "Serperior", PLANTA, null, 75, 75, 95, 75, 95, 113, "Veloz", true, false,
                g("bw2", "sv"),
                m("Lluevehojas", PLANTA, "Especial", 130), m("Pulso Dragón", DRAGON, "Especial", 85),
                m("Gigadrenado", PLANTA, "Especial", 75), m("Enrosque", VENENO, "Estado", 0));

        add(500, "Emboar", FUEGO, LUCHA, 110, 123, 65, 100, 65, 65, "Atacante Físico", true, false,
                g("bw2", "sv"),
                m("Envite Ígneo", FUEGO, "Físico", 120), m("Fuerza Bruta", LUCHA, "Físico", 120),
                m("Voltio Cruel", ELECTRICO, "Físico", 90), m("Terremoto", TIERRA, "Físico", 100));

        add(503, "Samurott", AGUA, null, 95, 100, 85, 108, 70, 70, "Equilibrado", true, false,
                g("bw2", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Rayo Hielo", HIELO, "Especial", 90),
                m("Megacuerno", BICHO, "Físico", 120), m("Acua Jet", AGUA, "Físico", 40));

        add(508, "Stoutland", NORMAL, null, 85, 110, 90, 45, 90, 80, "Equilibrado", false, false,
                g("bw2", "swsh"),
                m("Retribución", NORMAL, "Físico", 102), m("Triturar", SINIESTRO, "Físico", 80),
                m("Colmillo Hielo", HIELO, "Físico", 65), m("Fuerza Bruta", LUCHA, "Físico", 120));

        add(530, "Excadrill", TIERRA, ACERO, 110, 135, 60, 50, 65, 88, "Atacante Físico", false, false,
                g("bw2", "swsh", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Cabeza de Hierro", ACERO, "Físico", 80),
                m("Avalancha", ROCA, "Físico", 75), m("Tijera X", BICHO, "Físico", 80));

        add(542, "Leavanny", BICHO, PLANTA, 75, 103, 80, 70, 80, 92, "Atacante Físico", false, false,
                g("bw2", "sv"),
                m("Hoja Aguda", PLANTA, "Físico", 90), m("Tijera X", BICHO, "Físico", 80),
                m("Garra Umbría", FANTASMA, "Físico", 70), m("Danza Espada", NORMAL, "Estado", 0));

        add(549, "Lilligant", PLANTA, null, 70, 60, 75, 110, 75, 90, "Atacante Especial", false, false,
                g("bw2", "swsh", "sv"),
                m("Danza Aleteo", BICHO, "Estado", 0), m("Gigadrenado", PLANTA, "Especial", 75),
                m("Danza Pétalo", PLANTA, "Especial", 120), m("Somnífero", PLANTA, "Estado", 0));

        add(553, "Krookodile", TIERRA, SINIESTRO, 95, 117, 80, 65, 70, 92, "Atacante Físico", false, false,
                g("bw2", "xy", "swsh", "sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Triturar", SINIESTRO, "Físico", 80),
                m("Avalancha", ROCA, "Físico", 75), m("Demolición", LUCHA, "Físico", 75));

        add(555, "Darmanitan", FUEGO, null, 105, 140, 55, 30, 55, 95, "Atacante Físico", false, false,
                g("bw2", "swsh"),
                m("Envite Ígneo", FUEGO, "Físico", 120), m("Fuerza Bruta", LUCHA, "Físico", 120),
                m("Avalancha", ROCA, "Físico", 75), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(561, "Sigilyph", PSIQUICO, VOLADOR, 72, 58, 80, 103, 80, 97, "Atacante Especial", false, false,
                g("bw2", "xy", "swsh"),
                m("Psíquico", PSIQUICO, "Especial", 90), m("Tajo Aéreo", VOLADOR, "Especial", 75),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Energibola", PLANTA, "Especial", 90));

        add(571, "Zoroark", SINIESTRO, null, 60, 105, 60, 120, 60, 105, "Veloz", false, false,
                g("bw2", "xy", "swsh", "sv"),
                m("Pulso Noche", SINIESTRO, "Especial", 85), m("Lanzallamas", FUEGO, "Especial", 90),
                m("Onda Certera", LUCHA, "Especial", 120), m("Maquinación", SINIESTRO, "Estado", 0));

        add(593, "Jellicent", AGUA, FANTASMA, 100, 60, 70, 85, 105, 60, "Tanque", false, false,
                g("bw2", "swsh"),
                m("Escaldar", AGUA, "Especial", 80), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Recuperación", NORMAL, "Estado", 0));

        add(596, "Galvantula", BICHO, ELECTRICO, 70, 77, 60, 97, 60, 108, "Veloz", false, false,
                g("bw2", "swsh", "sv"),
                m("Trueno", ELECTRICO, "Especial", 110), m("Zumbido", BICHO, "Especial", 90),
                m("Energibola", PLANTA, "Especial", 90), m("Red Viscosa", BICHO, "Estado", 0));

        add(598, "Ferrothorn", PLANTA, ACERO, 74, 94, 131, 54, 116, 20, "Tanque", false, false,
                g("bw2", "xy", "swsh"),
                m("Latigazo", PLANTA, "Físico", 120), m("Giro Bola", ACERO, "Físico", 100),
                m("Drenadoras", PLANTA, "Estado", 0), m("Trampa Rocas", ROCA, "Estado", 0));

        add(609, "Chandelure", FANTASMA, FUEGO, 60, 55, 90, 145, 90, 80, "Atacante Especial", false, false,
                g("bw2", "xy", "swsh", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Energibola", PLANTA, "Especial", 90), m("Psíquico", PSIQUICO, "Especial", 90));

        add(612, "Haxorus", DRAGON, null, 76, 147, 90, 60, 70, 97, "Atacante Físico", false, false,
                g("bw2", "xy", "swsh", "sv"),
                m("Garra Dragón", DRAGON, "Físico", 80), m("Terremoto", TIERRA, "Físico", 100),
                m("Puya Nociva", VENENO, "Físico", 80), m("Danza Dragón", DRAGON, "Estado", 0));

        add(628, "Braviary", NORMAL, VOLADOR, 100, 123, 75, 57, 75, 80, "Atacante Físico", false, false,
                g("bw2", "swsh", "sv"),
                m("Pájaro Osado", VOLADOR, "Físico", 120), m("Fuerza Bruta", LUCHA, "Físico", 120),
                m("Retribución", NORMAL, "Físico", 102), m("Avalancha", ROCA, "Físico", 75));

        add(635, "Hydreigon", SINIESTRO, DRAGON, 92, 105, 90, 125, 90, 98, "Atacante Especial", false, false,
                g("bw2", "xy", "swsh", "sv"),
                m("Pulso Dragón", DRAGON, "Especial", 85), m("Pulso Umbrío", SINIESTRO, "Especial", 80),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Foco Resplandor", ACERO, "Especial", 80));

        add(637, "Volcarona", BICHO, FUEGO, 85, 60, 65, 135, 105, 100, "Atacante Especial", false, false,
                g("bw2", "swsh", "sv"),
                m("Danza Llama", FUEGO, "Especial", 80), m("Zumbido", BICHO, "Especial", 90),
                m("Gigadrenado", PLANTA, "Especial", 75), m("Danza Aleteo", BICHO, "Estado", 0));

        add(646, "Kyurem", DRAGON, HIELO, 125, 130, 90, 130, 90, 95, "Atacante Especial", false, true,
                g("bw2"),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Pulso Dragón", DRAGON, "Especial", 85),
                m("Tierra Viva", TIERRA, "Especial", 90), m("Foco Resplandor", ACERO, "Especial", 80));

        // ==================== KALOS (GEN 6) ====================
        add(652, "Chesnaught", PLANTA, LUCHA, 88, 107, 122, 74, 75, 64, "Tanque", true, false,
                g("xy", "sv"),
                m("Mazazo", PLANTA, "Físico", 120), m("Machada", LUCHA, "Físico", 100),
                m("Terremoto", TIERRA, "Físico", 100), m("Barrera Espinosa", PLANTA, "Estado", 0));

        add(655, "Delphox", FUEGO, PSIQUICO, 75, 69, 72, 114, 100, 104, "Atacante Especial", true, false,
                g("xy", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Psíquico", PSIQUICO, "Especial", 90),
                m("Bola Sombra", FANTASMA, "Especial", 80), m("Hierba Lazo", PLANTA, "Especial", 80));

        add(658, "Greninja", AGUA, SINIESTRO, 72, 95, 67, 103, 71, 122, "Veloz", true, false,
                g("xy", "sv"),
                m("Surf", AGUA, "Especial", 90), m("Pulso Umbrío", SINIESTRO, "Especial", 80),
                m("Rayo Hielo", HIELO, "Especial", 90), m("Paranormal", PSIQUICO, "Especial", 80));

        add(663, "Talonflame", FUEGO, VOLADOR, 78, 81, 71, 74, 69, 126, "Veloz", false, false,
                g("xy", "swsh", "sv"),
                m("Pájaro Osado", VOLADOR, "Físico", 120), m("Envite Ígneo", FUEGO, "Físico", 120),
                m("Ida y Vuelta", BICHO, "Físico", 70), m("Respiro", VOLADOR, "Estado", 0));

        add(681, "Aegislash", ACERO, FANTASMA, 60, 140, 140, 140, 140, 60, "Equilibrado", false, false,
                g("xy", "swsh"),
                m("Espada Santa", LUCHA, "Físico", 90), m("Cabeza de Hierro", ACERO, "Físico", 80),
                m("Sombra Vil", FANTASMA, "Físico", 40), m("Escudo Real", ACERO, "Estado", 0));

        add(695, "Heliolisk", ELECTRICO, NORMAL, 62, 55, 52, 109, 94, 109, "Veloz", false, false,
                g("xy", "swsh"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Surf", AGUA, "Especial", 90),
                m("Pulso Umbrío", SINIESTRO, "Especial", 80), m("Hierba Lazo", PLANTA, "Especial", 80));

        add(697, "Tyrantrum", ROCA, DRAGON, 82, 121, 119, 69, 59, 71, "Atacante Físico", false, false,
                g("xy", "swsh"),
                m("Testarazo", ROCA, "Físico", 150), m("Garra Dragón", DRAGON, "Físico", 80),
                m("Terremoto", TIERRA, "Físico", 100), m("Triturar", SINIESTRO, "Físico", 80));

        add(700, "Sylveon", HADA, null, 95, 65, 65, 110, 130, 60, "Atacante Especial", false, false,
                g("xy", "swsh", "sv"),
                m("Fuerza Lunar", HADA, "Especial", 95), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Psicocarga", PSIQUICO, "Especial", 80), m("Paz Mental", PSIQUICO, "Estado", 0));

        add(701, "Hawlucha", LUCHA, VOLADOR, 78, 92, 75, 74, 63, 118, "Veloz", false, false,
                g("xy", "swsh", "sv"),
                m("Plancha Voladora", LUCHA, "Físico", 100), m("Acróbata", VOLADOR, "Físico", 110),
                m("Puya Nociva", VENENO, "Físico", 80), m("Danza Espada", NORMAL, "Estado", 0));

        add(706, "Goodra", DRAGON, null, 90, 100, 70, 110, 150, 80, "Tanque", false, false,
                g("xy", "swsh", "sv"),
                m("Pulso Dragón", DRAGON, "Especial", 85), m("Lanzallamas", FUEGO, "Especial", 90),
                m("Rayo", ELECTRICO, "Especial", 90), m("Bomba Lodo", VENENO, "Especial", 90));

        add(715, "Noivern", VOLADOR, DRAGON, 85, 70, 80, 97, 80, 123, "Veloz", false, false,
                g("xy", "swsh", "sv"),
                m("Pulso Dragón", DRAGON, "Especial", 85), m("Tajo Aéreo", VOLADOR, "Especial", 75),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Estruendo", NORMAL, "Especial", 140));

        add(716, "Xerneas", HADA, null, 126, 131, 95, 131, 98, 99, "Atacante Especial", false, true,
                g("xy"),
                m("Fuerza Lunar", HADA, "Especial", 95), m("Rayo", ELECTRICO, "Especial", 90),
                m("Onda Certera", LUCHA, "Especial", 120), m("Geocontrol", HADA, "Estado", 0));

        // ==================== GALAR (GEN 8) ====================
        add(812, "Rillaboom", PLANTA, null, 100, 125, 90, 60, 70, 85, "Atacante Físico", true, false,
                g("swsh", "sv"),
                m("Batería Asalto", PLANTA, "Físico", 80), m("Fuerza Equina", TIERRA, "Físico", 95),
                m("Desarme", SINIESTRO, "Físico", 65), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(815, "Cinderace", FUEGO, null, 80, 116, 75, 65, 75, 119, "Veloz", true, false,
                g("swsh", "sv"),
                m("Balón Ígneo", FUEGO, "Físico", 120), m("Patada Salto Alta", LUCHA, "Físico", 130),
                m("Cabeza de Hierro", ACERO, "Físico", 80), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(818, "Inteleon", AGUA, null, 70, 85, 65, 125, 65, 120, "Veloz", true, false,
                g("swsh", "sv"),
                m("Disparo Certero", AGUA, "Especial", 80), m("Rayo Hielo", HIELO, "Especial", 90),
                m("Pulso Umbrío", SINIESTRO, "Especial", 80), m("Tajo Aéreo", VOLADOR, "Especial", 75));

        add(823, "Corviknight", VOLADOR, ACERO, 98, 87, 105, 53, 85, 67, "Tanque", false, false,
                g("swsh", "sv"),
                m("Pájaro Osado", VOLADOR, "Físico", 120), m("Cabeza de Hierro", ACERO, "Físico", 80),
                m("Plancha Corporal", LUCHA, "Físico", 80), m("Respiro", VOLADOR, "Estado", 0));

        add(839, "Coalossal", ROCA, FUEGO, 110, 80, 120, 80, 90, 30, "Tanque", false, false,
                g("swsh", "sv"),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Joya de Luz", ROCA, "Especial", 80),
                m("Tierra Viva", TIERRA, "Especial", 90), m("Escaldar", AGUA, "Especial", 80));

        add(849, "Toxtricity", ELECTRICO, VENENO, 75, 98, 70, 114, 70, 75, "Atacante Especial", false, false,
                g("swsh", "sv"),
                m("Amplificador", ELECTRICO, "Especial", 80), m("Onda Tóxica", VENENO, "Especial", 95),
                m("Estruendo", NORMAL, "Especial", 140), m("Voltiocambio", ELECTRICO, "Especial", 70));

        add(851, "Centiskorch", FUEGO, BICHO, 100, 115, 65, 90, 90, 65, "Atacante Físico", false, false,
                g("swsh"),
                m("Látigo Ígneo", FUEGO, "Físico", 80), m("Chupavidas", BICHO, "Físico", 80),
                m("Latigazo", PLANTA, "Físico", 120), m("Triturar", SINIESTRO, "Físico", 80));

        add(858, "Hatterene", PSIQUICO, HADA, 57, 90, 95, 136, 103, 29, "Atacante Especial", false, false,
                g("swsh", "sv"),
                m("Psíquico", PSIQUICO, "Especial", 90), m("Brillo Mágico", HADA, "Especial", 80),
                m("Llama Embrujada", FUEGO, "Especial", 75), m("Paz Mental", PSIQUICO, "Estado", 0));

        add(861, "Grimmsnarl", SINIESTRO, HADA, 95, 120, 65, 95, 75, 60, "Atacante Físico", false, false,
                g("swsh", "sv"),
                m("Choque Anímico", HADA, "Físico", 75), m("Lariat Oscuro", SINIESTRO, "Físico", 85),
                m("Puño Drenaje", LUCHA, "Físico", 75), m("Onda Trueno", ELECTRICO, "Estado", 0));

        add(879, "Copperajah", ACERO, null, 122, 130, 69, 80, 69, 30, "Atacante Físico", false, false,
                g("swsh", "sv"),
                m("Cabeza de Hierro", ACERO, "Físico", 80), m("Fuerza Equina", TIERRA, "Físico", 95),
                m("Carantoña", HADA, "Físico", 90), m("Latigazo", PLANTA, "Físico", 120));

        add(887, "Dragapult", DRAGON, FANTASMA, 88, 120, 75, 100, 75, 142, "Veloz", false, false,
                g("swsh", "sv"),
                m("Dracoflechas", DRAGON, "Físico", 100), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Lanzallamas", FUEGO, "Especial", 90), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(888, "Zacian", HADA, ACERO, 92, 150, 115, 80, 115, 148, "Atacante Físico", false, true,
                g("swsh"),
                m("Tajo Supremo", ACERO, "Físico", 100), m("Carantoña", HADA, "Físico", 90),
                m("A Bocajarro", LUCHA, "Físico", 120), m("Voltio Cruel", ELECTRICO, "Físico", 90));

        // ==================== PALDEA (GEN 9) ====================
        add(908, "Meowscarada", PLANTA, SINIESTRO, 76, 110, 70, 81, 70, 123, "Veloz", true, false,
                g("sv"),
                m("Truco Floral", PLANTA, "Físico", 70), m("Desarme", SINIESTRO, "Físico", 65),
                m("Carantoña", HADA, "Físico", 90), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(911, "Skeledirge", FUEGO, FANTASMA, 104, 75, 100, 110, 75, 66, "Tanque", true, false,
                g("sv"),
                m("Canto Ardiente", FUEGO, "Especial", 80), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Tierra Viva", TIERRA, "Especial", 90), m("Relajo", NORMAL, "Estado", 0));

        add(914, "Quaquaval", AGUA, LUCHA, 85, 120, 80, 85, 75, 85, "Atacante Físico", true, false,
                g("sv"),
                m("Danza Acuática", AGUA, "Físico", 80), m("A Bocajarro", LUCHA, "Físico", 120),
                m("Pirueta Helada", HIELO, "Físico", 80), m("Pájaro Osado", VOLADOR, "Físico", 120));

        add(923, "Pawmot", ELECTRICO, LUCHA, 70, 115, 70, 70, 60, 105, "Veloz", false, false,
                g("sv"),
                m("Electropalma", ELECTRICO, "Físico", 120), m("A Bocajarro", LUCHA, "Físico", 120),
                m("Puño Hielo", HIELO, "Físico", 75), m("Plegaria Vital", NORMAL, "Estado", 0));

        add(934, "Garganacl", ROCA, null, 100, 100, 130, 45, 90, 35, "Tanque", false, false,
                g("sv"),
                m("Salazón", ROCA, "Físico", 40), m("Plancha Corporal", LUCHA, "Físico", 80),
                m("Terremoto", TIERRA, "Físico", 100), m("Recuperación", NORMAL, "Estado", 0));

        add(936, "Armarouge", FUEGO, PSIQUICO, 85, 60, 100, 125, 80, 75, "Atacante Especial", false, false,
                g("sv"),
                m("Cañón Armadura", FUEGO, "Especial", 120), m("Psíquico", PSIQUICO, "Especial", 90),
                m("Energibola", PLANTA, "Especial", 90), m("Esfera Aural", LUCHA, "Especial", 80));

        add(937, "Ceruledge", FUEGO, FANTASMA, 75, 125, 80, 60, 100, 85, "Atacante Físico", false, false,
                g("sv"),
                m("Espada Lamento", FUEGO, "Físico", 90), m("Garra Umbría", FANTASMA, "Físico", 70),
                m("A Bocajarro", LUCHA, "Físico", 120), m("Sombra Vil", FANTASMA, "Físico", 40));

        add(939, "Bellibolt", ELECTRICO, null, 109, 64, 91, 103, 83, 45, "Tanque", false, false,
                g("sv"),
                m("Carga Parábola", ELECTRICO, "Especial", 65), m("Agua Lodosa", AGUA, "Especial", 90),
                m("Relajo", NORMAL, "Estado", 0), m("Voltiocambio", ELECTRICO, "Especial", 70));

        add(941, "Kilowattrel", ELECTRICO, VOLADOR, 70, 70, 60, 105, 60, 125, "Veloz", false, false,
                g("sv"),
                m("Rayo", ELECTRICO, "Especial", 90), m("Tajo Aéreo", VOLADOR, "Especial", 75),
                m("Voltiocambio", ELECTRICO, "Especial", 70), m("Viento Afín", VOLADOR, "Estado", 0));

        add(959, "Tinkaton", HADA, ACERO, 85, 75, 77, 70, 105, 94, "Equilibrado", false, false,
                g("sv"),
                m("Martillo Colosal", ACERO, "Físico", 160), m("Carantoña", HADA, "Físico", 90),
                m("Desarme", SINIESTRO, "Físico", 65), m("Sorpresa", NORMAL, "Físico", 40));

        add(964, "Palafin", AGUA, null, 100, 160, 97, 106, 87, 100, "Atacante Físico", false, false,
                g("sv"),
                m("Envite Acuático", AGUA, "Físico", 120), m("Puño Jet", AGUA, "Físico", 60),
                m("A Bocajarro", LUCHA, "Físico", 120), m("Puño Hielo", HIELO, "Físico", 75));

        add(977, "Dondozo", AGUA, null, 150, 100, 115, 65, 65, 35, "Tanque", false, false,
                g("sv"),
                m("Envite Acuático", AGUA, "Físico", 120), m("Terremoto", TIERRA, "Físico", 100),
                m("Alud", HIELO, "Físico", 60), m("Plancha Corporal", LUCHA, "Físico", 80));

        add(979, "Annihilape", LUCHA, FANTASMA, 110, 115, 80, 50, 90, 90, "Atacante Físico", false, false,
                g("sv"),
                m("Puño Furia", FANTASMA, "Físico", 100), m("Puño Drenaje", LUCHA, "Físico", 75),
                m("Puño Hielo", HIELO, "Físico", 75), m("Corpulencia", LUCHA, "Estado", 0));

        add(980, "Clodsire", VENENO, TIERRA, 130, 75, 60, 45, 100, 20, "Tanque", false, false,
                g("sv"),
                m("Terremoto", TIERRA, "Físico", 100), m("Puya Nociva", VENENO, "Físico", 80),
                m("Recuperación", NORMAL, "Estado", 0), m("Tóxico", VENENO, "Estado", 0));

        add(983, "Kingambit", SINIESTRO, ACERO, 100, 135, 120, 60, 85, 50, "Atacante Físico", false, false,
                g("sv"),
                m("Genuflexión", SINIESTRO, "Físico", 85), m("Cabeza de Hierro", ACERO, "Físico", 80),
                m("Golpe Bajo", SINIESTRO, "Físico", 70), m("Danza Espada", NORMAL, "Estado", 0));

        add(998, "Baxcalibur", DRAGON, HIELO, 115, 145, 92, 75, 86, 87, "Atacante Físico", false, false,
                g("sv"),
                m("Asalto Espadón", DRAGON, "Físico", 120), m("Chuzos", HIELO, "Físico", 85),
                m("Terremoto", TIERRA, "Físico", 100), m("Canto Helado", HIELO, "Físico", 40));

        add(1000, "Gholdengo", ACERO, FANTASMA, 87, 60, 95, 133, 91, 84, "Atacante Especial", false, false,
                g("sv"),
                m("Fiebre Dorada", ACERO, "Especial", 120), m("Bola Sombra", FANTASMA, "Especial", 80),
                m("Rayo", ELECTRICO, "Especial", 90), m("Maquinación", SINIESTRO, "Estado", 0));

        add(1007, "Koraidon", LUCHA, DRAGON, 100, 135, 115, 85, 100, 135, "Atacante Físico", false, true,
                g("sv"),
                m("Nitrochoque", LUCHA, "Físico", 100), m("Garra Dragón", DRAGON, "Físico", 80),
                m("Envite Ígneo", FUEGO, "Físico", 120), m("Ida y Vuelta", BICHO, "Físico", 70));

        add(1008, "Miraidon", ELECTRICO, DRAGON, 100, 85, 100, 135, 115, 135, "Atacante Especial", false, true,
                g("sv"),
                m("Electroderrape", ELECTRICO, "Especial", 100), m("Pulso Dragón", DRAGON, "Especial", 85),
                m("Brillo Mágico", HADA, "Especial", 80), m("Voltiocambio", ELECTRICO, "Especial", 70));
    }

    private static Set<String> g(String... ids) {
        return new LinkedHashSet<>(Arrays.asList(ids));
    }

    private static Move m(String name, PokemonType type, String category, int power) {
        return new Move(name, type, category, power);
    }

    private static void add(int id, String name, PokemonType t1, PokemonType t2,
                            int hp, int atk, int def, int spa, int spd, int spe,
                            String role, boolean starter, boolean legendary,
                            Set<String> games, Move... moves) {
        BY_ID.put(id, new Pokemon(id, name, t1, t2, hp, atk, def, spa, spd, spe,
                role, starter, legendary, games, List.of(moves)));
    }

    public static Pokemon getById(int id) {
        return BY_ID.get(id);
    }

    public static List<Pokemon> getByGame(String gameId) {
        List<Pokemon> list = new ArrayList<>();
        for (Pokemon p : BY_ID.values()) {
            if (p.getGames().contains(gameId)) {
                list.add(p);
            }
        }
        return list;
    }

    public static Collection<Pokemon> getAll() {
        return BY_ID.values();
    }
}
