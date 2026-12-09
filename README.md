# Redstone Power Meter

A tiny **client-side** NeoForge mod for Minecraft **26.1.2** that shows the signal strength of redstone dust right under your crosshair, plus a standalone hex → decimal converter screen.

## What it does

**HUD readout.** Look at any redstone dust block and a small semi-transparent panel appears under the crosshair:

- `红石强度 N / 15` — the decimal blockstate value, tinted with vanilla's own redstone colour ramp (`RedStoneWireBlock.getColorForPower`), so it goes from dark gray (0) through dark red to bright red (15).
- `HEX X / F` — the same value as a single hex digit (`0`–`9` stay digits, `10`–`15` become `A`–`F`, so a full signal of 15 prints as `F`).
- `按 H 打开换算器` — a one-line reminder for the converter below.

**Converter screen.** Press `H` (rebindable in `Options → Controls → Key Binds → 红石信号换算器`) and a calculator-style panel opens:

- Type one hex digit (`0`–`9`, `A`–`F`) into the input box and it instantly prints `HEX F  →  十进制 15`.
- Values above `F` are rejected with a warning, since 15 is the maximum redstone strength.
- Below the input sits the full lookup table `0→0 … F→15`, with `F` highlighted in red as "full signal".
- `ESC` closes it. The game pauses while the screen is open.

## Requirements

| | |
|---|---|
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.95 or newer |
| Java | 25 |
| Side | client only |

## Install

1. Download `redstonepower-22.2.0.jar` from the [Releases](../../releases) page.
2. Drop it into your `mods/` folder (remove older `redstonepower-*.jar` files first — the same mod id would clash).
3. Launch the game.

No server-side installation needed. The mod never touches world data, it only reads block states the client already knows.

## Usage

- Aim the crosshair at redstone dust → the three-line readout shows up under the crosshair.
- Press `H` → the hex converter opens; type `F` to see it resolve to `15`.
- Press `F3` to hide the HUD — the readout hides with it (`hideGui` is respected).

## Build from source

```bat
gradlew.bat build
```

The jar ends up in `build/libs/redstonepower-22.2.0.jar`.

> The wrapper points at a Tencent Cloud Gradle mirror (`mirrors.cloud.tencent.com`) because `services.gradle.org` redirects to GitHub, which is unreliable behind some networks. To use the official distribution instead, edit `gradle/wrapper/gradle-wrapper.properties`.

## Notes / limitations

- Only shows the value while the crosshair is actually on a redstone dust block (`Blocks.REDSTONE_WIRE`). Modded redstone lines that are not the vanilla block will not trigger it.
- Power `0` is drawn in gray instead of vanilla's dark red, on purpose, to make "no signal" obvious.
- The converter is hex → decimal only (one digit, 0–15). It is deliberately not a general purpose integer converter.
- The HUD layer is registered above `VanillaGuiLayers.CROSSHAIR`; the key mapping lives in the `MISC` category.

## License

MIT
