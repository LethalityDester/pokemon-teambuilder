package com.teambuilder.data;

import com.teambuilder.model.GameInfo;
import com.teambuilder.model.GymLeader;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.teambuilder.model.PokemonType.*;

public class GameDatabase {
    private static final Map<String, GameInfo> GAMES = new LinkedHashMap<>();

    static {
        add(new GameInfo(
                "frlg",
                "Rojo Fuego / Verde Hoja",
                "Kanto",
                3,
                false,
                "#ef4444",
                "Remakes clásicos de Kanto (Gen 3). Sin tipo Hada; gran protagonismo de tipos Agua, Eléctrico, Psíquico y Tierra.",
                List.of(3, 6, 9),
                List.of(
                        new GymLeader("Brock", "1.er Gimnasio", ROCA),
                        new GymLeader("Misty", "2.º Gimnasio", AGUA),
                        new GymLeader("Lt. Surge", "3.er Gimnasio", ELECTRICO),
                        new GymLeader("Erika", "4.º Gimnasio", PLANTA),
                        new GymLeader("Koga", "5.º Gimnasio", VENENO),
                        new GymLeader("Sabrina", "6.º Gimnasio", PSIQUICO),
                        new GymLeader("Blaine", "7.º Gimnasio", FUEGO),
                        new GymLeader("Giovanni", "8.º Gimnasio", TIERRA),
                        new GymLeader("Lorelei", "Alto Mando", HIELO),
                        new GymLeader("Bruno", "Alto Mando", LUCHA),
                        new GymLeader("Agatha", "Alto Mando", FANTASMA),
                        new GymLeader("Lance", "Alto Mando", DRAGON)
                )
        ));

        add(new GameInfo(
                "emerald",
                "Pokémon Esmeralda",
                "Hoenn",
                3,
                false,
                "#10b981",
                "La aventura definitiva de Hoenn. Mucha presencia de tipo Agua, Eléctrico y Dragón en el tramo final.",
                List.of(254, 257, 260),
                List.of(
                        new GymLeader("Petra", "1.er Gimnasio", ROCA),
                        new GymLeader("Marcial", "2.º Gimnasio", LUCHA),
                        new GymLeader("Erico", "3.er Gimnasio", ELECTRICO),
                        new GymLeader("Candela", "4.º Gimnasio", FUEGO),
                        new GymLeader("Norman", "5.º Gimnasio", NORMAL),
                        new GymLeader("Alana", "6.º Gimnasio", VOLADOR),
                        new GymLeader("Vito y Leti", "7.º Gimnasio", PSIQUICO),
                        new GymLeader("Galano", "8.º Gimnasio", AGUA),
                        new GymLeader("Sixto", "Alto Mando", SINIESTRO),
                        new GymLeader("Fátima", "Alto Mando", FANTASMA),
                        new GymLeader("Nívea", "Alto Mando", HIELO),
                        new GymLeader("Dracón", "Alto Mando", DRAGON),
                        new GymLeader("Plubio", "Campeón", AGUA)
                )
        ));

        add(new GameInfo(
                "platinum",
                "Pokémon Platino",
                "Sinnoh",
                4,
                false,
                "#64748b",
                "Pokédex ampliada de Sinnoh y una de las Ligas más exigentes, culminando contra Cintia y su Garchomp.",
                List.of(389, 392, 395),
                List.of(
                        new GymLeader("Roco", "1.er Gimnasio", ROCA),
                        new GymLeader("Gardenia", "2.º Gimnasio", PLANTA),
                        new GymLeader("Fantina", "3.er Gimnasio", FANTASMA),
                        new GymLeader("Brega", "4.º Gimnasio", LUCHA),
                        new GymLeader("Mananti", "5.º Gimnasio", AGUA),
                        new GymLeader("Acerón", "6.º Gimnasio", ACERO),
                        new GymLeader("Inverna", "7.º Gimnasio", HIELO),
                        new GymLeader("Lectro", "8.º Gimnasio", ELECTRICO),
                        new GymLeader("Alecrán", "Alto Mando", BICHO),
                        new GymLeader("Gaia", "Alto Mando", TIERRA),
                        new GymLeader("Fausto", "Alto Mando", FUEGO),
                        new GymLeader("Delos", "Alto Mando", PSIQUICO),
                        new GymLeader("Cintia", "Campeona", DRAGON)
                )
        ));

        add(new GameInfo(
                "hgss",
                "HeartGold / SoulSilver",
                "Johto y Kanto",
                4,
                false,
                "#f59e0b",
                "Doble región con 16 medallas. Requiere cobertura variada contra Dragón (Débora y Lance), Hielo y Siniestro.",
                List.of(154, 157, 160),
                List.of(
                        new GymLeader("Pegaso", "1.er Gimnasio", VOLADOR),
                        new GymLeader("Antón", "2.º Gimnasio", BICHO),
                        new GymLeader("Blanca", "3.er Gimnasio", NORMAL),
                        new GymLeader("Morti", "4.º Gimnasio", FANTASMA),
                        new GymLeader("Aníbal", "5.º Gimnasio", LUCHA),
                        new GymLeader("Yasmina", "6.º Gimnasio", ACERO),
                        new GymLeader("Fredo", "7.º Gimnasio", HIELO),
                        new GymLeader("Débora", "8.º Gimnasio", DRAGON),
                        new GymLeader("Mento", "Alto Mando", PSIQUICO),
                        new GymLeader("Koga", "Alto Mando", VENENO),
                        new GymLeader("Bruno", "Alto Mando", LUCHA),
                        new GymLeader("Karen", "Alto Mando", SINIESTRO),
                        new GymLeader("Lance", "Campeón", DRAGON)
                )
        ));

        add(new GameInfo(
                "bw2",
                "Negro 2 / Blanco 2",
                "Teselia",
                5,
                false,
                "#3b82f6",
                "Una de las Pokédex regionales más completas y equilibradas de la saga, con grandes atacantes y jefes exigentes.",
                List.of(497, 500, 503),
                List.of(
                        new GymLeader("Cheren", "1.er Gimnasio", NORMAL),
                        new GymLeader("Hiedra", "2.º Gimnasio", VENENO),
                        new GymLeader("Camus", "3.er Gimnasio", BICHO),
                        new GymLeader("Camila", "4.º Gimnasio", ELECTRICO),
                        new GymLeader("Yakón", "5.º Gimnasio", TIERRA),
                        new GymLeader("Gerania", "6.º Gimnasio", VOLADOR),
                        new GymLeader("Lirio", "7.º Gimnasio", DRAGON),
                        new GymLeader("Ciprián", "8.º Gimnasio", AGUA),
                        new GymLeader("Anís", "Alto Mando", FANTASMA),
                        new GymLeader("Aza", "Alto Mando", SINIESTRO),
                        new GymLeader("Catleya", "Alto Mando", PSIQUICO),
                        new GymLeader("Lotto", "Alto Mando", LUCHA),
                        new GymLeader("Iris", "Campeona", DRAGON)
                )
        ));

        add(new GameInfo(
                "xy",
                "Pokémon X / Y",
                "Kalos",
                6,
                true,
                "#8b5cf6",
                "Debut del tipo Hada y acceso temprano a una enorme variedad de especies de Kalos y Kanto.",
                List.of(652, 655, 658),
                List.of(
                        new GymLeader("Violeta", "1.er Gimnasio", BICHO),
                        new GymLeader("Lino", "2.º Gimnasio", ROCA),
                        new GymLeader("Corelia", "3.er Gimnasio", LUCHA),
                        new GymLeader("Amaro", "4.º Gimnasio", PLANTA),
                        new GymLeader("Lem", "5.º Gimnasio", ELECTRICO),
                        new GymLeader("Valeria", "6.º Gimnasio", HADA),
                        new GymLeader("Ástrid", "7.º Gimnasio", PSIQUICO),
                        new GymLeader("Édel", "8.º Gimnasio", HIELO),
                        new GymLeader("Malva", "Alto Mando", FUEGO),
                        new GymLeader("Narciso", "Alto Mando", AGUA),
                        new GymLeader("Tileo", "Alto Mando", ACERO),
                        new GymLeader("Drácena", "Alto Mando", DRAGON),
                        new GymLeader("Dianta", "Campeona", HADA)
                )
        ));

        add(new GameInfo(
                "swsh",
                "Espada / Escudo",
                "Galar",
                8,
                true,
                "#06b6d4",
                "El Área Silvestre permite armar equipos muy variados desde el principio con tipos modernos y gran potencia.",
                List.of(812, 815, 818),
                List.of(
                        new GymLeader("Percy", "1.er Gimnasio", PLANTA),
                        new GymLeader("Cathy", "2.º Gimnasio", AGUA),
                        new GymLeader("Naboru", "3.er Gimnasio", FUEGO),
                        new GymLeader("Judith / Alistair", "4.º Gimnasio", LUCHA),
                        new GymLeader("Sally", "5.º Gimnasio", HADA),
                        new GymLeader("Gordie / Mel", "6.º Gimnasio", ROCA),
                        new GymLeader("Nerio", "7.º Gimnasio", SINIESTRO),
                        new GymLeader("Roy", "8.º Gimnasio", DRAGON),
                        new GymLeader("Lionel", "Campeón", FUEGO)
                )
        ));

        add(new GameInfo(
                "sv",
                "Escarlata / Púrpura",
                "Paldea",
                9,
                true,
                "#ec4899",
                "Mundo abierto de Paldea con 18 objetivos entre Gimnasios, Team Star y Pokémon Dominantes. Incluye tipo Hada.",
                List.of(908, 911, 914),
                List.of(
                        new GymLeader("Araceli", "Gimnasio", BICHO),
                        new GymLeader("Brais", "Gimnasio", PLANTA),
                        new GymLeader("e-Nigma", "Gimnasio", ELECTRICO),
                        new GymLeader("Fuco", "Gimnasio", AGUA),
                        new GymLeader("Laureano", "Gimnasio", NORMAL),
                        new GymLeader("Lima", "Gimnasio", FANTASMA),
                        new GymLeader("Tuli", "Gimnasio", PSIQUICO),
                        new GymLeader("Grusha", "Gimnasio", HIELO),
                        new GymLeader("Cayena", "Alto Mando", TIERRA),
                        new GymLeader("Pola", "Alto Mando", ACERO),
                        new GymLeader("Laureano", "Alto Mando", VOLADOR),
                        new GymLeader("Hesperio", "Alto Mando", DRAGON),
                        new GymLeader("Ságita", "Campeona", ROCA)
                )
        ));
    }

    private static void add(GameInfo game) {
        GAMES.put(game.getId(), game);
    }

    public static Collection<GameInfo> getAllGames() {
        return GAMES.values();
    }

    public static GameInfo getById(String id) {
        if (id == null) return GAMES.get("emerald");
        return GAMES.getOrDefault(id.toLowerCase(), GAMES.get("emerald"));
    }
}
