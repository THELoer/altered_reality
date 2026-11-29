# Altered Reality — gameplay systems

All substance identities and laboratory progression are fictionalized gameplay. Recipes use abstract Minecraft resources and invented reagents, never real-world preparation procedures.

## Laboratory progression
The Laboratory Table is a dedicated block that opens a crafting interface. It is crafted from a vanilla crafting table, iron, glass and redstone. It is the central landmark for laboratory-themed crafting.

Laboratory equipment:
- Laboratory Glassware and Empty Sample Jars: containers used as abstract crafting ingredients.
- Research Archive and Laboratory Notes: paper goods for the research theme.
- Protective Goggles and Lab Coat: roleplay equipment and crafting components.
- Precision Scale and Laboratory Burner: abstract tools.
- Anomalous Residue: fictional exploration reward.
- Stabilizer, Catalyst, Synthetic Base and Sealed Vial: fictional supplies.

All recipes are ordinary Minecraft recipes. They do not encode real chemistry, ratios, extraction steps, temperatures or synthesis procedures.

## Player state
The server stores persistent dependence, tolerance, abstinence time and acute-load values per broad substance class. Data is stored in player persistent NBT and copied on player clone/death events. Tick processing is server-side.

## Gameplay families
- Opioids: morphine, codeine and fentanyl share dependence/tolerance; profiles differ in duration and respiratory risk.
- Stimulants: amphetamine, mephedrone, alpha-PVP, cocaine and MDMA provide temporary movement/mining boosts followed by a crash.
- Dissociative: ketamine emphasizes altered perception, confusion and movement penalties.
- Psychedelic: LSD, psilocybin, DMT and mescaline have distinct perception durations and visual intensity.
- Cannabis: a shorter, milder perception profile.
- Dusk Capsule and Echo Dust remain temporary prototype items.

## Recovery
Withdrawal has escalating stages and is designed as a recoverable survival mechanic. The stabilizer injector clears acute crisis effects and acute load; it does not erase dependence or tolerance.

## Design principles
- Short-term benefits carry meaningful trade-offs.
- Dependence grows through repeated use, not one casual use.
- Tolerance reduces benefits without making items permanently useless.
- Withdrawal is unpleasant but recoverable through survival gameplay.
- Multiplayer state changes remain server-authoritative.
