package com.teambuilder.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import com.teambuilder.data.GameDatabase;
import com.teambuilder.data.PokemonDatabase;
import com.teambuilder.data.TeamStorage;
import com.teambuilder.engine.TeamAnalysis;
import com.teambuilder.engine.TeamGenerator;
import com.teambuilder.model.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.Executors;

public class TeambuilderServer {
    private final int port;
    private final TeamStorage storage = new TeamStorage();
    private final Path webRoot = Path.of("web").toAbsolutePath().normalize();

    public TeambuilderServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/api/games", this::handleGames);
        server.createContext("/api/pokemon", this::handlePokemon);
        server.createContext("/api/analyze", this::handleAnalyze);
        server.createContext("/api/generate", this::handleGenerate);
        server.createContext("/api/teams", this::handleTeams);
        server.createContext("/", this::handleStatic);
        server.setExecutor(Executors.newFixedThreadPool(8));
        server.start();
        System.out.println("====================================================");
        System.out.println("  Pokemon Teambuilder Web Server iniciado!");
        System.out.println("  Abre en tu navegador: http://localhost:" + port);
        System.out.println("====================================================");
    }

    private void handleGames(HttpExchange ex) throws IOException {
        if (!"GET".equalsIgnoreCase(ex.getRequestMethod())) {
            sendJson(ex, 405, "{\"error\":\"Method not allowed\"}");
            return;
        }
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        for (GameInfo g : GameDatabase.getAllGames()) {
            if (i++ > 0) sb.append(",");
            sb.append(gameToJson(g));
        }
        sb.append("]");
        sendJson(ex, 200, sb.toString());
    }

    private void handlePokemon(HttpExchange ex) throws IOException {
        if (!"GET".equalsIgnoreCase(ex.getRequestMethod())) {
            sendJson(ex, 405, "{\"error\":\"Method not allowed\"}");
            return;
        }
        Map<String, String> query = parseQuery(ex.getRequestURI());
        String gameId = query.getOrDefault("game", "emerald");
        GameInfo game = GameDatabase.getById(gameId);
        List<Pokemon> list = PokemonDatabase.getByGame(game.getId());

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(pokemonToJson(list.get(i), game.hasFairyType()));
        }
        sb.append("]");
        sendJson(ex, 200, sb.toString());
    }

    private void handleAnalyze(HttpExchange ex) throws IOException {
        if (!"POST".equalsIgnoreCase(ex.getRequestMethod())) {
            sendJson(ex, 405, "{\"error\":\"Method not allowed\"}");
            return;
        }
        Map<String, Object> body = JsonUtil.parseObject(readBody(ex));
        String gameId = stringVal(body.get("gameId"), "emerald");
        GameInfo game = GameDatabase.getById(gameId);
        List<Integer> ids = intListVal(body.get("pokemonIds"));

        List<Pokemon> team = new ArrayList<>();
        for (Integer id : ids) {
            Pokemon p = PokemonDatabase.getById(id);
            if (p != null) team.add(p);
        }
        TeamAnalysis.Result res = TeamAnalysis.analyze(team, game);
        sendJson(ex, 200, analysisToJson(res));
    }

    private void handleGenerate(HttpExchange ex) throws IOException {
        if (!"POST".equalsIgnoreCase(ex.getRequestMethod())) {
            sendJson(ex, 405, "{\"error\":\"Method not allowed\"}");
            return;
        }
        Map<String, Object> body = JsonUtil.parseObject(readBody(ex));
        String gameId = stringVal(body.get("gameId"), "emerald");
        GameInfo game = GameDatabase.getById(gameId);
        List<Integer> lockedIds = intListVal(body.get("lockedIds"));
        String starterPref = stringVal(body.get("starterPref"), "ANY");
        boolean includeLegendaries = Boolean.TRUE.equals(body.get("includeLegendaries"));
        String style = stringVal(body.get("style"), "BALANCED");

        List<Pokemon> team = TeamGenerator.generateTeam(game, lockedIds, starterPref, includeLegendaries, style);
        TeamAnalysis.Result analysis = TeamAnalysis.analyze(team, game);

        StringBuilder sb = new StringBuilder("{");
        sb.append("\"team\":[");
        for (int i = 0; i < team.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(pokemonToJson(team.get(i), game.hasFairyType()));
        }
        sb.append("],\"analysis\":").append(analysisToJson(analysis)).append("}");
        sendJson(ex, 200, sb.toString());
    }

    private void handleTeams(HttpExchange ex) throws IOException {
        String method = ex.getRequestMethod().toUpperCase();
        String path = ex.getRequestURI().getPath();

        if ("GET".equals(method)) {
            List<SavedTeam> teams = storage.loadAll();
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < teams.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(savedTeamToJson(teams.get(i)));
            }
            sb.append("]");
            sendJson(ex, 200, sb.toString());
        } else if ("POST".equals(method)) {
            Map<String, Object> body = JsonUtil.parseObject(readBody(ex));
            String id = body.get("id") != null ? String.valueOf(body.get("id")) : null;
            String name = stringVal(body.get("name"), "Equipo sin nombre").trim();
            if (name.isEmpty()) name = "Equipo sin nombre";
            String gameId = stringVal(body.get("gameId"), "emerald");
            List<Integer> pokemonIds = intListVal(body.get("pokemonIds"));
            String notes = stringVal(body.get("notes"), "");
            SavedTeam saved = storage.save(id, name, gameId, pokemonIds, notes);
            sendJson(ex, 200, savedTeamToJson(saved));
        } else if ("DELETE".equals(method)) {
            String prefix = "/api/teams/";
            if (!path.startsWith(prefix) || path.length() <= prefix.length()) {
                sendJson(ex, 400, "{\"error\":\"Missing team id\"}");
                return;
            }
            String id = path.substring(prefix.length());
            boolean ok = storage.delete(id);
            sendJson(ex, ok ? 200 : 404, ok ? "{\"deleted\":true}" : "{\"error\":\"Not found\"}");
        } else {
            sendJson(ex, 405, "{\"error\":\"Method not allowed\"}");
        }
    }

    private void handleStatic(HttpExchange ex) throws IOException {
        String reqPath = ex.getRequestURI().getPath();
        if (reqPath.equals("/") || reqPath.isEmpty()) {
            reqPath = "/index.html";
        }
        Path target = webRoot.resolve(reqPath.substring(1)).normalize();
        if (!target.startsWith(webRoot) || !Files.exists(target) || Files.isDirectory(target)) {
            byte[] notFound = "404 Not Found".getBytes(StandardCharsets.UTF_8);
            ex.sendResponseHeaders(404, notFound.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(notFound);
            }
            return;
        }
        String mime = guessMime(target.getFileName().toString());
        byte[] bytes = Files.readAllBytes(target);
        ex.getResponseHeaders().set("Content-Type", mime);
        ex.getResponseHeaders().set("Cache-Control", "no-cache");
        ex.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    // ==================== JSON SERIALIZERS ====================

    private String gameToJson(GameInfo g) {
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"id\":").append(JsonUtil.quote(g.getId())).append(",");
        sb.append("\"name\":").append(JsonUtil.quote(g.getName())).append(",");
        sb.append("\"region\":").append(JsonUtil.quote(g.getRegion())).append(",");
        sb.append("\"generation\":").append(g.getGeneration()).append(",");
        sb.append("\"hasFairyType\":").append(g.hasFairyType()).append(",");
        sb.append("\"accentColor\":").append(JsonUtil.quote(g.getAccentColor())).append(",");
        sb.append("\"description\":").append(JsonUtil.quote(g.getDescription())).append(",");
        sb.append("\"pokemonCount\":").append(PokemonDatabase.getByGame(g.getId()).size()).append(",");
        sb.append("\"bosses\":[");
        for (int i = 0; i < g.getBosses().size(); i++) {
            if (i > 0) sb.append(",");
            GymLeader b = g.getBosses().get(i);
            sb.append("{\"name\":").append(JsonUtil.quote(b.name()))
              .append(",\"title\":").append(JsonUtil.quote(b.title()))
              .append(",\"specialtyType\":").append(typeToJson(b.specialtyType()))
              .append("}");
        }
        sb.append("]}");
        return sb.toString();
    }

    private String typeToJson(PokemonType t) {
        if (t == null) return "null";
        return "{\"key\":" + JsonUtil.quote(t.name())
                + ",\"name\":" + JsonUtil.quote(t.getDisplayName())
                + ",\"color\":" + JsonUtil.quote(t.getColor()) + "}";
    }

    private String pokemonToJson(Pokemon p, boolean hasFairy) {
        PokemonType t1 = p.getEffectiveType1(hasFairy);
        PokemonType t2 = p.getEffectiveType2(hasFairy);
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"id\":").append(p.getId()).append(",");
        sb.append("\"name\":").append(JsonUtil.quote(p.getName())).append(",");
        sb.append("\"spriteUrl\":").append(JsonUtil.quote(p.getSpriteUrl())).append(",");
        sb.append("\"type1\":").append(typeToJson(t1)).append(",");
        sb.append("\"type2\":").append(typeToJson(t2)).append(",");
        sb.append("\"stats\":{");
        sb.append("\"hp\":").append(p.getHp()).append(",");
        sb.append("\"atk\":").append(p.getAtk()).append(",");
        sb.append("\"def\":").append(p.getDef()).append(",");
        sb.append("\"spa\":").append(p.getSpa()).append(",");
        sb.append("\"spd\":").append(p.getSpd()).append(",");
        sb.append("\"spe\":").append(p.getSpe()).append(",");
        sb.append("\"bst\":").append(p.getBst());
        sb.append("},");
        sb.append("\"role\":").append(JsonUtil.quote(p.getRole())).append(",");
        sb.append("\"starter\":").append(p.isStarter()).append(",");
        sb.append("\"legendary\":").append(p.isLegendary()).append(",");
        sb.append("\"moves\":[");
        for (int i = 0; i < p.getMoves().size(); i++) {
            if (i > 0) sb.append(",");
            Move mv = p.getMoves().get(i);
            PokemonType mt = (!hasFairy && mv.type() == PokemonType.HADA) ? PokemonType.NORMAL : mv.type();
            sb.append("{\"name\":").append(JsonUtil.quote(mv.name()))
              .append(",\"type\":").append(typeToJson(mt))
              .append(",\"category\":").append(JsonUtil.quote(mv.category()))
              .append(",\"power\":").append(mv.power())
              .append("}");
        }
        sb.append("]}");
        return sb.toString();
    }

    private String analysisToJson(TeamAnalysis.Result r) {
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"synergyScore\":").append(r.synergyScore()).append(",");
        sb.append("\"grade\":").append(JsonUtil.quote(r.grade())).append(",");
        sb.append("\"avgBst\":").append(r.avgBst()).append(",");
        sb.append("\"avgStats\":{")
          .append("\"hp\":").append(r.avgHp()).append(",")
          .append("\"atk\":").append(r.avgAtk()).append(",")
          .append("\"def\":").append(r.avgDef()).append(",")
          .append("\"spa\":").append(r.avgSpa()).append(",")
          .append("\"spd\":").append(r.avgSpd()).append(",")
          .append("\"spe\":").append(r.avgSpe())
          .append("},");
        sb.append("\"physicalCount\":").append(r.physicalCount()).append(",");
        sb.append("\"specialCount\":").append(r.specialCount()).append(",");

        sb.append("\"defense\":[");
        for (int i = 0; i < r.defense().size(); i++) {
            if (i > 0) sb.append(",");
            var d = r.defense().get(i);
            sb.append("{\"type\":").append(typeToJson(d.type()))
              .append(",\"weak\":").append(d.weakCount())
              .append(",\"quadWeak\":").append(d.quadWeakCount())
              .append(",\"resist\":").append(d.resistCount())
              .append(",\"immune\":").append(d.immuneCount())
              .append("}");
        }
        sb.append("],");

        sb.append("\"offense\":[");
        int oi = 0;
        for (var entry : r.offenseCoverage().entrySet()) {
            if (oi++ > 0) sb.append(",");
            sb.append("{\"type\":").append(typeToJson(entry.getKey()))
              .append(",\"count\":").append(entry.getValue())
              .append("}");
        }
        sb.append("],");

        sb.append("\"bossMatchups\":[");
        for (int i = 0; i < r.bossMatchups().size(); i++) {
            if (i > 0) sb.append(",");
            var bm = r.bossMatchups().get(i);
            sb.append("{\"bossName\":").append(JsonUtil.quote(bm.bossName()))
              .append(",\"title\":").append(JsonUtil.quote(bm.title()))
              .append(",\"specialtyType\":").append(typeToJson(bm.specialtyType()))
              .append(",\"counters\":").append(bm.counters())
              .append(",\"weakMembers\":").append(bm.weakMembers())
              .append(",\"rating\":").append(JsonUtil.quote(bm.rating()))
              .append("}");
        }
        sb.append("],");

        sb.append("\"recommendations\":[");
        for (int i = 0; i < r.recommendations().size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(JsonUtil.quote(r.recommendations().get(i)));
        }
        sb.append("]}");
        return sb.toString();
    }

    private String savedTeamToJson(SavedTeam t) {
        GameInfo game = GameDatabase.getById(t.getGameId());
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"id\":").append(JsonUtil.quote(t.getId())).append(",");
        sb.append("\"name\":").append(JsonUtil.quote(t.getName())).append(",");
        sb.append("\"gameId\":").append(JsonUtil.quote(t.getGameId())).append(",");
        sb.append("\"gameName\":").append(JsonUtil.quote(game.getName())).append(",");
        sb.append("\"accentColor\":").append(JsonUtil.quote(game.getAccentColor())).append(",");
        sb.append("\"createdAt\":").append(JsonUtil.quote(t.getCreatedAt())).append(",");
        sb.append("\"notes\":").append(JsonUtil.quote(t.getNotes())).append(",");
        sb.append("\"pokemonIds\":[");
        for (int i = 0; i < t.getPokemonIds().size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(t.getPokemonIds().get(i));
        }
        sb.append("],\"members\":[");
        int mi = 0;
        for (Integer pid : t.getPokemonIds()) {
            Pokemon p = PokemonDatabase.getById(pid);
            if (p != null) {
                if (mi++ > 0) sb.append(",");
                sb.append("{\"id\":").append(p.getId())
                  .append(",\"name\":").append(JsonUtil.quote(p.getName()))
                  .append(",\"spriteUrl\":").append(JsonUtil.quote(p.getSpriteUrl()))
                  .append("}");
            }
        }
        sb.append("]}");
        return sb.toString();
    }

    // ==================== HELPERS ====================

    private void sendJson(HttpExchange ex, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.getResponseHeaders().set("Cache-Control", "no-store");
        ex.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    private String readBody(HttpExchange ex) throws IOException {
        try (InputStream is = ex.getRequestBody()) {
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private Map<String, String> parseQuery(URI uri) {
        Map<String, String> map = new HashMap<>();
        String q = uri.getRawQuery();
        if (q == null || q.isEmpty()) return map;
        for (String pair : q.split("&")) {
            int idx = pair.indexOf('=');
            if (idx > 0) {
                map.put(pair.substring(0, idx), pair.substring(idx + 1));
            }
        }
        return map;
    }

    private String stringVal(Object obj, String def) {
        return obj == null ? def : String.valueOf(obj);
    }

    private List<Integer> intListVal(Object obj) {
        List<Integer> list = new ArrayList<>();
        if (obj instanceof List<?> raw) {
            for (Object item : raw) {
                if (item instanceof Number n) list.add(n.intValue());
            }
        }
        return list;
    }

    private String guessMime(String filename) {
        String lower = filename.toLowerCase();
        if (lower.endsWith(".html")) return "text/html; charset=utf-8";
        if (lower.endsWith(".css")) return "text/css; charset=utf-8";
        if (lower.endsWith(".js")) return "application/javascript; charset=utf-8";
        if (lower.endsWith(".svg")) return "image/svg+xml";
        if (lower.endsWith(".png")) return "image/png";
        if (lower.endsWith(".json")) return "application/json; charset=utf-8";
        return "application/octet-stream";
    }
}
