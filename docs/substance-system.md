# Substance gameplay framework

This document describes game balance and code architecture only. All substances and laboratory progression are fictionalized game systems, not real-world preparation instructions.

## Shared state

The server stores separate state for each broad substance class:
- dependence: rises with repeated use and drives withdrawal severity;
- tolerance: reduces the strength of later gameplay benefits and recovers slowly;
- abstinence timer: tracks time since the last use in that class;
- acute load: a short-lived shared risk meter used by acute crisis mechanics.

The state is stored in player persistent NBT and copied on player clone/death events. Substance classes currently wired into the tick loop are `opioid`, `perception`, `stimulant` and `dissociative`. The latter two are extension points for future content.

## Current gameplay

### Opioids
Morphine, codeine and fentanyl share an opioid dependence/tolerance pool. Their individual item profiles still determine the immediate effect strength. Repeated use increases acute load; use while respiratory depression is already active increases it more quickly. Crossing the acute-risk threshold applies critical intoxication and intensified respiratory depression.

### Withdrawal
Withdrawal begins after a sustained abstinence window when class dependence is high enough. Severity has three stages. Current opioid symptoms include slowness, weakness, hunger and nausea-like disorientation. Perception/dissociative symptoms focus on confusion and weakness. Stimulant withdrawal has reserved hooks for fatigue and weakness.

### Emergency stabilization
The stabilizer injector clears the acute-load meter and active critical-intoxication, respiratory-depression and apnea effects. It does not erase dependence or tolerance; long-term recovery remains a separate survival mechanic.

## Planned classes

| Class | Candidate content | Intended gameplay identity |
|---|---|---|
| Stimulant | Amphetamine-like, mephedrone-like, alpha-PVP-like fictional items | Temporary speed, stamina and focus; crash, insomnia, agitation and cardiovascular-style hazard meter |
| Dissociative | Ketamine-like fictional items | Reduced incoming damage or unusual movement/perception; disorientation, coordination loss and memory gaps |
| Opioid | Existing fictional morphine/codeine/fentanyl items | Healing and temporary health; respiratory risk, apnea, dependence and withdrawal |
| Psychedelic/perception | Existing Dusk/Echo items and future variants | Visual/audio distortions, altered threat perception and post-effect crash |

## Future production content

New items should be acquired through invented plants, anomalous materials, scavenged lab supplies, research unlocks and abstract machine recipes. Recipes should use fictional reagents, process stages and quality grades rather than real-world chemical procedures.

## Balance principles
- Stronger short-term benefits should carry more acute risk and/or longer recovery.
- Tolerance should reduce gameplay benefit without making an item permanently useless.
- Dependence should build over repeated use, not from a single casual interaction.
- Withdrawal should be dangerous and unpleasant but recoverable through time, rest, food, shelter and appropriate in-game support.
- Emergency stabilization should address an acute crisis, not instantly erase long-term dependence.
- Multiplayer effects must be server-authoritative and persist correctly across death/relog.
