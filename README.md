# Cheat Menu Mod

A Fabric mod for Minecraft 1.21.11. Press **G** to open the cheat menu.

## Features

| Feature | Description |
|---|---|
| Flight | Enables creative-style flight |
| Invincibility | You take no damage |
| Freecam | Camera detaches from your body |
| Freelook (F5) | Look around freely in third person |
| Jesus | Walk on water and lava |
| No Fall Damage | Fall from any height safely |
| Player ESP | See players through walls (blue box) |
| Chest ESP | See chests (gold), ender chests (purple), shulkers (pink) through walls |
| Extra Damage | Multiply your outgoing damage (customizable) |
| Custom Reach | Extend your reach distance (customizable) |
| Item Duplicator | Duplicate the item in your hand (customizable amount) |

## Setup & Build

```bash
# 1. Generate the Gradle wrapper JAR
gradle wrapper --gradle-version 9.2.1

# 2. Make gradlew executable
chmod +x gradlew

# 3. Build
./gradlew build
```

Output JAR: `build/libs/cheatmenu-1.0.0.jar`

## Installation

1. Install Fabric Loader 0.18.4 for Minecraft 1.21.11
2. Install Fabric API 0.141.3+1.21.11
3. Drop the JAR into `.minecraft/mods/`
