# Redstone Power Meter

A tiny **client-side** NeoForge mod for Minecraft **26.1.2** that shows the signal strength of redstone dust right under your crosshair.

Look at any redstone dust block and a small semi-transparent panel appears under the crosshair with `红石强度 N / 15`. The number is tinted with vanilla's own redstone color ramp (`RedStoneWireBlock.getColorForPower`), so it goes from dark gray (0) through dark red to bright red (15).

## Requirements

| | |
|---|---|
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.95 or newer |
| Java | 25 |
| Side | client only |

## Install

1. Download `redstonepower-22.0.0.jar` from the [Releases](../../releases) page.
2. Drop it into your `mods/` folder.
3. Launch the game.

No server-side installation needed. The mod never touches the world data, it only reads block states the client already knows.

## Usage

- Aim the crosshair at redstone dust → the readout shows up under the crosshair.
- The number is the block's `power` blockstate value, 0–15.
- Press `F3` to hide the HUD — the readout hides with it.

## Build from source

```bat
gradlew.bat build
```

The jar ends up in `build/libs/redstonepower-22.0.0.jar`.

> The wrapper points at a Tencent Cloud Gradle mirror (`mirrors.cloud.tencent.com`) because `services.gradle.org` redirects to GitHub, which is unreliable behind some networks. To use the official distribution instead, edit `gradle/wrapper/gradle-wrapper.properties`.

## Notes / limitations

- Only shows the value while the crosshair is actually on a redstone dust block. A "floating number above every loaded redstone wire" mode is not implemented (that needs a custom render-state pipeline in 26.x).
- Power `0` is drawn in gray instead of vanilla's dark red, on purpose, to make "no signal" obvious.
- The layer is registered above `VanillaGuiLayers.CROSSHAIR`.

## License

MIT
