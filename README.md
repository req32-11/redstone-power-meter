# Redstone Power Meter

A tiny **client-side** NeoForge mod for Minecraft **26.1.2** that shows the signal strength of redstone dust right under your crosshair.

Look at any redstone dust block and a small semi-transparent panel appears under the crosshair with `红石强度 N / 15`, plus the same value as a **single hex digit** (`HEX A / F`). The decimal number is tinted with vanilla's own redstone color ramp (`RedStoneWireBlock.getColorForPower`), so it goes from dark gray (0) through dark red to bright red (15).

The hex line is the decimal value converted to base-16 with one digit: `0`–`9` stay digits, `10`–`15` become `A`–`F`, so a full signal of 15 prints as `F`.

## Requirements

| | |
|---|---|
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.95 or newer |
| Java | 25 |
| Side | client only |

## Install

1. Download `redstonepower-22.1.0.jar` from the [Releases](../../releases) page.
2. Drop it into your `mods/` folder.
3. Launch the game.

No server-side installation needed. The mod never touches the world data, it only reads block states the client already knows.

## Usage

- Aim the crosshair at redstone dust → the readout shows up under the crosshair.
- The top line is the block's `power` blockstate value, 0–15 (decimal).
- The bottom line is the same value as one hex digit: `0`-`9`, then `A`-`F` (`F` = 15 = full signal).
- Press `F3` to hide the HUD — the readout hides with it.

## Build from source

```bat
gradlew.bat build
```

The jar ends up in `build/libs/redstonepower-22.1.0.jar`.

> The wrapper points at a Tencent Cloud Gradle mirror (`mirrors.cloud.tencent.com`) because `services.gradle.org` redirects to GitHub, which is unreliable behind some networks. To use the official distribution instead, edit `gradle/wrapper/gradle-wrapper.properties`.

## Notes / limitations

- Only shows the value while the crosshair is actually on a redstone dust block. A "floating number above every loaded redstone wire" mode is not implemented (that needs a custom render-state pipeline in 26.x).
- Power `0` is drawn in gray instead of vanilla's dark red, on purpose, to make "no signal" obvious.
- The layer is registered above `VanillaGuiLayers.CROSSHAIR`.

## License

MIT
