# Ashes of the Domain — Seats of Power

Choose a capital, set faction policies and organize patrols. Follow major milestones on the faction timeline.

[Download 3.3.2](https://github.com/mordzerat/AoTD-SeatsOfPower/releases/tag/v3.3.2) · Starsector 0.98.5a-RC10 · Original mod by [Kaysaar](https://github.com/Kaysaar/AoTD-SeatsOfPower)

## Installation

1. Close Starsector and move any previous copy of Seats of Power out of `mods`.
2. Extract [Ashes.of.The.Domain.-Seats.Of.Power.zip](https://github.com/mordzerat/AoTD-SeatsOfPower/releases/download/v3.3.2/Ashes.of.The.Domain.-Seats.Of.Power.zip) into `mods`. Check that `mod_info.json` and `jars/AodCapitals.jar` are inside the same mod folder.
3. Install [LazyLib 3.0+](https://github.com/LazyWizard/lazylib/releases), [AshLib 2.3.2](https://github.com/mordzerat/Kaysaar-AshLib/releases/tag/v2.3.2), [Building Menu Overhaul 2.2.2](https://github.com/mordzerat/Building-Menu-Overhaul/releases/tag/v2.2.2), [Theory of Toolbox 2.0.3](https://github.com/mordzerat/AoTD-ToolboxTheory/releases/tag/v2.0.3). Enable the mod and its dependencies in the launcher.

Enable [xCORE 1.1.0](https://github.com/mordzerat/xCORE/releases/tag/v1.1.0) to use additional CPU cores. Calculations run locally when xCORE is unavailable.

Install the [AshLib update](https://github.com/mordzerat/Kaysaar-AshLib/releases/tag/v2.3.2) to load Command tabs on first selection.

## Faction and military reports

Open **Command → Faction** to review the capital and population chart. The overview builds the selected page and shares one set of colony figures between the chart and its legend. Command and Intel reuse fleet point totals when displaying military reports.

## Patrol planning

With at least eight patrol fleets, xCORE can plan assignments across eligible bases before the daily update. The campaign thread checks the fleets and bases again before applying the plan. It handles urgent orders, smaller groups and changes to the plan locally.

The download leaves campaign music playing unless an optional menu soundtrack is installed.

## Development

The release was compiled with Mikohime’s JDK 28 beta, build 29, targeting Java 17. Add Starsector, the mod dependencies and `xCORE.jar` to the compile classpath. Keep xCORE classes out of the mod JAR. Compile the standalone programs in `tests` separately. Run them with assertions enabled (`-ea`) both with and without xCORE. The optional Hands of Demiurge integration requires its API at compile time.
