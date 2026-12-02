package com.teambuilder.data;

import com.teambuilder.model.SavedTeam;
import com.teambuilder.server.JsonUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class TeamStorage {
    private static final Path DATA_FILE = Path.of("data", "teams.json");
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public synchronized List<SavedTeam> loadAll() {
        List<SavedTeam> result = new ArrayList<>();
        if (!Files.exists(DATA_FILE)) return result;
        try {
            String raw = Files.readString(DATA_FILE, StandardCharsets.UTF_8);
            List<Object> arr = JsonUtil.parseArray(raw);
            for (Object obj : arr) {
                if (obj instanceof Map<?, ?> m) {
                    String id = String.valueOf(m.get("id"));
                    String name = String.valueOf(m.get("name"));
                    String gameId = String.valueOf(m.get("gameId"));
                    String createdAt = m.get("createdAt") != null ? String.valueOf(m.get("createdAt")) : "";
                    String notes = m.get("notes") != null ? String.valueOf(m.get("notes")) : "";
                    List<Integer> ids = new ArrayList<>();
                    if (m.get("pokemonIds") instanceof List<?> pList) {
                        for (Object pid : pList) {
                            if (pid instanceof Number num) ids.add(num.intValue());
                        }
                    }
                    result.add(new SavedTeam(id, name, gameId, ids, createdAt, notes));
                }
            }
        } catch (Exception e) {
            System.err.println("Error leyendo data/teams.json: " + e.getMessage());
        }
        return result;
    }

    public synchronized SavedTeam save(String id, String name, String gameId, List<Integer> pokemonIds, String notes) {
        List<SavedTeam> teams = loadAll();
        String finalId = (id != null && !id.isBlank()) ? id : UUID.randomUUID().toString().substring(0, 8);
        String now = LocalDateTime.now().format(FMT);
        SavedTeam saved = new SavedTeam(finalId, name, gameId, pokemonIds, now, notes);

        boolean updated = false;
        for (int i = 0; i < teams.size(); i++) {
            if (teams.get(i).getId().equals(finalId)) {
                teams.set(i, saved);
                updated = true;
                break;
            }
        }
        if (!updated) {
            teams.add(0, saved);
        }
        writeAll(teams);
        return saved;
    }

    public synchronized boolean delete(String id) {
        List<SavedTeam> teams = loadAll();
        boolean removed = teams.removeIf(t -> t.getId().equals(id));
        if (removed) writeAll(teams);
        return removed;
    }

    private void writeAll(List<SavedTeam> teams) {
        try {
            Files.createDirectories(DATA_FILE.getParent());
            StringBuilder sb = new StringBuilder();
            sb.append("[\n");
            for (int i = 0; i < teams.size(); i++) {
                SavedTeam t = teams.get(i);
                sb.append("  {\n");
                sb.append("    \"id\": ").append(JsonUtil.quote(t.getId())).append(",\n");
                sb.append("    \"name\": ").append(JsonUtil.quote(t.getName())).append(",\n");
                sb.append("    \"gameId\": ").append(JsonUtil.quote(t.getGameId())).append(",\n");
                sb.append("    \"createdAt\": ").append(JsonUtil.quote(t.getCreatedAt())).append(",\n");
                sb.append("    \"notes\": ").append(JsonUtil.quote(t.getNotes())).append(",\n");
                sb.append("    \"pokemonIds\": [");
                for (int j = 0; j < t.getPokemonIds().size(); j++) {
                    if (j > 0) sb.append(", ");
                    sb.append(t.getPokemonIds().get(j));
                }
                sb.append("]\n");
                sb.append("  }").append(i < teams.size() - 1 ? "," : "").append("\n");
            }
            sb.append("]\n");
            Files.writeString(DATA_FILE, sb.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Error guardando data/teams.json: " + e.getMessage());
        }
    }
}
