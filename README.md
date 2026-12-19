# Shhh Builder – Easy Schematics

Preview .litematic and .schem builds layer by layer and count materials in your inventory and shulker boxes.

[**Download on CurseForge**](https://www.curseforge.com/minecraft/mc-mods/shhh-builder)

![Spruce walls following the transparent lodge preview](docs/images/builder-lodge.jpg)

## Installation

| Minecraft Java | Loader | Required mods | Optional |
| --- | --- | --- | --- |
| 26.3 · Java 25 | Fabric 0.20.1+ | [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) for 26.3 | Mod Menu |

Close Minecraft, put the JARs in your Fabric profile’s `mods` folder and launch that profile. Install on the client only.

## Preview your first schematic

1. Put a `.litematic` or `.schem` file in your profile’s `schematics` folder. Press **V** in a world and select it.
2. Use the arrows to move the preview and **Page Up / Page Down** to change its height. **R** rotates it and **Z** mirrors it.
3. Press **K** for the checklist. It can count items inside carried shulker boxes. With 24 birch planks toward a target of 57, you still need 33.

Press **M** to cycle through all layers, one layer or everything up to that layer. Use **[** and **]** to change floors. **H** toggles the materials HUD, **B** the bounding box and **G** the preview.

Middle-click a ghost block to select a matching hotbar item, then place it yourself. Builder works on its own. [Shhh Printer](https://www.curseforge.com/minecraft/mc-mods/shhh-printer) adds optional placement assistance where permitted.

## Troubleshooting

If the preview disappears, check **G**, the selected layer and the preview distance. Run `/shhhbuilder tutorial` for a walkthrough.

[Shhh Fullbright Toggle](https://www.curseforge.com/minecraft/mc-mods/shhh-brightness-toggle) and [Shhh Builder](https://www.curseforge.com/minecraft/mc-mods/shhh-builder) both use **B**, **↑** and **↓**. In **Options → Controls → Key Binds**, give one mod three unused keys.

## Build and test

Use JDK 25 for Fabric 26.3. From the repository root in PowerShell, run

```powershell
cd 26.3
.\gradlew.bat clean build
```

The wrapper runs the configured tests and writes the mod JAR to `build/libs/` in the Gradle project.

[Report an issue](https://github.com/rafayshhh/shhh-builder/issues) · [MIT license](LICENSE)
