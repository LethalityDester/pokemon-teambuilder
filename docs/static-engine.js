// Motor cliente para modo estático (GitHub Pages) con paridad total respecto al backend Java
window.StaticEngine = (() => {
  const TYPES = [
    { key: "NORMAL", name: "Normal", color: "#A8A77A" },
    { key: "FUEGO", name: "Fuego", color: "#EE8130" },
    { key: "AGUA", name: "Agua", color: "#6390F0" },
    { key: "PLANTA", name: "Planta", color: "#7AC74C" },
    { key: "ELECTRICO", name: "Eléctrico", color: "#F7D02C" },
    { key: "HIELO", name: "Hielo", color: "#96D9D6" },
    { key: "LUCHA", name: "Lucha", color: "#C22E28" },
    { key: "VENENO", name: "Veneno", color: "#A33EA1" },
    { key: "TIERRA", name: "Tierra", color: "#E2BF65" },
    { key: "VOLADOR", name: "Volador", color: "#A98FF3" },
    { key: "PSIQUICO", name: "Psíquico", color: "#F95587" },
    { key: "BICHO", name: "Bicho", color: "#A6B91A" },
    { key: "ROCA", name: "Roca", color: "#B6A136" },
    { key: "FANTASMA", name: "Fantasma", color: "#735797" },
    { key: "DRAGON", name: "Dragón", color: "#6F35FC" },
    { key: "SINIESTRO", name: "Siniestro", color: "#705746" },
    { key: "ACERO", name: "Acero", color: "#B7B7CE" },
    { key: "HADA", name: "Hada", color: "#D685AD" },
  ];

  const CHART = {
    NORMAL: { ROCA: 0.5, ACERO: 0.5, FANTASMA: 0 },
    FUEGO: { FUEGO: 0.5, AGUA: 0.5, PLANTA: 2, HIELO: 2, BICHO: 2, ROCA: 0.5, DRAGON: 0.5, ACERO: 2 },
    AGUA: { FUEGO: 2, AGUA: 0.5, PLANTA: 0.5, TIERRA: 2, ROCA: 2, DRAGON: 0.5 },
    PLANTA: { FUEGO: 0.5, AGUA: 2, PLANTA: 0.5, VENENO: 0.5, TIERRA: 2, VOLADOR: 0.5, BICHO: 0.5, ROCA: 2, DRAGON: 0.5, ACERO: 0.5 },
    ELECTRICO: { AGUA: 2, PLANTA: 0.5, ELECTRICO: 0.5, TIERRA: 0, VOLADOR: 2, DRAGON: 0.5 },
    HIELO: { FUEGO: 0.5, AGUA: 0.5, PLANTA: 2, HIELO: 0.5, TIERRA: 2, VOLADOR: 2, DRAGON: 2, ACERO: 0.5 },
    LUCHA: { NORMAL: 2, HIELO: 2, VENENO: 0.5, VOLADOR: 0.5, PSIQUICO: 0.5, BICHO: 0.5, ROCA: 2, FANTASMA: 0, SINIESTRO: 2, ACERO: 2, HADA: 0.5 },
    VENENO: { PLANTA: 2, VENENO: 0.5, TIERRA: 0.5, ROCA: 0.5, FANTASMA: 0.5, ACERO: 0, HADA: 2 },
    TIERRA: { FUEGO: 2, PLANTA: 0.5, ELECTRICO: 2, VENENO: 2, VOLADOR: 0, BICHO: 0.5, ROCA: 2, ACERO: 2 },
    VOLADOR: { PLANTA: 2, ELECTRICO: 0.5, LUCHA: 2, BICHO: 2, ROCA: 0.5, ACERO: 0.5 },
    PSIQUICO: { LUCHA: 2, VENENO: 2, PSIQUICO: 0.5, SINIESTRO: 0, ACERO: 0.5 },
    BICHO: { FUEGO: 0.5, PLANTA: 2, LUCHA: 0.5, VENENO: 0.5, VOLADOR: 0.5, PSIQUICO: 2, FANTASMA: 0.5, SINIESTRO: 2, ACERO: 0.5, HADA: 0.5 },
    ROCA: { FUEGO: 2, HIELO: 2, LUCHA: 0.5, TIERRA: 0.5, VOLADOR: 2, BICHO: 2, ACERO: 0.5 },
    FANTASMA: { NORMAL: 0, PSIQUICO: 2, FANTASMA: 2, SINIESTRO: 0.5 },
    DRAGON: { DRAGON: 2, ACERO: 0.5, HADA: 0 },
    SINIESTRO: { LUCHA: 0.5, PSIQUICO: 2, FANTASMA: 2, SINIESTRO: 0.5, HADA: 0.5 },
    ACERO: { FUEGO: 0.5, AGUA: 0.5, ELECTRICO: 0.5, HIELO: 2, ROCA: 2, ACERO: 0.5, HADA: 2 },
    HADA: { FUEGO: 0.5, LUCHA: 2, VENENO: 0.5, DRAGON: 2, SINIESTRO: 2, ACERO: 0.5 },
  };

  const STORAGE_KEY = "pokebuilder_saved_teams_v1";

  function eff(atkKey, defKey, hasFairy) {
    if (!atkKey || !defKey) return 1.0;
    if (!hasFairy) {
      if ((atkKey === "FANTASMA" || atkKey === "SINIESTRO") && defKey === "ACERO") return 0.5;
      if (atkKey === "HADA" || defKey === "HADA") return 1.0;
    }
    return CHART[atkKey]?.[defKey] ?? 1.0;
  }

  function defMult(atkKey, p, hasFairy) {
    const m1 = eff(atkKey, p.type1?.key, hasFairy);
    const m2 = p.type2 ? eff(atkKey, p.type2.key, hasFairy) : 1.0;
    return m1 * m2;
  }

  function canHitSE(p, defKey, hasFairy) {
    if (eff(p.type1?.key, defKey, hasFairy) > 1.0) return true;
    if (p.type2 && eff(p.type2.key, defKey, hasFairy) > 1.0) return true;
    for (const mv of p.moves || []) {
      if (mv.power > 0 && eff(mv.type?.key, defKey, hasFairy) > 1.0) return true;
    }
    return false;
  }

  function hasType(p, typeKey) {
    return p.type1?.key === typeKey || p.type2?.key === typeKey;
  }

  function getGames() {
    return window.STATIC_DATA.games;
  }

  function getGame(gameId) {
    return getGames().find((g) => g.id === gameId) || getGames()[0];
  }

  function getPokemonByGame(gameId) {
    return window.STATIC_DATA.pokemonByGame[gameId] || [];
  }

  function analyze(gameId, pokemonIds) {
    const game = getGame(gameId);
    const hasFairy = game.hasFairyType;
    const activeTypes = TYPES.filter((t) => hasFairy || t.key !== "HADA");
    const pool = getPokemonByGame(game.id);
    const team = pokemonIds.map((id) => pool.find((p) => p.id === id)).filter(Boolean);

    if (team.length === 0) {
      return {
        synergyScore: 0,
        grade: "-",
        avgBst: 0,
        avgStats: { hp: 0, atk: 0, def: 0, spa: 0, spd: 0, spe: 0 },
        physicalCount: 0,
        specialCount: 0,
        defense: activeTypes.map((t) => ({ type: t, weak: 0, quadWeak: 0, resist: 0, immune: 0 })),
        offense: activeTypes.map((t) => ({ type: t, count: 0 })),
        bossMatchups: game.bosses.map((b) => ({
          bossName: b.name,
          title: b.title,
          specialtyType: b.specialtyType,
          counters: 0,
          weakMembers: 0,
          rating: "Sin equipo",
        })),
        recommendations: [
          `Añade Pokémon manualmente o pulsa 'Auto-Generar Equipo' para crear un equipo optimizado para ${game.name}.`,
        ],
      };
    }

    let severeWeaknesses = 0;
    const stackedWeakTypes = [];
    const defense = activeTypes.map((t) => {
      let weak = 0, quadWeak = 0, resist = 0, immune = 0;
      for (const p of team) {
        const m = defMult(t.key, p, hasFairy);
        if (m === 0) immune++;
        else if (m < 1) resist++;
        else if (m >= 4) { weak++; quadWeak++; }
        else if (m > 1) weak++;
      }
      if (weak >= 3 && resist + immune === 0) {
        severeWeaknesses += 2;
        stackedWeakTypes.push(t.name);
      } else if (weak >= 3) {
        severeWeaknesses += 1;
        stackedWeakTypes.push(t.name);
      }
      return { type: t, weak, quadWeak, resist, immune };
    });

    let coveredTypes = 0;
    const uncoveredTypes = [];
    const offense = activeTypes.map((t) => {
      const count = team.filter((p) => canHitSE(p, t.key, hasFairy)).length;
      if (count > 0) coveredTypes++;
      else uncoveredTypes.push(t.name);
      return { type: t, count };
    });

    let favorableBosses = 0;
    const hardBosses = [];
    const bossMatchups = game.bosses.map((b) => {
      const bKey = b.specialtyType.key;
      const counters = team.filter((p) => canHitSE(p, bKey, hasFairy)).length;
      const weakMembers = team.filter((p) => defMult(bKey, p, hasFairy) > 1).length;
      let rating = "Difícil";
      if (counters >= 2 && weakMembers <= 2) {
        rating = "Favorable";
        favorableBosses++;
      } else if (counters >= 1 && weakMembers <= 3) {
        rating = "Equilibrado";
        favorableBosses++;
      } else {
        hardBosses.push(`${b.name} (${b.specialtyType.name})`);
      }
      return { bossName: b.name, title: b.title, specialtyType: b.specialtyType, counters, weakMembers, rating };
    });

    let sumBst = 0, sumHp = 0, sumAtk = 0, sumDef = 0, sumSpa = 0, sumSpd = 0, sumSpe = 0;
    let phys = 0, spec = 0, dupTypes = 0;
    const seenTypes = new Set();
    for (const p of team) {
      sumBst += p.stats.bst;
      sumHp += p.stats.hp;
      sumAtk += p.stats.atk;
      sumDef += p.stats.def;
      sumSpa += p.stats.spa;
      sumSpd += p.stats.spd;
      sumSpe += p.stats.spe;
      if (p.stats.atk >= p.stats.spa) phys++; else spec++;
      if (seenTypes.has(p.type1.key)) dupTypes++; else seenTypes.add(p.type1.key);
      if (p.type2) {
        if (seenTypes.has(p.type2.key)) dupTypes++; else seenTypes.add(p.type2.key);
      }
    }

    const n = team.length;
    let score = 0;
    score += 35.0 * (coveredTypes / activeTypes.length);
    score += game.bosses.length ? 25.0 * (favorableBosses / game.bosses.length) : 25.0;
    score += Math.max(0, 20.0 - severeWeaknesses * 5.0);
    score += Math.max(0, 12.0 - dupTypes * 3.0) * Math.min(1, n / 6);
    if (n >= 2) score += Math.max(0, 8.0 - Math.max(0, Math.abs(phys - spec) - 2) * 3.0);

    const synergyScore = Math.round(Math.max(0, Math.min(100, score)));
    const grade = synergyScore >= 90 ? "S" : synergyScore >= 80 ? "A" : synergyScore >= 68 ? "B" : synergyScore >= 52 ? "C" : "D";

    const recs = [];
    if (n < 6) recs.push(`Tu equipo tiene ${n}/6 Pokémon. Completa los ${6 - n} huecos restantes o usa 'Auto-Generar' para rellenarlos.`);
    if (stackedWeakTypes.length) recs.push(`Debilidad acumulada frente a: ${stackedWeakTypes.slice(0, 3).join(", ")}. Conviene añadir una resistencia o inmunidad.`);
    if (uncoveredTypes.length) recs.push(`Falta cobertura supereficaz contra: ${uncoveredTypes.slice(0, 4).join(", ")}.`);
    if (n >= 4 && (phys === 0 || spec === 0)) {
      recs.push(phys === 0 ? "Todo tu equipo es Especial; añade al menos un atacante Físico." : "Todo tu equipo es Físico; añade al menos un atacante Especial.");
    }
    if (hardBosses.length) recs.push(`Combates complicados en ${game.name}: ${hardBosses.slice(0, 3).join(", ")}.`);
    if (recs.length === 0) recs.push(`¡Excelente sinergia! Tu equipo cubre casi todos los tipos y está listo para conquistar ${game.region}.`);

    return {
      synergyScore,
      grade,
      avgBst: Math.floor(sumBst / n),
      avgStats: {
        hp: Math.floor(sumHp / n),
        atk: Math.floor(sumAtk / n),
        def: Math.floor(sumDef / n),
        spa: Math.floor(sumSpa / n),
        spd: Math.floor(sumSpd / n),
        spe: Math.floor(sumSpe / n),
      },
      physicalCount: phys,
      specialCount: spec,
      defense,
      offense,
      bossMatchups,
      recommendations: recs,
    };
  }

  function generate({ gameId, lockedIds = [], starterPref = "ANY", includeLegendaries = false, style = "BALANCED" }) {
    const game = getGame(gameId);
    const hasFairy = game.hasFairyType;
    const activeTypes = TYPES.filter((t) => hasFairy || t.key !== "HADA");
    const pool = getPokemonByGame(game.id).filter((p) => includeLegendaries || !p.legendary);
    const team = [];
    const used = new Set();

    for (const id of lockedIds) {
      if (team.length >= 6) break;
      const p = pool.find((x) => x.id === id) || getPokemonByGame(game.id).find((x) => x.id === id);
      if (p && !used.has(p.id)) {
        team.push(p);
        used.add(p.id);
      }
    }

    const hasStarter = team.some((p) => p.starter);
    if (!hasStarter && team.length < 6 && starterPref !== "NONE") {
      const nativeIds = new Set(window.STATIC_DATA.nativeStarters[game.id] || []);
      const nativeStarters = [];
      const otherStarters = [];
      for (const p of pool) {
        if (!p.starter || used.has(p.id)) continue;
        const match = !starterPref || starterPref === "ANY" || hasType(p, starterPref);
        if (match) {
          if (nativeIds.has(p.id)) nativeStarters.push(p);
          else otherStarters.push(p);
        }
      }
      const cands = nativeStarters.length ? nativeStarters : otherStarters;
      if (cands.length) {
        const pick = cands[Math.floor(Math.random() * cands.length)];
        team.push(pick);
        used.add(pick.id);
      }
    }

    while (team.length < 6) {
      const scored = [];
      for (const cand of pool) {
        if (used.has(cand.id)) continue;
        if (cand.starter && team.some((p) => p.starter) && pool.length > 15) continue;

        let sc = 0;
        let overlap = 0;
        for (const p of team) {
          if (hasType(p, cand.type1.key)) overlap++;
          if (cand.type2 && hasType(p, cand.type2.key)) overlap++;
        }
        sc -= overlap * 26;
        if (cand.type2) sc += 6;

        for (const t of activeTypes) {
          let tw = 0, tr = 0;
          for (const p of team) {
            const m = defMult(t.key, p, hasFairy);
            if (m > 1) tw++;
            else if (m < 1) tr++;
          }
          const cm = defMult(t.key, cand, hasFairy);
          if (cm > 1) {
            if (tw >= 2) sc -= 18;
            else if (tw === 1) sc -= 4;
            if (cm >= 4) sc -= 5;
          } else if (cm === 0) {
            sc += tw >= 1 ? 14 : 5;
          } else if (cm < 1) {
            if (tw >= 1 && tr === 0) sc += 9;
            else if (tw >= 2) sc += 7;
          }
        }

        for (const t of activeTypes) {
          if (!team.some((p) => canHitSE(p, t.key, hasFairy)) && canHitSE(cand, t.key, hasFairy)) {
            sc += 11;
          }
        }
        for (const b of game.bosses) {
          const cur = team.filter((p) => canHitSE(p, b.specialtyType.key, hasFairy)).length;
          if (cur < 2 && canHitSE(cand, b.specialtyType.key, hasFairy)) sc += 8;
        }

        const phys = team.filter((p) => p.stats.atk >= p.stats.spa).length;
        const spec = team.length - phys;
        const cPhys = cand.stats.atk >= cand.stats.spa;
        if (phys > spec + 1 && !cPhys) sc += 12;
        if (spec > phys + 1 && cPhys) sc += 12;

        const st = (style || "BALANCED").toUpperCase();
        if (st === "OFFENSIVE") sc += Math.max(cand.stats.atk, cand.stats.spa) * 0.25 + cand.stats.spe * 0.22;
        else if (st === "DEFENSIVE") sc += cand.stats.hp * 0.2 + cand.stats.def * 0.18 + cand.stats.spd * 0.18;
        else if (st === "RANDOM") sc += Math.random() * 45;
        else {
          sc += cand.stats.bst * 0.06;
          if (!team.some((p) => p.role === "Tanque") && cand.role === "Tanque") sc += 10;
          if (!team.some((p) => p.stats.spe >= 100) && cand.stats.spe >= 100) sc += 10;
        }
        sc += Math.random() * 6;
        scored.push({ cand, sc });
      }
      if (!scored.length) break;
      scored.sort((a, b) => b.sc - a.sc);
      const topK = style === "RANDOM" ? Math.min(12, scored.length) : Math.min(4, scored.length);
      const pick = scored[Math.floor(Math.random() * topK)].cand;
      team.push(pick);
      used.add(pick.id);
    }

    return { team, analysis: analyze(game.id, team.map((p) => p.id)) };
  }

  function hydrateSaved(rawList) {
    const allById = new Map();
    for (const g of getGames()) {
      for (const p of getPokemonByGame(g.id)) allById.set(p.id, p);
    }
    return rawList.map((t) => {
      const g = getGame(t.gameId);
      return {
        ...t,
        gameName: g.name,
        accentColor: g.accentColor,
        members: (t.pokemonIds || [])
          .map((id) => allById.get(id))
          .filter(Boolean)
          .map((p) => ({ id: p.id, name: p.name, spriteUrl: p.spriteUrl })),
      };
    });
  }

  function loadTeams() {
    try {
      const raw = JSON.parse(localStorage.getItem(STORAGE_KEY) || "[]");
      return hydrateSaved(Array.isArray(raw) ? raw : []);
    } catch {
      return [];
    }
  }

  function saveTeam({ id, name, gameId, pokemonIds, notes }) {
    const raw = JSON.parse(localStorage.getItem(STORAGE_KEY) || "[]");
    const finalId = id || Math.random().toString(36).slice(2, 10);
    const now = new Date();
    const pad = (n) => String(n).padStart(2, "0");
    const createdAt = `${pad(now.getDate())}/${pad(now.getMonth() + 1)}/${now.getFullYear()} ${pad(now.getHours())}:${pad(now.getMinutes())}`;
    const entry = { id: finalId, name: (name || "Equipo sin nombre").trim(), gameId, pokemonIds, createdAt, notes: notes || "" };
    const idx = raw.findIndex((t) => t.id === finalId);
    if (idx >= 0) raw[idx] = entry;
    else raw.unshift(entry);
    localStorage.setItem(STORAGE_KEY, JSON.stringify(raw));
    return hydrateSaved([entry])[0];
  }

  function deleteTeam(id) {
    const raw = JSON.parse(localStorage.getItem(STORAGE_KEY) || "[]");
    const next = raw.filter((t) => t.id !== id);
    localStorage.setItem(STORAGE_KEY, JSON.stringify(next));
    return { deleted: true };
  }

  return { getGames, getPokemonByGame, analyze, generate, loadTeams, saveTeam, deleteTeam };
})();
