# Carpet LSC Addition

> A Fabric Carpet extension: totem wrench, accurate block placement, fast leaf decay and 24 more rules.

[![Minecraft](https://img.shields.io/badge/minecraft-26.4--26.4.1-blue)](https://www.minecraft.net/)
[![Fabric](https://img.shields.io/badge/fabric-%3E%3D0.19.5-blue)](https://fabricmc.net/)
[![Carpet](https://img.shields.io/badge/carpet-%3E%3D26.1-blue)](https://github.com/gnembon/fabric-carpet)
[![License](https://img.shields.io/badge/license-MIT-green)](LICENSE)

[简体中文](README.md) | **English** (this page)

A server-side mod; players do not need to install it. All 27 rules are off by default and are
enabled one at a time with `/carpet <rule> <true|false>`. In `/carpet` they are grouped under the
`LSC` category. Installing the mod on a client is optional and adds chat item icons (also required on clients when using `FletchingTable`).

## Basic information

| Item | Value |
| --- | --- |
| Minecraft | 26.4 – 26.4.1 (`>=26.4 <26.5`; see `mc/26.1-26.3` for 26.1 – 26.3) |
| Fabric Loader | >= 0.19.5 |
| fabric-carpet | >= 26.1 |
| Java | >= 25 |
| Environment | Server-side (client optional) |
| Language | Simplified Chinese / English, follows `/carpet language` |

## Rules

| Option | Default | Description |
| --- | --- | --- |
| `AccurateBlockPlacement` | `false` | Accurate block placement protocol, from Carpet Extra. |
| `AfkMarker` | `false` | Adds an `[AFK]` prefix after five idle minutes. |
| `AlwaysUnlockedRecipes` | `false` | Unlocks every recipe when a player joins; existing unlocks are kept. |
| `BundleAutoEat` | `off` | Silent eating from a bundle: `off` disables it, `saturation` / `slot` pick the order. |
| `ChatHeldItem` | `false` | A `#` in chat is replaced by the held item; the client mod draws its icon. |
| `CommandPing` | `false` | Enables the `/ping` command. |
| `DaytimeSleep` | `false` | Players can sleep during the day, skipping to nightfall. |
| `DeathCoordinates` | `off` | Announces death coordinates; `self` or `broadcast`. |
| `EmeraldTemptsVillagers` | `false` | Villagers follow players holding an emerald. |
| `FastEating` | `false` | Cap for eating and drinking: `true` means 8 ticks, or pick `4` / `8` / `16`. |
| `FastLeafDecay` | `false` | Leaves decay layer by layer within a few seconds once their tree is chopped down. |
| `FastZombieCure` | `false` | A zombie villager cures in three seconds; a weakness potion can also be used by hand and leaves a bottle. |
| `FletchingTable` | `false` | Right-click a fletching table to craft arrows; the slots only take arrows and arrow materials. |
| `HappyGhastBoost` | `false` | A firework rocket dashes the happy ghast you ride; tune with `/lsc ghast ...`. |
| `InventoryTotem` | `false` | A totem of undying in the inventory prevents death. |
| `McdrCommandBridge` | `false` | Enables `/!!` so MCDR commands run as a command instead of chat. |
| `NoFarmlandTrample` | `false` | `true` never breaks farmland; a number allows that many tramples before it breaks. |
| `NoFarmlandTrampleScope` | `players` | Who the trample rule protects; `all` includes mobs. |
| `QuickPaintingSwap` | `false` | Sneak and right-click a painting to cycle to another painting of the same size. |
| `RightClickHarvest` | `false` | Empty-hand or crops/seeds in hand: right-click harvests and replants a grown crop. |
| `SkipCommandConfirm` | `false` | Privileged commands no longer ask for confirmation. |
| `TotemWrench` | `false` | Use a totem of undying as a wrench. |
| `TradePreview` | `false` | Trade preview: the backpack lists every item the villager will ever sell, and the header becomes All trades. |
| `VehicleFireworkBoost` | `false` | A firework rocket pushes the boat or minecart you ride; tune with `/lsc boat|minecart ...`. |
| `VehicleInstantStop` | `off` | The vehicle stops when you get off; `all` / `minecart` / `boat`. |
| `VillagerBackpack` | `false` | Sneak and right-click a named or 1-block-confined villager to open its backpack. |
| `VillagerTradeOptimization` | `false` | Freezes the pathfinding of a boxed-in villager that has a profession and is past novice. |

> Detailed behaviour for each rule is documented in [Rule Reference (docs/RULES_en.md)](docs/RULES_en.md).

## Installation

1. Install Fabric Loader 0.19.5 or newer, plus Fabric API for your Minecraft version.
2. Server: put `fabric-carpet` and this mod in the server's `mods` directory.
3. Client (optional): put this mod in the client's `mods` directory to get the item icons; it needs
   Fabric API (which loads mod resources) but not `fabric-carpet`.

## Commands

| Command | Description |
| --- | --- |
| `/ping` | Show your latency to the server. Requires `commandPing` and operator permission. |
| `/!! <command>` | Forward an MCDR command to MCDR. Requires `mcdrCommandBridge` and operator permission. |
| `/lsc [vehicle key value]` | View or tune firework boost values (`acceleration`, `duration`, `decay`) for `boat`, `minecart`, or `ghast`. Requires operator permission. |
| `/lscwaypoint` | Resend Xaero's share line for your last death coordinates. Requires operator permission. |

## Configuration

Rules are set with `/carpet` and `config/carpet-lsc-addition.conf`; see the Rules table above.

## Notes

- The rules themselves only run on the server, and vanilla clients can join normally. A client
  that installs this mod additionally gets the `chatHeldItem` icons; it does not need
  `fabric-carpet`.
- `accurateBlockPlacement` needs Litematica or Tweakeroo on the client; the other rules have no
  client requirement.
- `totemWrench` rotating does not cause block updates, matching `flippinCactus`.
- `mcdrCommandBridge` depends on MCDR's default `vanilla` handler and the `!!` prefix; without
  MCDR the rule does nothing useful.
- `chatHeldItem` has the server write the item name into the message with the vanilla `show_item`
  hover; a client with this mod swaps that text for the 16×16 icon (drawn by the client, the
  server only sends text), while a client without the mod keeps the light purple item name. The
  icon uses a font shipped by the mod, so a client without Fabric API falls back to the text.
- Singleplayer works too: put this mod and fabric-carpet in the client's `mods` folder and the
  integrated server runs the same logic. `mcdrCommandBridge` is the exception, since there is no
  MCDR in singleplayer.
- Without cheats enabled in singleplayer the commands are never sent to the client, so
  `skipCommandConfirm` cannot remove the "unrecognised command" prompt there.

## Building

```bash
./gradlew build
```

Carpet is a compile-time dependency resolved from `libs/`. Put the Carpet jar there as
`libs/fabric-carpet.jar`, or pass it explicitly:

```bash
./gradlew build -Pcarpet_jar=/path/to/fabric-carpet-26.4.1.jar
```

## License

MIT
