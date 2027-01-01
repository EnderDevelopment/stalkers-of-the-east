# Stalkers of the East — A Minecraft Horror Visitor Mod

Stalkers of the East is a Fabric mod for Minecraft 26.3 that adds a single uncanny entity with three escalating states: The Stalker, The Knocker, and The Unmasked. The entity is a horror-atmosphere visitor, not a damage-dealing mob — it silently appears roughly 48 blocks from players during normal gameplay, stalks from a distance, approaches houses and knocks on doors with wooden knock sounds, and finally transforms into a taller, faster chase entity. It never attacks or deals damage, making it ideal for atmosphere, roleplay servers, and horror map building.

## Features

- Three distinct states with different body sizes, speeds, and ambient sounds:
  - **The Stalker** (0.7 x 2.2 blocks): follows players slowly from a distance at low speed, with a soft ambient sound.
  - **The Knocker** (0.8 x 2.8 blocks): approaches players and plays a slow wooden knocking sound when within 5 blocks, on a cooldown.
  - **The Unmasked** (1.0 x 3.4 blocks): a tall, fast silhouette that follows players closely at high speed with a distorted ambient sound.
- Automatic escalation: the entity transforms from Stalker to Knocker after about 45 seconds, and from Knocker to Unmasked after about 35 more seconds, with a transition sound and dimension change at each step.
- Spawning system: every 60 seconds the server checks each player and, if no Stalker exists within 192 blocks, spawns one at a random angle 48 blocks away at the player's height.
- Non-aggressive by design: the entity chases and looks at players but cannot harm them.
- Registered as `stalker:stalker` and named "The Stalker" in English.

## Install

1. Install Fabric Loader (0.20.1 or newer) for Minecraft 26.3.
2. Download and install Fabric API.
3. Ensure you are running Java 25 or newer.
4. Place the built `stalker-1.0.0.jar` into your Minecraft `mods` folder, alongside the Fabric API jar.
5. Launch the game with the Fabric 26.3 profile.

## Use

1. Load a world and join it as a player. No commands are required.
2. Wait — every 60 seconds the server attempts to spawn a Stalker about 48 blocks from any player who does not already have one within 192 blocks.
3. Watch it behave: it will first stalk you slowly from a distance (The Stalker state).
4. After roughly 45 seconds it transforms into The Knocker and walks up to within a few blocks, playing a slow wooden knocking sound at intervals.
5. After roughly 35 more seconds it transforms into The Unmasked — a tall, fast silhouette that follows you closely. It will not deal damage.
6. The entity despawns naturally when killed or when no players are near. To test quickly, reduce the spawn interval in the server tick handler or use a spawn egg / summon command for `stalker:stalker`.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/c1d91913-df56-43c2-9504-d8b397416945?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=c1d91913-df56-43c2-9504-d8b397416945
