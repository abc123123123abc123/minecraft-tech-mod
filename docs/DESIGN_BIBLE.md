# Minecraft Tech Mod — Design Bible

**Mod ID:** `techmod`  
**Platform:** Minecraft 1.21, Forge  
**Author:** Logan  

This document is the source of truth for what this mod is, what it is not, and how every future feature should fit. When in doubt, read this first.

---

## 1. Elevator pitch

**Minecraft Tech Mod** is a gradual **history of computing** progression pack disguised as a tech mod. Players do not “unlock Silicon Age” in one crafting step. They **slowly** replace bulbs, gears, vacuum tubes, transistors, and integrated circuits — often running **hybrid** machines that mix old and new parts while they transition.

The foundation is **realistic industrial processing**: impure ore, beneficiation, melting, casting, fluids, and machines that are **physically upgraded** over time — not magic tier jumps in a single block.

Vanilla crafting tables and cobblestone furnaces are **not** the backbone of this mod. They may exist at the edges, but serious metals and computer parts flow through **dedicated machinery**, **fluids (mB)**, and **multi-input recipes**.

---

## 2. Core design pillars

These rules should never be broken without an explicit design discussion.

### 2.1 Gradual progression, not tier jumps

- There **are** distinct historical **eras**, but players move between them **over time**.
- Between every era there is a **hybrid phase**: machines and recipes that use **components from the previous era and the next era at the same time**.
- Hybrid components and hybrid machines should make the **next** process faster or unlock the **next** step — they are the bridge, not optional fluff.
- Think: slowly changing light bulbs one at a time, not flipping a switch from “mechanical” to “electronic.”

### 2.2 Realistic metallurgy and materials

- You **cannot** smelt real tech metals in a vanilla furnace and call it done.
- Primary metal flow: **mine → crush → clean/wash → melt → cast** (Tinkers Construct–inspired, with our own purity twist).
- Ores are **impure**. Mining with the wrong tool gives **crushed** material full of **gangue** (waste rock). Better tools and processing raise **purity**, which directly affects **melt yield**.
- Fluids use **millibuckets (mB)**. **144 mB = 1 ingot** (Tinkers-style ingot unit) unless a recipe says otherwise.
- Some processes need **liquid inputs** (water, acids, slurries, etc.) and may produce **multiple outputs** (metal + waste).

### 2.3 Physical retrofit, simplified software

- **Older machines must be physically upgraded** — swap parts, extend multiblocks, add connection blocks that older frames did not support (like retrofitting a real machine to accept a new bus or motor mount).
- **Multiblocks** are expected for larger-era machinery; upgrading often means **partial disassembly** and replacing sections, not breaking the whole thing and placing “tier 2.”
- **Software / calibration** exists in the fiction (machines must be configured to recognize new hardware) but is **simplified for gameplay** — a calibration screen, item, or one-step ritual, not a full programming sim. **Physical retrofit is the main fantasy.**

### 2.4 Crafting complexity beyond one item per slot

- End-game and mid-game recipes should **not** be “one capacitor in a slot.”
- Machines and assembly steps may require **multiple of the same component** in one input, **parallel inputs**, or **processing inside a machine** rather than a 3×3 grid.
- The vanilla crafting table is **insufficient** for integrated circuits and specialized computer machinery. Assembly machines, pattern encoding, or in-world fabrication are the long-term direction.

### 2.5 Advancements as guided, educational progression

- **Advancements** are the primary **nudge** for “what to do next.”
- Each advancement description has **two layers**:
  1. **Real life** — how this thing works or mattered historically.
  2. **In this mod** — what the player should actually do.
- Achievements celebrate milestones; they are not grindy completionist checklists unless they teach something.

### 2.6 Dev tooling and assets

- **JEI** is included in **dev** (`runClient`) so recipes and flows are inspectable while building the mod.
- Textures may be **borrowed from other open-source mods** during development; every borrowed asset is **credited** in [CREDITS_TEXTURES.md](../CREDITS_TEXTURES.md) and replaced when final art exists.

---

## 3. Historical eras (long-term arc)

Exact item lists will grow; the **shape** of progression is fixed.

| Era (working name) | Rough period | Themes | Example capabilities |
|--------------------|--------------|--------|----------------------|
| **Mechanical** | Pre-electrical computation | Gears, cams, punch cards, human-scale power | Stamp mills, washers, crucibles, casting, basic automation |
| **Electromechanical** | Relays, early tabulators | Motors, relays, wire, rudimentary logic | Motorized machines, relay counters, punched media |
| **Vacuum tube** | Early electronic computers | Tubes, analog, heavy power | Heated elements, rectifiers, bulkier “computers” |
| **Transistor** | Solid-state revolution | Smaller, cooler, faster | Compact modules, still multi-block for fabs |
| **Integrated circuit** | Microelectronics | Silicon, photolithography, clean processes | Wafer handling, doping, packaging (heavily abstracted) |
| **Hybrid gaps** | Between every row above | Old + new parts on the same build | Faster next-era recipes, transitional components |

**Rule:** At any moment the player should be able to say “I’m mostly in Era X but still running some Era X−1 hardware on this line.”

---

## 4. Purity and ore processing (canonical metallurgy loop)

### 4.1 Purity model

- Purity is stored as **permille (0–1000)** on crushed/refined ore items (0%–100%).
- **Higher purity → more metal when melting** (linear yield factor unless a recipe overrides).
- Purity is visible on **tooltips** and in **JEI** (subtype by purity on crushed tin).

### 4.2 Mining and tools

- Tin ore (v0.1 template for all future ores) does **not** drop vanilla ore blocks.
- Mining drops **Crushed Tin** + **Gangue**; purity depends on **tool**:
  - Worst: bare minimum pick → very impure.
  - Better: stone / iron / diamond tiers → stepped improvements.
  - Best early tool: **Prospector’s Pick** → surveyor fantasy, much higher purity.
- Some future ores may **require** specific tools or machines to mine “properly” at all.

### 4.3 Beneficiation chain (per metal)

Standard pattern established in v0.1:

```
Ore block / raw metal
    → Stamp Mill (crush / re-crush for purity)
    → Ore Washer (water mB, raises purity, ejects gangue)
    → Crucible (melt to molten metal mB; yield ∝ purity)
    → Casting Basin (mold + molten metal → ingot / plate / wire)
```

- **Gangue** is real waste, not deleted silently.
- **Molds** define output shape (ingot mold now; wire/plate/gear molds later).
- **Casting requires a mold** in the basin — no mold, no product.

### 4.4 Fluids and logistics

- Molten metals live in **tanks** inside machines and move via:
  - Auto-pour to adjacent casting basin (below or beside crucible).
  - Buckets (1000 mB).
  - Future: pipes, pumps, valves.
- Washer consumes **water** in mB (bucket fill via right-click).

---

## 5. Machines (philosophy)

### 5.1 What a “machine” is

- A machine is a **view** into processing logic tied to a block entity — inventories, tanks, progress, optional multiblock master/slave.
- Recipes may start **hardcoded** in block entities (v0.1) but must migrate to **synced recipe types** + JSON/datagen as the mod matures.
- Every player-facing machine has:
  - **GUI** with shift-click transfer, synced progress, fluid display where relevant.
  - **JEI category** with catalyst block.
  - Optional **advancement** when first used.

### 5.2 v0.1 machines (implemented)

| Machine | Role |
|---------|------|
| **Stamp Mill** | Crush ore items, raw metal, or re-crush to raise purity |
| **Ore Washer** | Wash crushed ore with water; purity up, gangue out |
| **Crucible** | Melt high-purity crushed ore → molten metal (mB) |
| **Casting Basin** | Cast molten metal into ingots with a **Plate Mold** |

### 5.3 Future machine expectations

- **Assembly / fabrication** for computer parts (not crafting-table ICs).
- **Retrofit slots** on multiblocks: swap a “spindle controller” for a “relay bank” without replacing the whole structure.
- **Calibration** step after hardware change (simplified UI).
- **Rubber** and polymer processing — historically relevant to computing (insulation, cables, keypads, etc.) with a multi-step chemical/mechanical chain.

---

## 6. Computers and automation (future)

The mod’s namesake is **computing history**, not “another ore mod.”

Long-term goals:

- Build **computing devices** that are era-appropriate (mechanical calculators → tabulators → tube machines → transistor boards → IC systems).
- **Gradual upgrade** of a single “computer” multiblock by replacing modules.
- **Hybrid eras** explicitly supported in recipes: e.g. a mechanical punch reader feeding a relay adder.
- Programs/logic are **abstracted** — players configure behavior through items/UI, not writing real code (unless a later optional minigame is added).

---

## 7. Progression and player guidance

### 7.1 Advancements

Structure for every advancement:

```text
[Title]

Real life: <one or two sentences of history/science>
In this mod: <actionable next step>
```

v0.1 chain: root → impure crush → prospector tool → first wash → first cast.

### 7.2 JEI

- All machine recipes shown in custom categories.
- Ingredient info on key items (crushed tin, prospector pick, etc.).
- Purity-sensitive ingredients use **subtype interpreters**, not NBT hacks.

### 7.3 Difficulty curve

- Early game is **deliberately inefficient** (low purity, gangue, manual buckets).
- Mid game introduces **water processing, molds, and better tools**.
- Later eras introduce **hybrid components** before full era unlock.

---

## 8. Technical implementation notes

| Topic | Decision |
|-------|----------|
| Java | 21 |
| Minecraft | 1.21 |
| Forge | 51.x |
| Mod package | `com.logan.techmod` |
| Data components | Purity on items (`ModDataComponents.PURITY`) |
| Menus | Server BE + client dummy handler; `ContainerData` syncs progress/fluids |
| JEI | `compileOnly` + `runtimeOnly` for dev |
| Worldgen | JSON configured/placed features + biome modifiers |
| Loot | Empty loot tables for custom-drop ores; drops in `spawnAfterBreak` |

---

## 9. Version roadmap

### v0.1 — Mechanical metallurgy (current)

**Goal:** Prove the purity → melt → cast loop and machine GUI/JEI pipeline.

- [x] Tin ore + deepslate worldgen
- [x] Purity system + mining tool tiers + Prospector’s Pick
- [x] Stamp Mill, Ore Washer, Crucible, Casting Basin
- [x] Molten tin fluid + bucket
- [x] Plate mold required for ingots
- [x] JEI categories + ingredient info
- [x] Educational advancements
- [x] Borrowed textures with credits

### v0.2 — Hardening and copper?

- [ ] Formal `RecipeType` + JSON recipes synced with block entities
- [ ] Second metal (likely copper) reusing purity template
- [ ] Rubber tree / rubber processing prototype (multi-step)
- [ ] Machine sounds, better GUIs/textures
- [ ] Remove duplicate/placeholder art

### v0.3 — Hybrid components (first era bridge)

- [ ] “Transitional” parts craftable from previous + next era materials
- [ ] Machines that accept hybrid parts for faster processing
- [ ] First **retrofit slot** on a machine frame (proof of concept)

### v0.4+ — Electromechanical era

- [ ] Relays, motorized machine upgrades, punch/card metaphor
- [ ] First small multiblock with partial disassembly upgrade path
- [ ] Calibration item/UI after hardware swap

### v1.0+ — Computing devices

- [ ] Era-appropriate “computer” multiblock with module slots
- [ ] Assembly machine for non-grid recipes (multi-stack inputs)
- [ ] Full advancement tree per era

---

## 10. Explicit non-goals (for now)

- **No** “one furnace smelts everything” endgame.
- **No** instant tier-2 block that replaces tier-1 with no retrofit fantasy.
- **No** fully simulated chemistry or chip lithography — always **inspired by** real processes, **playable** in Minecraft.
- **No** requiring JEI for survival players (JEI is dev aid; recipe book / advancements guide players in release).
- **No** stealing assets without credit or compatible license.

---

## 11. Open questions (resolve before v0.3)

1. Exact **era names** and icon set for advancement tabs.
2. Whether **purity** stays on items only or also on fluid batches.
3. **Energy system** (Forge Energy vs no energy vs mechanical stress only).
4. **Multiblock** library choice (custom vs existing API).
5. How deep **rubber/chemistry** goes before abstraction kicks in.

---

## 12. Glossary

| Term | Meaning |
|------|---------|
| **Gangue** | Waste rock separated from valuable mineral |
| **Beneficiation** | Any process that increases ore grade (washing, crushing, etc.) |
| **mB** | Millibucket of fluid |
| **Purity** | 0–1000 permille grade on solid ore products |
| **Hybrid era** | Gameplay phase using both previous- and next-era parts |
| **Retrofit** | Physical machine upgrade without full replacement |
| **Calibration** | Light-touch software/config step after hardware change |

---

## 13. References

- In-game loop summary: [README.md](../README.md)
- Texture attribution: [CREDITS_TEXTURES.md](../CREDITS_TEXTURES.md)
- Forge menus/screens: [Forge 1.21 GUI docs](https://docs.minecraftforge.net/en/1.21.x/gui/menus/)

---

*Last updated: v0.1 (post tin metallurgy + JEI + GUI sync). Amend this document when scope or pillars change — not when a single bug is fixed.*
