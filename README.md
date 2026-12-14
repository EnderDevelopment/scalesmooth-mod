# Smooth GUI Scale

Smooth GUI Scale is a Fabric client-side Minecraft mod that adds fractional GUI scales such as 2.1, 2.2 and 2.3 between the vanilla whole-number steps, so the GUI can fit your window exactly without blurry or choppy textures. The scale calculation is overridden with a lightweight mixin that keeps every element on whole pixels, resulting in crisp rendering at any fractional size. It works alongside Sodium and other rendering-optimising clients and launchers, since it only hooks the window-scale calculation and injects no shaders or frame handlers.

## Install

1. Install the Fabric Loader for Minecraft (0.20.1 or newer; the mod targets Minecraft 26.2+).
2. Drop `smoothguiscale-1.1.0.jar` into your `mods` folder.
3. Launch the game once. A default config file is created at `config/smoothguiscale.properties`.

## Use

1. Open the config file `config/smoothguiscale.properties` with any text editor.
2. Set `scale` to your desired scale in tenths, for example `23` for 2.3x (allowed range: 10 to 100, i.e. 1.0x to 4.0x).
3. Optionally set `enabled=false` to temporarily disable the mod without removing it.
4. Save the file and restart the game (or reload the config) to apply the new scale.
5. With "Auto" GUI scale selected in vanilla video settings, the mod's fractional scale is used whenever it fits the window; explicit integer scales behave exactly like vanilla.

## Notes

- Fractional scales map to the nearest whole-pixel layout, so text and textures stay crisp.
- The mod is client-side only and does not need to be installed on servers.
- Compatible with Sodium; no rendering pipelines are modified.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/85f80828-5e91-4a8f-95f8-5c5efce5f7d2?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=85f80828-5e91-4a8f-95f8-5c5efce5f7d2
