# Indo's Mod // indominrex (Fabric Starter)

Client-side Fabric mod scaffold for DonutSMP streamers featuring dynamic theme switching (**Monochrome / Starmod / Tikomod**), configurable payment alerts, giveaway mini-games, hotkeys, and resizable HUD overlays.

## What's New in v2
- Added `IndosModScreen.java` — basic in-game overlay screen opened via **Right Shift**
- Registered the **Open Indo's Mod Menu** keybind (`key.monomod.open_menu`) under **Indo's Mod // indominrex** in **Options → Controls → Key Binds**

## Project Structure
- `src/main/resources/fabric.mod.json` — Mod metadata
- `src/main/java/com/indominrex/monomod/MonomodClient.java` — Client entrypoint & keybind registration
- `src/main/java/com/indominrex/monomod/gui/IndosModScreen.java` — In-game mod menu screen
- `src/main/java/com/indominrex/monomod/config/ModConfig.java` — JSON configuration schema & defaults
- `src/main/java/com/indominrex/monomod/theme/ModTheme.java` — Theme presets (`MONOCHROME`, `STARMOD`, `TIKOMOD`)
- `src/main/java/com/indominrex/monomod/hud/HudOverlayManager.java` — Resizable HUD overlay state & rendering scaffold
- `src/main/java/com/indominrex/monomod/alerts/PaymentAlertManager.java` — Incoming big payment rules (outgoing cutscenes permanently disabled)

## Themes
1. **Monochrome (`MONOMOD`)** — High-contrast black & white UI, die icon
2. **Space (`STARMOD`)** — Milky Way cosmic theme, planet icon
3. **Fishy (`TIKOMOD`)** — Ocean blue theme with swimming fish overlays, fish icon
