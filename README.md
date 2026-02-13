# PrimaxBlockRegen - Minecraft Paper 1.19.4 Plugin

A highly configurable block regeneration plugin for Minecraft Paper 1.19.4 servers.

## Features

- **World-specific Protection**: Configure a specific world where block breaking is restricted
- **Blacklist System**: Only blocks listed in `blacklist.yml` can be broken in the protected world
- **Smart Regeneration**: 
  - **Ores**: Drop items directly to inventory, turn into cobblestone (or air) temporarily, then regenerate to original state
  - **Logs**: Drop items directly to inventory, turn into air temporarily, then regenerate at exact location
  - **Crops**: Only harvest when fully grown, drop items to inventory, regenerate after configured time
- **Fully Configurable**: Every message, timer, and setting can be customized
- **Fortune Support**: Respects Fortune enchantment for ore drops
- **Direct to Inventory**: Option to add drops directly to player inventory

## Configuration

### config.yml

```yaml
# World name where the plugin is active
world-name: "spawn"

# Regeneration times for each block type (in seconds)
regen-times:
  coal_ore: 30
  iron_ore: 45
  # ... etc

# Enable cobblestone placeholder (true = cobblestone, false = air)
enable-cobble:
  coal_ore: true
  iron_ore: true
  oak_log: false  # Logs typically use air
  wheat: false    # Crops typically use air
  # ... etc

# Add drops directly to inventory
direct-to-inventory: true

# Customizable messages
messages:
  plugin-enabled: "&a[PrimaxBlockRegen] &7Plugin has been enabled!"
  no-permission: "&cYou don't have permission to break blocks here!"
  # ... etc
```

### blacklist.yml

Lists all blocks that CAN be broken in the protected world. All other blocks are protected.

```yaml
breakable-blocks:
  - COAL_ORE
  - IRON_ORE
  - DIAMOND_ORE
  - OAK_LOG
  - WHEAT
  # ... etc
```

## How It Works

### Ores
1. Player mines an ore (e.g., Iron Ore)
2. The ore drops are calculated with Fortune support
3. Items are added directly to player's inventory
4. Block turns into cobblestone (if `enable-cobble: true`) or air (if `false`)
5. After X seconds (configured in `regen-times`), block regenerates to original ore

### Logs
1. Player breaks a log (e.g., Oak Log)
2. Log drops to player's inventory
3. Block turns into air (or cobblestone if configured)
4. After X seconds, log regenerates at exact location with original state

### Crops
1. Plugin checks if crop is fully grown
2. If not fully grown, normal behavior (can't break)
3. If fully grown, drops are added to inventory
4. Block turns into air
5. After X seconds, crop regenerates at exact location in fully grown state

## Commands

- `/blockregen reload` - Reload configuration files (requires `primaxblockregen.reload` permission)
- `/blockregen help` - Show help message

**Aliases**: `/br`, `/bregen`

## Permissions

- `primaxblockregen.reload` - Allows reloading the plugin (default: op)
- `primaxblockregen.bypass` - Allows bypassing block protection (default: op)

## Installation

2. Copy JAR file to your server's `plugins/` folder
3. Restart your server
4. Configure `config.yml` and `blacklist.yml` to your needs
5. Use `/blockregen reload` to apply changes

## Support

For issues, questions, or suggestions, please contact Primax Studios.
[Primax Studios Discord](https://discord.gg/BZPepWZMFf)

## Credits

- **Author**: MrErrorX
- **Studio**: Primax Studios
- **Version**: 1.0.0
- **API**: Paper 1.19.4

## License

© 2026 Primax Studios. All rights reserved.

