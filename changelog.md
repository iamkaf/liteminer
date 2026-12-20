# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## 4.10.0

### Changed

- Ported to Minecraft 26.4.1.

## 4.9.0

### Added

- Added Forge support for Minecraft 26.4.

## 3.5.0

### Added

- Minecraft 1.21.11 through 26.1.2: Vein mining no longer breaks blocks inside Open Parties and Claims claims you can't break in.

### Fixed

- Forge and NeoForge 1.21.11 through 26.1.2: Increased Harvesting Time now slows vein mining down.
- Minecraft 1.21.11 through 26.1.2: Turning off Match Deepslate Ore Variants now stops vanilla ores from matching their deepslate variants.
- Minecraft 1.21.11 through 26.1.2: Block highlights now hide the vanilla block outline.

## 4.8.1

### Fixed

- Restored block highlight compatibility with Iris shader packs on Minecraft 26.4.

## 4.8.0

### Changed

- Ported to Minecraft 26.4.

### Fixed

- Minecraft 1.18.2 through 1.20.4: Liteminer's block and tool tags now take effect, including the default exclusion of bedrock.

## 4.7.2

### Fixed

- NeoForge 1.21.1: Liteminer works with NeoForge 21.1.62 and newer again. 4.7.1 required NeoForge 21.1.268, which launchers don't offer yet.

## 4.7.1

### Fixed

- Forge and NeoForge: Increased Harvesting Time now slows vein mining down. The 4.6.0 fix for Forge didn't take effect.
- Turning off Match Deepslate Ore Variants now stops vanilla ores from matching their deepslate variants.

## 4.7.0

### Added

- Vein mining no longer breaks blocks inside Open Parties and Claims claims you can't break in.

## 4.6.0

### Changed

- Ported to Minecraft 1.18.2, 1.19.4, 1.20.1, 1.20.4, 1.21, 1.21.1, and 1.21.4 through 1.21.10.
- BREAKING: Minecraft 1.21.11, 26.1, 26.1.1, and 26.1.2 now run Liteminer 4 and require Konfig instead of Forge Config API Port. Settings reset to their defaults.
  - Get it from [Modrinth](https://modrinth.com/mod/konfig) or [CurseForge](https://www.curseforge.com/minecraft/mc-mods/konfig)

### Fixed

- Forge: The harvest time setting now works.
- Minecraft 1.21.11 through 26.1.2: Block highlights now hide the vanilla block outline.

## 4.5.2 / 3.4.2

### Fixed

- Right-clicking with the vein mine key no longer strips or tills blocks around one your tool can't change.

## 4.5.1 / 3.4.1

### Changed

- "Too hungry to mine!" now shows in orange in place of the block count.
  Thanks to [@AoSankaku](https://github.com/AoSankaku)!
- The HUD keeps showing your shape while you hold the vein mine key, even when you aren't looking at a block.
  Thanks to [@AoSankaku](https://github.com/AoSankaku)!

### Fixed

- Vein mining no longer breaks blocks inside spawn protection or outside the world border.
- The block that breaks your tool while vein mining now drops its items.
- Liteminer no longer loads before Amber on Forge and NeoForge.

## 4.5.0 / 3.4.0

### Added

- Added a "How should blocks drop" setting. "Together" drops a vein's items and experience where you broke the first block, and "At each block" drops them where each block was. It stays on "Together" by default.

### Changed

- Experience from vein mining now drops together with the items.
- Requires Konfig 0.9.0 or newer on Minecraft 26.2 and 26.3.

### Fixed

- Vein mining now respects the `block_drops` game rule.

## 4.4.0 / 3.3.0

### Added

- Added an "Allow Vein Mining at Zero Hunger" setting. Turn it off to stop vein mining while your hunger bar is empty, and Liteminer's HUD shows "Too hungry to mine!" in red. It stays on by default, so vein mining works the same unless you change it.
  Thanks to [@AoSankaku](https://github.com/AoSankaku)!

### Fixed

- Vein mining no longer drains hunger while Farmer's Delight's Nourishment effect is active.
  Thanks to [@AoSankaku](https://github.com/AoSankaku)!

## 4.3.2 / 3.2.2

### Fixed

- Fixed a crash when leaving a world on NeoForge.

## 4.3.1 / 3.2.1

### Changed

- Matching settings now say they apply to shapeless vein mining, not tunnel, staircase, or 3x3 shapes.

### Fixed

- Small Tunnel, Staircase, and 3x3 no longer expand from torches and other instant-break blocks.

## 4.3.0 / 3.2.0

### Added

- Liteminer shows server-support warnings in red in its HUD and colors selection outlines crimson when server support is missing or confirmation fails. Connection checks are also available in `/amber doctor`.
- Mining controls now wait for confirmation from compatible servers. Older servers retain their existing mining behavior.

### Changed

- Requires Amber 11.4.0 or newer.
- Requires Konfig 0.8.1 on Minecraft 26.2 and newer so clients can join servers without the mod.

### Fixed

- Client settings now load after Konfig initializes on Forge and NeoForge.

## 4.2.1

### Fixed

- Fixed a crash when block highlights are shown with Improved Transparency enabled.
- Restored block highlight compatibility with Iris shader packs on Minecraft 26.3.

## 4.2.0

### Changed

- Ported to Minecraft 26.3.

## 4.1.4

### Added

- Added Turkish translation.

### Changed

- Increased Harvesting Time now defaults to disabled.
- Updated Spanish, French, Brazilian Portuguese, and Ukrainian translations.

### Fixed

- Vein-mined item drops now spawn together at the block the player broke.

## 3.1.5

### Added

- Added Turkish translation.

### Changed

- Increased Harvesting Time now defaults to disabled.
- Updated Spanish, French, Brazilian Portuguese, and Ukrainian translations.

### Fixed

- Vein-mined item drops now spawn together at the block the player broke.

## 4.1.3

### Fixed

- The Block Break Limit slider can now be adjusted one block at a time with the arrow keys and reset to 64 with right-click.
- Block highlight lines now render correctly when Iris shaders are enabled.
- Require Correct Tool no longer blocks vein mining for blocks that can be harvested without a tool.
- Vein-mined item drops no longer spawn inside adjacent blocks and rise toward the surface.

## 3.1.4

### Fixed

- The Block Break Limit slider can now be adjusted one block at a time with the arrow keys and reset to 64 with right-click.
- Block highlight lines now render correctly when Iris shaders are enabled.
- Require Correct Tool no longer blocks vein mining for blocks that can be harvested without a tool.
- Vein-mined item drops no longer spawn inside adjacent blocks and rise toward the surface.

## 4.1.2

### Fixed

- The HUD block count and shape text now keep updating when block highlights are disabled.
- NeoForge: Silk Touch now suppresses experience from secondary ore blocks during vein mining.

## 3.1.3

### Fixed

- The HUD block count and shape text now keep updating when block highlights are disabled.
- NeoForge: Silk Touch now suppresses experience from secondary ore blocks during vein mining.

## 4.1.1

### Fixed

- NeoForge: The Mods screen config button is now enabled again.
- Forge: The Mods screen config button now opens the Konfig config screen.

## 4.1.0

### Changed

- The Key Mode client option now uses a dropdown in the in-game config screen.
- Liteminer now requires Konfig 0.5.0 or newer.

## 4.0.0

### Added

- Added Konfig-powered config screens for Minecraft 26.2.

### Changed

- Ported to Minecraft 26.2.
- BREAKING: Liteminer now requires Konfig for configuration support.
  - Get it from [Modrinth](https://modrinth.com/mod/konfig) or [CurseForge](https://www.curseforge.com/minecraft/mc-mods/konfig)
- Existing config values migrate into the new categorized TOML layout.

## 3.1.2

### Changed

- Backported the 3.1.x Liteminer line to Minecraft 1.21.11, 26.1, and 26.1.1.
- Liteminer 3.1.2 now requires Amber 11.1.1 or newer.

### Fixed

- Large block selection highlights now draw cleaner exterior outlines with better performance.
- Highlight outlines no longer leave stray broken edge segments on large selections.

### Removed

- Removed the experimental animated highlight color option.

## 3.1.1

### Added
- Synced Ukrainian translations from `i18n.kaf.sh` for the latest version.

### Fixed
- Harvest Time Modifier now scales mining speed from the actual selected block count and shape.
- Food exhaustion is no longer applied to right-click vein interactions that do not consume an action.
- Mining shape names are now localizable.

### Credits
- Ukrainian translation by `Ɦrim`.

## 3.1.0

### Added
- Added `/liteminer config` for opening the config screen where supported, with a Forge fallback that links to the config folder.
- Added a public Liteminer API for addon integrations, including veinmine lifecycle events, player state helpers, shape registration, and HUD customization hooks.
- Synced German, British English, European Spanish, Hungarian, and Polish translations from `i18n.kaf.sh` for the latest version.

### Changed
- Improved high-count block highlight rendering performance by one bajillion % by drawing exposed boundary edges directly instead of building large outline shape unions.
- Improved highlight performance for dense plant and leaf selections.

### Credits
- German and British English translations by `JoAiJo`.
- European Spanish translation by `Leshton`.
- Hungarian translation by `bayi`.
- Polish translation by `div1ne`.

## 3.0.3

### Added
- Synced French, Brazilian Portuguese, Simplified Chinese, and Traditional Chinese translations from `i18n.kaf.sh` across the supported versions.

### Credits
- French translation by `.Polloclown`.
- Brazilian Portuguese translation by `Kaf`.
- Simplified Chinese translation by `虾米逃生计划`.
- Traditional Chinese translation by `sunmoonzero`.

## 3.0.2

### Fixed
- Staircase shapes now follow the mined block face instead of coarse player yaw.
- Staircase Up now validates the actual lower block before mining it.
- Staircases now stop exactly at the configured block break limit.

### Changed
- Staircase Up and Staircase Down now mine a three-block-tall path.

### Credits

- Staircase-down adjustment by Evarika.

## 3.0.0

### Added
- Ported Liteminer to Minecraft **26.1**.

### Changed
- Liteminer `26.1` now targets Java **25**.
- This release is available on **Fabric** and **NeoForge**.

## 2.0.0

### Fixed
- Vein mining crops now distinguishes **grown** vs **growing** crops, so harvesting mature crops won't break nearby immature crops.
- **NeoForge:** Experience orbs now drop from all blocks when vein mining, not just the first block.
- **Block mining statistics** now track all blocks broken during vein mining.

### Added
- New config option: `distinguish_grown_crops` (default: enabled) to toggle the grown-vs-growing crop selection behavior.
- New config option: `match_deepslate_ore_variants` (default: enabled) to treat `<name>_ore` and `deepslate_<name>_ore` as the same block for vein mining.
- New client config options to customize highlight line colors (foreground + see-through) using the 16 Minecraft wool colors.
- New client config option: `show_highlights` (default: enabled) to completely disable block highlights if desired.

### Changed
- Improved performance of block highlights, especially when using high block break limits

## 1.5.0

### Added
- Ported to Minecraft **1.21.11**.

## 1.4.1

### Fixed
- Fixed a startup crash on Fabric.

## 1.4.0

### Added
- Ported to Minecraft **1.21.10**.

### Fixed
- Fixed a bug that would prevent you from changing shapes on NeoForge.

### Changed
- Note: remember to update **Amber**.

## 1.3.0

### Added
- Ported to Minecraft **1.21.9**.

### Fixed
- Reduced lines squiggliness.

## 1.2.1

### Added
- Ported to Minecraft **1.21.7** and **1.21.8**.

## 1.2.0

### Added
- Ported to Minecraft **1.21.6**.

## 1.1.0

### Added
- Ported to Minecraft **1.21.5**.

## 1.0.0

### Added
- First stable release of Liteminer.
- Added tags for blacklisting blocks and tools:
  - Item tags:
    - `liteminer:excluded_tools`
    - `liteminer:included_tools`
  - Block tags:
    - `liteminer:excluded_blocks`
    - `liteminer:block_whitelist`
  - Compatibility note: tags are compatible with FTB Ultimine tags.

## 0.5.2-beta.9

### Fixed
- Added a missing mod to the dependency list.

## 0.5.1-beta.8

### Fixed
- Fixed a mixin failing to apply.

## 0.5.0-beta.7

### Added
- Ported to Minecraft **1.21.4**.

## 0.4.0-beta.6

### Added
- Ported to Fabric **1.20.1**.
- Ported to Forge **1.20.1**.
- Slightly changed the outlines.

### Changed
- Added description for `require_correct_tool_enabled` config option.

## 0.3.2-beta.5

### Added
- Added a HUD scale in the client config.

### Fixed
- Fixed the text in the HUD when selecting 1 block (singular vs plural).
- Stopped the hotbar from scrolling when changing shapes on NeoForge.

## 0.3.1-beta.4

### Fixed
- Liteminer no longer breaks bedrock. ([#3](https://github.com/iamkaf/mod-issues/issues/3))
- Ice now melts correctly.
- Fixed a bug where player heads didn't retain their skin.
- Added missing Show HUD translation.

## 0.3.0-hotfix-beta.3

### Fixed
- Added a missing translation.

## 0.3.0-beta.2

### Added
- Added a client config section with **Key Mode** and **Show HUD** options.
- Added shapes feature: Shapeless, Small Tunnel, 3x3, Staircase Up, Staircase Down.
- Added a HUD to show selected blocks count and current mining shape.
- Added feature to right-click blocks with tools (stripping, pathing, hoeing).

### Fixed
- Fixed a bug where sometimes air would be highlighted.
- Player heads will not be mined since their textures are not retained.

## 0.2.2-beta.1

### Fixed
- Resolved a server-side crash.

## 0.2.1-beta.1

### Fixed
- The mod wasn't loading in 1.21 even though it was compatible.

## 0.2.0-beta.1

### Added
- Added a configuration file.
- Added config for key mode (HOLD/TOGGLE).
- Added config for preventing tool breaking.
- Added config for block break limit.
- Added config for increased harvest time.
- Added config for food exhaustion.

## 0.1.0-alpha.2

### Added
- Initial release.

## Types of changes

- `Added` for new features.
- `Changed` for changes in existing functionality.
- `Deprecated` for soon-to-be removed features.
- `Removed` for now removed features.
- `Fixed` for any bug fixes.
- `Security` in case of vulnerabilities.
