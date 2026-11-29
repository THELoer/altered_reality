# Altered Reality

Minecraft 1.20.1 Forge psychological-horror/survival mod.

## Requirements
- JDK 17
- Minecraft Forge 1.20.1 (47.x; build targets 47.2.0)
- Gradle 8.8 (ForgeGradle 6.x compatibility)

## Build
Run `gradle build` from repository root. The jar is written to `build/libs/`.

## Development client
Run `gradle runClient` for a development client, or `gradle runServer` for a test server.

## Prototype content
- Poppy crop with eight growth ages, seeds and mature harvest drops.
- Industrial laboratory station with a custom GUI, persistent input/output inventory and timed abstract analysis.
- Player-persistent research discoveries and a portable Research Archive journal.
- Fictional laboratory reagents and abstract sample-characterization tasks.
- Fictional substance gameplay profiles, dependence, tolerance, withdrawal and acute-risk systems.
- Hidden stress model with recovery from XP, quiet activities, food, sleep and selected gameplay effects.
- Chemical-reference tooltips with formulas, families and short descriptive notes for 13 compounds.

## Laboratory quick test
1. Place a Laboratory Table and interact with it.
2. Put Anomalous Residue in input slot 1, Empty Sample Jar in slot 2 and Precision Scale in slot 3.
3. Wait about 10 seconds for the sample analysis to finish; collect the Sealed Vial from the output slot.
4. For the archive study, place Sealed Vial, Laboratory Notes and Laboratory Glassware in the three input slots.
5. Collect the Research Archive. Use it from the hotbar to view discoveries saved to your player.
6. Research unlocks are awarded to players within 8 blocks when a process completes.

Processing starts automatically when the inputs match. The station has no fuel requirement in this prototype. Its inventory and in-progress timer are saved with the block entity. Breaking the station drops its stored items.

## Project documentation
Development notes are maintained in Russian:
- [Текущее состояние проекта](docs/PROJECT_STATUS.md)
- [План разработки](docs/ROADMAP.md)
- [Банк идей](docs/IDEAS_BACKLOG.md)
- [Архитектура систем](docs/SYSTEMS_OVERVIEW.md)
- [История изменений](docs/CHANGELOG.md)
- [Лабораторная система](docs/LABORATORY_SYSTEM.md)
- [Модель веществ](docs/substance-system.md)

## Safety and design
All recipes and lab interactions are fictional game abstractions. They do not represent real extraction, synthesis, dosage or medical guidance. Real-world chemical procedures are deliberately not modeled.

## Known limitations
The industrial station currently supports two abstract analysis tasks. Research flags are stored per player for players near the station at completion. Dedicated research-tree UI, custom animations, sounds and configurable process durations remain future work.
