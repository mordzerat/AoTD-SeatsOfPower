# Ashes of the Domain — Seats of Power

**Unofficial fork** maintained by [mordzerat](https://github.com/mordzerat/AoTD-SeatsOfPower). Original mod by [Kaysaar](https://github.com/Kaysaar/AoTD-SeatsOfPower).

Choose a capital, set faction policies and organize patrols. Follow major milestones on the faction timeline.

[Download 3.3.3](https://github.com/mordzerat/AoTD-SeatsOfPower/releases/tag/v3.3.3) · [SHA-256](https://github.com/mordzerat/AoTD-SeatsOfPower/releases/download/v3.3.3/SHA256SUMS.txt) · Starsector 0.98.5a-RC10

## Installation

1. Close Starsector and move any previous copy of Seats of Power out of `mods`.
2. Extract [Ashes.of.The.Domain.-Seats.Of.Power.zip](https://github.com/mordzerat/AoTD-SeatsOfPower/releases/download/v3.3.3/Ashes.of.The.Domain.-Seats.Of.Power.zip) into `mods`. Check that `mod_info.json` and `jars/AodCapitals.jar` are inside the same mod folder.
3. Install [LazyLib 3.0+](https://github.com/LazyWizard/lazylib/releases), [AshLib 2.3.4](https://github.com/mordzerat/Kaysaar-AshLib/releases/tag/v2.3.4), [Building Menu Overhaul 2.2.3](https://github.com/mordzerat/Building-Menu-Overhaul/releases/tag/v2.2.3), [Theory of Toolbox 2.0.4](https://github.com/mordzerat/AoTD-ToolboxTheory/releases/tag/v2.0.4). Enable the mod and its dependencies in the launcher.

To use additional CPU cores, enable [xCORE](https://github.com/mordzerat/xCORE/releases/latest) 2.2.6 or newer (requires Java 28). Calculations run locally when xCORE is unavailable.

## Features

### Faction and military reports

Open **Command → Faction** to review the capital and population chart. Policies, timeline and military pages load when you select them. The timeline reuses map data, and Command and Intel share fleet point totals. For large catalogs, xCORE can match ships to variants before you open the template editor.

### Patrol planning

With at least eight patrol fleets, xCORE can plan assignments across eligible bases before the daily update. The campaign thread checks the fleets and bases again before applying the plan. It handles urgent orders, smaller groups and changes to the plan locally.

The download leaves campaign music playing unless an optional menu soundtrack is installed.

## Verification

Run `python tools/verify.py` with Python 3.9 or later to check the manifest, version links and runtime JAR. To check a release, download the ZIP and `SHA256SUMS.txt` into the same folder and pass the ZIP path as the final argument.

## Development

The release was compiled with Mikohime’s JDK 28 beta, build 29, targeting Java 17.

Add Starsector, the mod dependencies and `xCORE.jar` to the compile classpath. Keep xCORE classes out of the mod JAR.

Compile the standalone programs in `tests` separately. Run them with assertions enabled (`-ea`) both with and without xCORE. The optional Hands of Demiurge integration requires its API at compile time.

Work on `main` in [this fork](https://github.com/mordzerat/AoTD-SeatsOfPower). Keep upstream read-only. Never submit pull requests to the original AoTD repositories or companion libraries.
