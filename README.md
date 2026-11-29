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
- Abstract processing chain using fictional laboratory reagents.
- Fictional morphine, codeine and fentanyl gameplay items.
- Periodic healing, temporary health boost, respiratory depression, apnea and critical-intoxication events.
- Persistent per-class dependence and tolerance, withdrawal stages and an emergency stabilizer injector.
- Existing perception items using the same shared substance-state framework.

## Smoke test
1. Start a creative world with Forge and this mod.
2. Run `/give @s alteredreality:papaver_seeds 16` and plant on farmland.
3. Wait for growth or use bone meal; harvest at full maturity.
4. Try `/give @s alteredreality:morphine 8`, `/give @s alteredreality:codeine 8` and `/give @s alteredreality:fentanyl 8`.
5. Repeatedly use a test item to observe dependence, tolerance and acute-risk effects.
6. Try `/give @s alteredreality:stabilizer_injector 1` during a critical-intoxication event.
7. Allow in-game time to pass without re-use to observe withdrawal symptoms and gradual recovery.
8. Check `logs/latest.log` for resource or registry errors.

## Substance framework
See [docs/substance-system.md](docs/substance-system.md) for the current gameplay model and planned class extension points.

## Safety and design
All recipes and lab interactions are fictional game abstractions. They do not represent real extraction, synthesis, dosage or medical guidance. Real-world chemical procedures are deliberately not modeled.

## Known limitations
The crop and item models currently use vanilla placeholder textures. Processing is represented by prototype crafting/smelting recipes, not a dedicated laboratory GUI or machine. Hallucination rendering, sound events, richer treatment and balancing remain future work.
