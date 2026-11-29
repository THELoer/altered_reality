# Altered Reality

Minecraft 1.20.1 Forge psychological-horror/survival mod.

## Requirements
- JDK 17
- Minecraft Forge 1.20.1 (47.x; build targets 47.2.0)
- Gradle 8.x or IntelliJ IDEA Gradle integration

## Build
Run `gradle build` from repository root. The jar is written to `build/libs/`.

## Development client
Import as a Gradle project in IntelliJ IDEA and run the generated Minecraft Client configuration. With ForgeGradle run tasks, use `gradle runClient`; for a test server use `gradle runServer`.

## Smoke test
1. Start a creative world with Forge and this mod.
2. Run `/give @s alteredreality:dusk_capsule 4` and use it; Altered Perception should appear in the effects HUD.
3. Run `/give @s alteredreality:echo_dust 4` and use it.
4. Save, quit, and rejoin; check for registry/NBT errors in logs.
5. Test multiplayer with the same Forge/mod build on server and clients.

Current contents are prototype items, effects and player NBT values. Hallucination rendering, packets, sound events, full withdrawal/treatment, custom art and balancing are future work. Values are game mechanics, not medical claims.
