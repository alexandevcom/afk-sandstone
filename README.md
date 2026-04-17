# AFK Sandstone

A RuneLite plugin for AFK sandstone mining at the Desert Quarry. Tracks yield, grinder capacity, and sand production rate, and keeps you alerted when your character stops mining or your inventory fills up.

![Stats panel](images/panel.png)

## Features

**Session tracker**
- **Sand (inv)** — total buckets of sand your inventory is worth, combining the yield of sandstone you're carrying (1kg = 1, 2kg = 2, 5kg = 4, 10kg = 8) with any actual buckets of sand already picked up.
- **Grinder** — parses the grinder capacity from in-game messages and NPC dialog (including Drew's "you've ground enough sandstone for X buckets of sand"), so you always see how many buckets are pending.
- **Sand/hr** — production rate based on the sandstone yield you've added to your inventory this session.
- **Time** — elapsed session time.

**Idle & inventory flash**
- Flashes the viewport when the mining animation stops for a configurable number of ticks — useful for catching depleted rocks while you're AFK.
- Flashes when your inventory fills up so you can deposit without wasting ticks.
- Both triggers, color, duration, and idle threshold are configurable.

![Idle flash](images/flash.png)

**Rock highlighting**
- Outlines active (non-depleted) sandstone rocks with a 3D convex hull.
- Uses object-name matching, so granite and other rocks are ignored.
- Color and toggle are configurable.

![Rock highlighting](images/rocks.png)

## Configuration

| Option | Default | Description |
|---|---|---|
| Flash on idle | on | Flash when mining stops |
| Flash on full inventory | on | Flash when inventory reaches 28/28 |
| Idle ticks | 5 | Ticks without mining before idle flash triggers |
| Flash color | red, 47% alpha | Color of the flash overlay |
| Flash duration (ms) | 1500 | How long the flash lasts |
| Highlight active rocks | on | Outline non-depleted sandstone rocks |
| Rock outline color | green | Outline color |

## How it works

- Mining detection listens for pickaxe animation IDs (all pickaxe tiers including Crystal, 3rd-age, Infernal and Dragon variants).
- Inventory yield is computed from sandstone item IDs in your inventory; the grinder capacity is read directly from chat and NPC dialog widgets, so it also works when you check status through Drew.
- Rock highlighting tracks `GameObjectSpawned` / `GameObjectDespawned` events, filters by object name so only "Sandstone rocks" are highlighted, and reuses RuneLite's convex hull for a 3D outline.

## Development

Requires JDK 11.

```
./gradlew run
```

This launches RuneLite with the plugin loaded from source. Log in with your Jagex account and enable *AFK Sandstone* from the plugin panel.

## License

BSD 2-Clause Simplified License. See [LICENSE](LICENSE).
