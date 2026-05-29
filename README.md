# Minecraft Tech Mod

Forge mod for **Minecraft 1.21** (Forge `51.0.33`).

## Requirements

- **Java 21** (64-bit JDK). Minecraft 1.21 / Forge 51.x do not work with Java 17 or 8.

```bash
source scripts/use-java21.sh   # or: export JAVA_HOME=/path/to/jdk-21
```

## Quick start

```bash
./gradlew build      # mod JAR in build/libs/
./gradlew runClient  # dev client (includes JEI — see below)
./gradlew runServer
```

Output mod JAR: `build/libs/techmod-1.0.0.jar` (JEI is **not** bundled in this JAR).

## JEI in development

[Just Enough Items](https://www.curseforge.com/minecraft/mc-mods/jei) is added via Gradle so it loads when you use `runClient` or `runServer`:

- `compileOnly` → `jei-1.21-forge-api` (for optional JEI integration code)
- `runtimeOnly` → `jei-1.21-forge` (full mod in the dev game)

Version is set in `gradle.properties` as `jei_version`. In-game, press the default JEI key (often `R` or `U` depending on binding) to browse recipes.

To add JEI recipes/categories from your mod later, depend on the API artifact and implement JEI plugin interfaces — see the [JEI wiki](https://github.com/mezz/JustEnoughItems/wiki).

## Project layout

| Path | Purpose |
|------|---------|
| `src/main/java/com/logan/techmod/` | Mod code (`TechMod` entry point) |
| `src/main/resources/META-INF/mods.toml` | Mod metadata |
| `gradle.properties` | Minecraft, Forge, JEI versions |

## IDE setup

1. Open as a Gradle project; use **JDK 21**.
2. `./gradlew genIntellijRuns` (IntelliJ) or `genEclipseRuns` / `getVSCodeRuns`.

## Docs

- [Forge getting started](https://docs.minecraftforge.net/en/1.21.x/gettingstarted/)
- [JEI Gradle setup](https://github.com/mezz/JustEnoughItems/wiki/Getting-Started-%5BJEI-for-Minecraft-1.21-for-NeoForge,-Forge,-or-Fabric%5D)
