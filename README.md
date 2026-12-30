# Ashes of the Domain — Seats of Power

Choose a capital, set faction policies and organize patrol fleets across your colonies. The faction timeline records the milestones of your rise to power.

## Installation

This update requires **Seats of Power 3.3.1** for Starsector 0.98.5a-RC10. It replaces `jars/AodCapitals.jar` and keeps your existing assets and settings.

1. Close Starsector. If needed, install [the full mod by Kaysaar](https://github.com/Kaysaar/AoTD-SeatsOfPower/releases/tag/3.3.1) and its dependencies, [LazyLib 3.0+](https://github.com/LazyWizard/lazylib/releases), [AshLib 2.3.1](https://github.com/Kaysaar/Kaysaar-AshLib/releases/tag/2.3.1), [Building Menu Overhaul 2.2.1](https://github.com/Kaysaar/Building-Menu-Overhaul/releases/tag/2.2.1) and [Theory of Toolbox 2.0.2](https://github.com/Kaysaar/AoTD-ToolboxTheory/releases/tag/2.0.2).
2. Back up `jars/AodCapitals.jar` outside the mod folder.
3. Extract [AoTD-SeatsOfPower-3.3.1-xcore.1.zip](https://github.com/mordzerat/AoTD-SeatsOfPower/releases/download/v3.3.1-xcore.1/AoTD-SeatsOfPower-3.3.1-xcore.1.zip) into the folder containing this mod’s `mod_info.json`. Allow the existing JAR to be replaced.
4. Enable the mod and its dependencies in the launcher. Enable [xCORE 1.1.0](https://github.com/mordzerat/xCORE/releases/tag/v1.1.0) for background work.

If xCORE is disabled or busy, calculations run locally. To undo the update, close Starsector and put the original JAR back.

Use the [AshLib update](https://github.com/mordzerat/Kaysaar-AshLib/releases/tag/v2.3.1-xcore.1) to delay loading hidden Command tabs until you select them.

## Faction and military reports

Open **Command → Faction** to review the capital and population chart. The overview builds the selected page and shares one set of colony figures between the chart and its legend. Command and Intel reuse fleet point totals when displaying military reports.

## Patrol planning

With at least eight patrol fleets, xCORE can plan assignments across eligible bases before the daily update. The campaign thread checks the fleets and bases again before applying the plan. It handles urgent orders, smaller groups and changes to the plan locally.

## Development

The [release source](https://github.com/mordzerat/AoTD-SeatsOfPower/tree/v3.3.1-xcore.1) targets Java 17. The update was built and tested with Mikohime’s JDK 28 beta, build 29. Add `xCORE.jar` to the compile classpath alongside Starsector and the mod dependencies. Keep xCORE classes out of `AodCapitals.jar`.

Compile the programs in `tests` separately. Run them with assertions enabled (`-ea`) both with and without xCORE on the runtime classpath.
