const FALLBACK_SVG =
  "data:image/svg+xml;utf8," +
  encodeURIComponent(
    `<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100">
      <circle cx="50" cy="50" r="44" fill="#1e293b" stroke="#94a3b8" stroke-width="5"/>
      <path d="M6 50 A44 44 0 0 1 94 50 Z" fill="#ef4444"/>
      <rect x="6" y="46" width="88" height="8" fill="#0f172a"/>
      <circle cx="50" cy="50" r="13" fill="#f8fafc" stroke="#0f172a" stroke-width="5"/>
    </svg>`
  );

const state = {
  games: [],
  currentGame: null,
  pokedex: [],
  team: [], // array of Pokemon objects (max 6)
  lockedIds: new Set(),
  analysis: null,
  savedTeams: [],
  editingSavedId: null,
  editingSavedName: "",
  editingSavedNotes: "",
};

// ==================== INIT ====================

document.addEventListener("DOMContentLoaded", async () => {
  bindEvents();
  await loadGames();
  await loadSavedTeams();
  if (state.games.length > 0) {
    // Default to Emerald or Platinum
    const defaultGame = state.games.find((g) => g.id === "platinum") || state.games[0];
    await selectGame(defaultGame.id, true);
  }
});

function bindEvents() {
  document.getElementById("btnGenerate").addEventListener("click", generateTeam);
  document.getElementById("btnClear").addEventListener("click", clearTeam);
  document.getElementById("btnExport").addEventListener("click", exportTeam);
  document.getElementById("btnSaveOpen").addEventListener("click", openSaveModal);
  document.getElementById("btnSavedShortcut").addEventListener("click", () => switchTab("saved"));

  document.getElementById("searchInput").addEventListener("input", renderPokedex);
  document.getElementById("filterType").addEventListener("change", renderPokedex);
  document.getElementById("filterRole").addEventListener("change", renderPokedex);
  document.getElementById("filterStarters").addEventListener("change", renderPokedex);

  document.querySelectorAll(".tab-btn").forEach((btn) => {
    btn.addEventListener("click", () => switchTab(btn.dataset.tab));
  });

  document.getElementById("closeDetailModal").addEventListener("click", () => {
    document.getElementById("detailModal").classList.add("hidden");
  });
  document.getElementById("detailModal").addEventListener("click", (e) => {
    if (e.target.id === "detailModal") e.target.classList.add("hidden");
  });

  document.getElementById("closeSaveModal").addEventListener("click", closeSaveModal);
  document.getElementById("cancelSaveBtn").addEventListener("click", closeSaveModal);
  document.getElementById("confirmSaveBtn").addEventListener("click", confirmSaveTeam);
  document.getElementById("saveModal").addEventListener("click", (e) => {
    if (e.target.id === "saveModal") closeSaveModal();
  });
}

function switchTab(tabName) {
  document.querySelectorAll(".tab-btn").forEach((b) => {
    b.classList.toggle("active", b.dataset.tab === tabName);
  });
  document.querySelectorAll(".tab-panel").forEach((p) => {
    p.classList.toggle("active", p.id === `tab-${tabName}`);
  });
}

let useStaticMode = false;

// ==================== API CALLS ====================

async function loadGames() {
  try {
    const res = await fetch("/api/games");
    if (!res.ok) throw new Error("No backend");
    state.games = await res.json();
    useStaticMode = false;
  } catch {
    useStaticMode = true;
    state.games = window.StaticEngine.getGames();
  }
  renderGameSelector();
}

async function selectGame(gameId, autoGenerateFirst = false) {
  const game = state.games.find((g) => g.id === gameId);
  if (!game) return;
  state.currentGame = game;
  state.editingSavedId = null;
  state.editingSavedName = "";
  state.editingSavedNotes = "";

  // Update theme accent
  document.documentElement.style.setProperty("--accent", game.accentColor);
  document.documentElement.style.setProperty("--accent-glow", hexToRgba(game.accentColor, 0.28));

  renderGameSelector();

  // Fetch Pokédex for this game
  if (useStaticMode) {
    state.pokedex = window.StaticEngine.getPokemonByGame(game.id);
  } else {
    const res = await fetch(`/api/pokemon?game=${encodeURIComponent(game.id)}`);
    state.pokedex = await res.json();
  }
  populateTypeFilter();

  // Keep only team members valid in the new game
  const validIds = new Set(state.pokedex.map((p) => p.id));
  state.team = state.team
    .filter((p) => validIds.has(p.id))
    .map((p) => state.pokedex.find((x) => x.id === p.id));
  for (const lid of [...state.lockedIds]) {
    if (!validIds.has(lid)) state.lockedIds.delete(lid);
  }

  renderTeam();
  renderPokedex();

  if (autoGenerateFirst && state.team.length === 0) {
    await generateTeam();
  } else {
    await analyzeCurrentTeam();
  }
}

async function generateTeam() {
  if (!state.currentGame) return;
  const btn = document.getElementById("btnGenerate");
  btn.disabled = true;
  btn.textContent = "⏳ Generando...";

  try {
    const lockedIds = state.team.filter((p) => state.lockedIds.has(p.id)).map((p) => p.id);
    const payload = {
      gameId: state.currentGame.id,
      lockedIds,
      starterPref: document.getElementById("selStarter").value,
      style: document.getElementById("selStyle").value,
      includeLegendaries: document.getElementById("chkLegendaries").checked,
    };

    let data;
    if (useStaticMode) {
      data = window.StaticEngine.generate(payload);
    } else {
      const res = await fetch("/api/generate", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });
      data = await res.json();
    }
    state.team = data.team || [];
    state.analysis = data.analysis || null;
    renderTeam();
    renderPokedex();
    renderAnalysis();
    showToast(`Equipo generado para ${state.currentGame.name} (Sinergia ${state.analysis?.synergyScore ?? 0}/100)`);
  } finally {
    btn.disabled = false;
    btn.textContent = "✨ Auto-Generar Equipo";
  }
}

async function analyzeCurrentTeam() {
  if (!state.currentGame) return;
  const ids = state.team.map((p) => p.id);
  if (useStaticMode) {
    state.analysis = window.StaticEngine.analyze(state.currentGame.id, ids);
  } else {
    const res = await fetch("/api/analyze", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ gameId: state.currentGame.id, pokemonIds: ids }),
    });
    state.analysis = await res.json();
  }
  renderAnalysis();
}

async function loadSavedTeams() {
  if (useStaticMode) {
    state.savedTeams = window.StaticEngine.loadTeams();
  } else {
    const res = await fetch("/api/teams");
    state.savedTeams = await res.json();
  }
  document.getElementById("savedCountBadge").textContent = state.savedTeams.length;
  renderSavedTeams();
}

// ==================== RENDERERS ====================

function renderGameSelector() {
  const container = document.getElementById("gameList");
  container.innerHTML = "";
  for (const g of state.games) {
    const btn = document.createElement("button");
    btn.className = "game-pill" + (state.currentGame?.id === g.id ? " active" : "");
    btn.style.setProperty("--pill-color", g.accentColor);
    btn.innerHTML = `
      <span class="game-pill-name">${g.name}</span>
      <span class="game-pill-sub">${g.region} · Gen ${g.generation} · ${g.pokemonCount} Pokémon</span>
    `;
    btn.addEventListener("click", () => selectGame(g.id, false));
    container.appendChild(btn);
  }

  if (state.currentGame) {
    const g = state.currentGame;
    document.getElementById("gameDescription").textContent = g.description;
    document.getElementById("gameMetaBadges").innerHTML = `
      <span class="meta-chip">🗺️ ${g.region}</span>
      <span class="meta-chip">🎮 Gen ${g.generation}</span>
      <span class="meta-chip">${g.hasFairyType ? "✨ Con tipo Hada" : "⚔️ Sin tipo Hada"}</span>
      <span class="meta-chip">🏆 ${g.bosses.length} Jefes</span>
    `;
  }
}

function renderTeam() {
  const grid = document.getElementById("teamGrid");
  document.getElementById("teamCountLabel").textContent = `(${state.team.length}/6)`;
  grid.innerHTML = "";

  for (let i = 0; i < 6; i++) {
    const p = state.team[i];
    const slot = document.createElement("div");

    if (!p) {
      slot.className = "team-slot empty";
      slot.innerHTML = `
        <div class="empty-plus">+</div>
        <div style="font-weight:600;font-size:0.86rem;">Añadir Pokémon</div>
        <div style="font-size:0.74rem;opacity:0.75;">Hueco ${i + 1}</div>
      `;
      slot.addEventListener("click", () => {
        switchTab("pokedex");
        document.getElementById("searchInput").focus();
      });
    } else {
      const isLocked = state.lockedIds.has(p.id);
      slot.className = "team-slot filled" + (isLocked ? " locked" : "");
      slot.innerHTML = `
        <div class="slot-controls">
          <button class="icon-btn ${isLocked ? "active-lock" : ""}" data-action="lock" title="${isLocked ? "Desbloquear" : "Fijar para Auto-Generar"}">
            ${isLocked ? "🔒" : "🔓"}
          </button>
          <button class="icon-btn remove-btn" data-action="remove" title="Quitar del equipo">✕</button>
        </div>
        <img class="slot-sprite" src="${p.spriteUrl}" alt="${p.name}" onerror="this.src='${FALLBACK_SVG}'" />
        <div class="slot-name">${p.name}</div>
        <div class="slot-role">${p.role}</div>
        <div class="types-row">
          ${typeBadgeHtml(p.type1)}
          ${p.type2 ? typeBadgeHtml(p.type2) : ""}
        </div>
        <div class="slot-bst">BST <strong>${p.stats.bst}</strong> · Vel ${p.stats.spe}</div>
      `;

      slot.querySelector('[data-action="lock"]').addEventListener("click", (e) => {
        e.stopPropagation();
        if (state.lockedIds.has(p.id)) state.lockedIds.delete(p.id);
        else state.lockedIds.add(p.id);
        renderTeam();
      });
      slot.querySelector('[data-action="remove"]').addEventListener("click", (e) => {
        e.stopPropagation();
        removePokemon(p.id);
      });
      slot.querySelector(".slot-sprite").addEventListener("click", () => openDetailModal(p));
      slot.querySelector(".slot-name").addEventListener("click", () => openDetailModal(p));
    }

    grid.appendChild(slot);
  }
}

function populateTypeFilter() {
  const sel = document.getElementById("filterType");
  const prev = sel.value;
  const typesMap = new Map();
  for (const p of state.pokedex) {
    if (p.type1) typesMap.set(p.type1.key, p.type1.name);
    if (p.type2) typesMap.set(p.type2.key, p.type2.name);
  }
  const sorted = [...typesMap.entries()].sort((a, b) => a[1].localeCompare(b[1]));
  sel.innerHTML = `<option value="">Todos los tipos</option>` +
    sorted.map(([k, n]) => `<option value="${k}">${n}</option>`).join("");
  if (typesMap.has(prev)) sel.value = prev;
}

function renderPokedex() {
  const grid = document.getElementById("pokedexGrid");
  const q = document.getElementById("searchInput").value.trim().toLowerCase();
  const typeKey = document.getElementById("filterType").value;
  const role = document.getElementById("filterRole").value;
  const onlyStarters = document.getElementById("filterStarters").checked;
  const teamIds = new Set(state.team.map((p) => p.id));

  const filtered = state.pokedex.filter((p) => {
    if (q && !p.name.toLowerCase().includes(q)) return false;
    if (typeKey && p.type1?.key !== typeKey && p.type2?.key !== typeKey) return false;
    if (role && p.role !== role) return false;
    if (onlyStarters && !p.starter) return false;
    return true;
  });

  if (filtered.length === 0) {
    grid.innerHTML = `<p class="muted" style="grid-column:1/-1;padding:1rem;">No se encontraron Pokémon con esos filtros en ${state.currentGame?.name || "este juego"}.</p>`;
    return;
  }

  grid.innerHTML = "";
  for (const p of filtered) {
    const inTeam = teamIds.has(p.id);
    const card = document.createElement("div");
    card.className = "dex-card" + (inTeam ? " in-team" : "");
    const tagHtml = p.starter
      ? `<span class="dex-tag starter">Inicial</span>`
      : p.legendary
      ? `<span class="dex-tag legendary">Legendario</span>`
      : inTeam
      ? `<span class="dex-tag">En equipo</span>`
      : "";

    card.innerHTML = `
      ${tagHtml}
      <img src="${p.spriteUrl}" alt="${p.name}" loading="lazy" onerror="this.src='${FALLBACK_SVG}'" />
      <div class="dex-name">${p.name}</div>
      <div class="dex-meta">${p.role} · BST ${p.stats.bst}</div>
      <div class="types-row">
        ${typeBadgeHtml(p.type1)}
        ${p.type2 ? typeBadgeHtml(p.type2) : ""}
      </div>
    `;
    card.addEventListener("click", () => {
      if (inTeam) {
        removePokemon(p.id);
      } else {
        addPokemon(p);
      }
    });
    grid.appendChild(card);
  }
}

function renderAnalysis() {
  const a = state.analysis;
  const mini = document.getElementById("miniScoreBadge");
  if (!a) {
    mini.classList.add("hidden");
    return;
  }

  mini.classList.remove("hidden");
  document.getElementById("miniGrade").textContent = a.grade;
  document.getElementById("miniScoreVal").textContent = `${a.synergyScore}/100`;

  document.getElementById("analysisGrade").textContent = a.grade;
  document.getElementById("analysisScore").textContent = a.synergyScore;
  document.getElementById("avgBstVal").textContent = a.avgBst;

  document.getElementById("splitPills").innerHTML = `
    <span class="meta-chip">⚔️ Físicos: ${a.physicalCount}</span>
    <span class="meta-chip">🔮 Especiales: ${a.specialCount}</span>
  `;

  // Recommendations
  document.getElementById("recsList").innerHTML = a.recommendations
    .map((r) => `<li>${r}</li>`)
    .join("");

  // Average Stats Bars
  const statDefs = [
    ["PS", a.avgStats.hp, "#22c55e"],
    ["Ataque", a.avgStats.atk, "#f97316"],
    ["Defensa", a.avgStats.def, "#eab308"],
    ["At. Esp.", a.avgStats.spa, "#38bdf8"],
    ["Def. Esp.", a.avgStats.spd, "#818cf8"],
    ["Velocidad", a.avgStats.spe, "#ec4899"],
  ];
  document.getElementById("avgStatsBars").innerHTML = statDefs
    .map(([label, val, col]) => {
      const pct = Math.min(100, Math.round((val / 150) * 100));
      return `
        <div class="stat-row">
          <span class="muted">${label}</span>
          <strong>${val}</strong>
          <div class="stat-track"><div class="stat-fill" style="width:${pct}%;background:${col}"></div></div>
        </div>
      `;
    })
    .join("");

  // Offensive Coverage
  document.getElementById("offenseGrid").innerHTML = a.offense
    .map((o) => {
      const cls = o.count === 0 ? "uncovered" : "covered";
      const label = o.count === 0 ? "Sin cobertura" : `${o.count} supereficaz`;
      return `
        <div class="cov-cell ${cls}">
          ${typeBadgeHtml(o.type)}
          <span class="cov-val">${label}</span>
        </div>
      `;
    })
    .join("");

  // Defensive Matrix
  document.getElementById("defenseGrid").innerHTML = a.defense
    .map((d) => {
      const danger = d.weak >= 3 ? "danger-cell" : d.resist + d.immune >= 2 && d.weak <= 1 ? "safe-cell" : "";
      return `
        <div class="def-cell ${danger}">
          ${typeBadgeHtml(d.type)}
          <div class="def-nums">
            <span class="def-weak">Déb: ${d.weak}${d.quadWeak > 0 ? ` (${d.quadWeak}×4)` : ""}</span>
            <span class="def-res">Res: ${d.resist + d.immune}</span>
          </div>
        </div>
      `;
    })
    .join("");

  // Boss Matchups
  document.getElementById("bossesGrid").innerHTML = a.bossMatchups
    .map((b) => {
      const ratingKey = b.rating.split(" ")[0];
      return `
        <div class="boss-card">
          <div class="boss-top">
            <div>
              <div class="boss-name">${b.bossName}</div>
              <div class="boss-title">${b.title}</div>
            </div>
            <span class="rating-badge rating-${ratingKey}">${b.rating}</span>
          </div>
          <div>${typeBadgeHtml(b.specialtyType)}</div>
          <div class="boss-stats">
            <span>✅ Counters: <strong>${b.counters}</strong></span>
            <span>⚠️ Débiles: <strong>${b.weakMembers}</strong></span>
          </div>
        </div>
      `;
    })
    .join("");
}

function renderSavedTeams() {
  const container = document.getElementById("savedTeamsList");
  if (state.savedTeams.length === 0) {
    container.innerHTML = `<p class="muted" style="grid-column:1/-1;">Todavía no has guardado ningún equipo. Construye uno arriba y pulsa <strong>Guardar</strong>.</p>`;
    return;
  }

  container.innerHTML = "";
  for (const t of state.savedTeams) {
    const card = document.createElement("div");
    card.className = "saved-card";
    card.innerHTML = `
      <div style="display:flex;justify-content:space-between;align-items:flex-start;gap:0.5rem;">
        <div>
          <h3 style="margin:0;">${escapeHtml(t.name)}</h3>
          <span class="muted small">${escapeHtml(t.gameName)} · ${escapeHtml(t.createdAt)}</span>
        </div>
      </div>
      ${t.notes ? `<p class="muted small">${escapeHtml(t.notes)}</p>` : ""}
      <div class="saved-sprites">
        ${t.members.map((m) => `<img src="${m.spriteUrl}" title="${m.name}" alt="${m.name}" onerror="this.src='${FALLBACK_SVG}'" />`).join("")}
      </div>
      <div class="saved-actions">
        <button class="btn btn-primary" data-action="load" style="flex:1;">Cargar equipo</button>
        <button class="btn btn-danger-ghost" data-action="delete">Eliminar</button>
      </div>
    `;

    card.querySelector('[data-action="load"]').addEventListener("click", async () => {
      await selectGame(t.gameId, false);
      state.team = t.pokemonIds
        .map((id) => state.pokedex.find((p) => p.id === id))
        .filter(Boolean);
      state.lockedIds.clear();
      state.editingSavedId = t.id;
      state.editingSavedName = t.name;
      state.editingSavedNotes = t.notes || "";
      renderTeam();
      renderPokedex();
      await analyzeCurrentTeam();
      switchTab("analysis");
      showToast(`Equipo "${t.name}" cargado`);
    });

    card.querySelector('[data-action="delete"]').addEventListener("click", async () => {
      if (useStaticMode) {
        window.StaticEngine.deleteTeam(t.id);
      } else {
        await fetch(`/api/teams/${encodeURIComponent(t.id)}`, { method: "DELETE" });
      }
      await loadSavedTeams();
      showToast("Equipo eliminado");
    });

    container.appendChild(card);
  }
}

// ==================== TEAM ACTIONS ====================

function addPokemon(pokemon) {
  if (state.team.length >= 6) {
    showToast("Tu equipo ya tiene 6 Pokémon. Quita uno primero.");
    return;
  }
  if (state.team.some((p) => p.id === pokemon.id)) return;
  state.team.push(pokemon);
  renderTeam();
  renderPokedex();
  analyzeCurrentTeam();
}

function removePokemon(id) {
  state.team = state.team.filter((p) => p.id !== id);
  state.lockedIds.delete(id);
  renderTeam();
  renderPokedex();
  analyzeCurrentTeam();
}

function clearTeam() {
  if (state.team.length === 0) return;
  const hasLocked = state.team.some((p) => state.lockedIds.has(p.id));
  if (hasLocked) {
    state.team = state.team.filter((p) => state.lockedIds.has(p.id));
    showToast("Se limpiaron los Pokémon no fijados");
  } else {
    state.team = [];
    state.lockedIds.clear();
    showToast("Equipo vaciado");
  }
  renderTeam();
  renderPokedex();
  analyzeCurrentTeam();
}

function openDetailModal(p) {
  const statRows = [
    ["PS", p.stats.hp, "#22c55e"],
    ["Ataque", p.stats.atk, "#f97316"],
    ["Defensa", p.stats.def, "#eab308"],
    ["At. Esp.", p.stats.spa, "#38bdf8"],
    ["Def. Esp.", p.stats.spd, "#818cf8"],
    ["Velocidad", p.stats.spe, "#ec4899"],
  ]
    .map(([lbl, v, col]) => {
      const pct = Math.min(100, Math.round((v / 160) * 100));
      return `
        <div class="stat-row">
          <span class="muted">${lbl}</span>
          <strong>${v}</strong>
          <div class="stat-track"><div class="stat-fill" style="width:${pct}%;background:${col}"></div></div>
        </div>
      `;
    })
    .join("");

  const movesHtml = p.moves
    .map(
      (mv) => `
      <div class="move-card">
        <div class="move-top">
          <span>${mv.name}</span>
          ${typeBadgeHtml(mv.type)}
        </div>
        <div class="move-sub">
          <span>${mv.category}</span>
          <span>${mv.power > 0 ? `Potencia ${mv.power}` : "Estado"}</span>
        </div>
      </div>
    `
    )
    .join("");

  document.getElementById("detailModalBody").innerHTML = `
    <div class="detail-head">
      <img src="${p.spriteUrl}" alt="${p.name}" onerror="this.src='${FALLBACK_SVG}'" />
      <div>
        <h2 style="font-size:1.45rem;">${p.name}</h2>
        <div class="muted" style="margin-bottom:0.45rem;">${p.role} · BST ${p.stats.bst}</div>
        <div class="types-row" style="justify-content:flex-start;">
          ${typeBadgeHtml(p.type1)}
          ${p.type2 ? typeBadgeHtml(p.type2) : ""}
        </div>
      </div>
    </div>
    <h3>Estadísticas Base</h3>
    <div class="stats-bars" style="margin-bottom:1.1rem;">${statRows}</div>
    <h3>Moveset Recomendado</h3>
    <div class="moves-list">${movesHtml}</div>
  `;

  document.getElementById("detailModal").classList.remove("hidden");
}

function openSaveModal() {
  if (state.team.length === 0) {
    showToast("Añade al menos un Pokémon antes de guardar.");
    return;
  }
  const nameInput = document.getElementById("saveTeamName");
  const notesInput = document.getElementById("saveTeamNotes");
  if (state.editingSavedId) {
    nameInput.value = state.editingSavedName || `Equipo ${state.currentGame?.region || "Pokémon"}`;
    notesInput.value = state.editingSavedNotes || "";
  } else {
    nameInput.value = `Equipo ${state.currentGame?.region || "Pokémon"}`;
    notesInput.value = "";
  }
  document.getElementById("saveModal").classList.remove("hidden");
  nameInput.focus();
}

function closeSaveModal() {
  document.getElementById("saveModal").classList.add("hidden");
}

async function confirmSaveTeam() {
  const name = document.getElementById("saveTeamName").value.trim() || `Equipo ${state.currentGame.region}`;
  const notes = document.getElementById("saveTeamNotes").value.trim();
  const payload = {
    id: state.editingSavedId,
    name,
    gameId: state.currentGame.id,
    pokemonIds: state.team.map((p) => p.id),
    notes,
  };

  if (useStaticMode) {
    window.StaticEngine.saveTeam(payload);
  } else {
    await fetch("/api/teams", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });
  }

  closeSaveModal();
  document.getElementById("saveTeamName").value = "";
  document.getElementById("saveTeamNotes").value = "";
  state.editingSavedId = null;
  state.editingSavedName = "";
  state.editingSavedNotes = "";
  await loadSavedTeams();
  showToast(`Equipo "${name}" guardado correctamente`);
}

async function exportTeam() {
  if (state.team.length === 0) {
    showToast("No hay Pokémon en el equipo para exportar.");
    return;
  }
  const lines = [
    `=== Equipo Pokémon — ${state.currentGame.name} (${state.currentGame.region}) ===`,
    `Sinergia: ${state.analysis?.synergyScore ?? 0}/100 (Rango ${state.analysis?.grade ?? "-"})`,
    "",
  ];
  for (const p of state.team) {
    const types = p.type2 ? `${p.type1.name}/${p.type2.name}` : p.type1.name;
    lines.push(`${p.name} (${types}) — ${p.role} [BST ${p.stats.bst}]`);
    for (const mv of p.moves) {
      lines.push(`  - ${mv.name} (${mv.type.name})`);
    }
    lines.push("");
  }
  const text = lines.join("\n");
  try {
    await navigator.clipboard.writeText(text);
    showToast("Equipo copiado al portapapeles");
  } catch {
    prompt("Copia tu equipo:", text);
  }
}

// ==================== UTILS ====================

function typeBadgeHtml(t) {
  if (!t) return "";
  return `<span class="type-badge" style="background:${t.color}">${t.name}</span>`;
}

function escapeHtml(str) {
  return String(str)
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;");
}

function hexToRgba(hex, alpha) {
  const clean = hex.replace("#", "");
  const r = parseInt(clean.substring(0, 2), 16);
  const g = parseInt(clean.substring(2, 4), 16);
  const b = parseInt(clean.substring(4, 6), 16);
  return `rgba(${r}, ${g}, ${b}, ${alpha})`;
}

let toastTimer = null;
function showToast(msg) {
  const el = document.getElementById("toast");
  el.textContent = msg;
  el.classList.remove("hidden");
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => el.classList.add("hidden"), 3000);
}
