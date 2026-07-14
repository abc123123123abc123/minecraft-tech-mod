# Minecraft Tech Mod

Forge mod for **Minecraft 1.21** — gradual computer-history progression starting with realistic ore metallurgy (v0.1).

## Requirements

- **Java 21** (64-bit JDK)

```bash
source scripts/use-java21.sh
```

## v0.1 gameplay loop

1. **Find tin ore** in the overworld (stone + deepslate).
2. **Mine** with any pick → **Crushed Tin** (low **purity**) + **Gangue** waste.
3. Craft a **Prospector's Pick** for much higher purity when mining.
4. **Stamp Mill** — crush ore blocks, raw tin, or improve crushed purity.
5. **Ore Washer** — add **water** (right-click with water bucket), wash crushed tin → higher purity + gangue.
6. **Crucible** — melt crushed tin into **molten tin** (mB); yield scales with purity.
   - Metal **auto-pours** into a **Casting Basin** placed **below or beside** the crucible.
   - Or use an **empty bucket** on the crucible to fill a **Molten Tin Bucket** (1000 mB).
7. **Casting Basin** — needs **≥144 mB** molten tin and a **Plate Mold** in the mold slot, then casts a **Tin Ingot**.
   - Pour in with a molten tin bucket, or let the crucible feed it automatically.

Purity is shown on crushed tin tooltips. Higher purity = more metal when melting.

## Commands

```bash
./gradlew build
./gradlew runClient   # includes JEI
```

## Texture credits

See [CREDITS_TEXTURES.md](CREDITS_TEXTURES.md).

## Docs

- [Design Bible](docs/DESIGN_BIBLE.md) — full mod vision and rules
- [Forge 1.21](https://docs.minecraftforge.net/en/1.21.x/gettingstarted/)
- [JEI](https://github.com/mezz/JustEnoughItems/wiki)
