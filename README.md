# Altered Reality
Minecraft 1.20.1 Forge psychological-horror/survival mod.

## Requirements
- JDK 17
- Minecraft Forge 1.20.1 (47.x; build targets 47.2.0)
- Gradle 8.x

## Build
Run `gradle build` from repository root. The jar is written to `build/libs/`.

## Development client
Run `gradle runClient` for a development client, or `gradle runServer` for a test server.

## Prototype content
- Poppy crop with eight growth ages, seeds and mature harvest drops.
- Abstract processing chain using fictional laboratory reagents.
- Fictional morphine, codeine and fentanyl gameplay items.
- Periodic healing, temporary health boost, respiratory depression and intermittent apnea effects.
- Existing perception items and dependence/tolerance prototype.

## Smoke test
1. Start a creative world with Forge and this mod.
2. Run `/give @s alteredreality:papaver_seeds 16` and plant on farmland.
3. Wait for growth or use bone meal; harvest at full maturity.
4. Try `/give @s alteredreality:morphine 1`, `/give @s alteredreality:codeine 1` and `/give @s alteredreality:fentanyl 1`.
5. Observe the effect HUD, healing, health boost and possible respiratory-risk/apnea events.
6. Check `logs/latest.log` for resource or registry errors.

## Safety and design
All recipes are fictional game abstractions. They do not represent real extraction, synthesis, dosage or medical guidance. Real-world chemical procedures are deliberately not modeled.

## Known limitations
The crop and item models currently use vanilla placeholder textures. Processing is represented by prototype crafting/smelting recipes, not a dedicated laboratory GUI or machine. The apnea event currently deals brief drowning-type damage as a gameplay warning/hazard. Client hallucination rendering, sound events, treatment mechanics and balancing remain future work.
