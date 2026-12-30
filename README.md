# Ashes of the Domain — Seats of Power

Choose a capital, set faction policies and organize patrol fleets across your colonies. The faction timeline records the milestones of your rise to power.

## Installation

Install these dependencies first.

- LazyLib 3.0 or later
- AshLib 2.3.1 or later
- Building Menu Overhaul 2.2.1 or later
- AoTD – Theory of Toolbox 2.0.1 or later

Extract the [Seats of Power release](https://github.com/Kaysaar/AoTD-SeatsOfPower/releases) into Starsector’s `mods` directory. Check that the mod folder contains `mod_info.json` and `jars/AodCapitals.jar`. Enable the mod and its dependencies in the launcher.

## Command screen

With an AshLib build that supports deferred tabs, Command opens the Faction and Military & Templates panels on first selection. The Faction overview builds only the selected page. Its population chart and legend share one economy snapshot per refresh. Military reports in Command and Intel reuse fleet point totals to avoid scanning patrol routes twice.

## Optional background patrol planning

On Starsector 0.98.5a-RC10, builds with [xCORE](https://github.com/mordzerat/xCORE) support can use xCORE 1.1.0 to balance patrols across eligible bases ahead of the daily update. Enable xCORE in the launcher to use it. Background planning starts at eight patrol fleets. Smaller groups and urgent orders can be processed immediately on the campaign thread.

The mod checks the fleets and bases again before applying a plan. If anything changed or the worker is busy, it resolves the assignments locally.

For development, add `xCORE.jar` to the Java 17 compile classpath alongside the Starsector and mod libraries. Keep it out of `AodCapitals.jar`.
