# PrimaxBlockRegen - Customization Examples

## Common Scenarios & Solutions

### Scenario 1: Public Mining World
**Goal**: Players can mine ores that regenerate slowly

**Configuration:**
```yaml
# config.yml
world-name: "mining"

regen-times:
  diamond_ore: 600        # 10 minutes
  deepslate_diamond_ore: 600
  emerald_ore: 600
  deepslate_emerald_ore: 600
  gold_ore: 300           # 5 minutes
  deepslate_gold_ore: 300
  iron_ore: 180           # 3 minutes
  deepslate_iron_ore: 180
  coal_ore: 120           # 2 minutes
  deepslate_coal_ore: 120

enable-cobble:
  diamond_ore: true
  emerald_ore: true
  gold_ore: true
  iron_ore: true
  coal_ore: true
  # Enable for all deepslate variants too

direct-to-inventory: true
```

```yaml
# blacklist.yml
breakable-blocks:
  - COAL_ORE
  - DEEPSLATE_COAL_ORE
  - IRON_ORE
  - DEEPSLATE_IRON_ORE
  - GOLD_ORE
  - DEEPSLATE_GOLD_ORE
  - DIAMOND_ORE
  - DEEPSLATE_DIAMOND_ORE
  - EMERALD_ORE
  - DEEPSLATE_EMERALD_ORE
  - COPPER_ORE
  - DEEPSLATE_COPPER_ORE
  - LAPIS_ORE
  - DEEPSLATE_LAPIS_ORE
  - REDSTONE_ORE
  - DEEPSLATE_REDSTONE_ORE
```

---

### Scenario 2: Logging/Forestry World
**Goal**: Players can chop trees that regrow

**Configuration:**
```yaml
# config.yml
world-name: "forestry"

regen-times:
  oak_log: 45
  spruce_log: 45
  birch_log: 45
  jungle_log: 60
  acacia_log: 45
  dark_oak_log: 60
  mangrove_log: 60
  cherry_log: 45

enable-cobble:
  oak_log: false          # Use air, not cobblestone
  spruce_log: false
  birch_log: false
  jungle_log: false
  acacia_log: false
  dark_oak_log: false
  mangrove_log: false
  cherry_log: false

direct-to-inventory: true
```

```yaml
# blacklist.yml
breakable-blocks:
  - OAK_LOG
  - SPRUCE_LOG
  - BIRCH_LOG
  - JUNGLE_LOG
  - ACACIA_LOG
  - DARK_OAK_LOG
  - MANGROVE_LOG
  - CHERRY_LOG
  - CRIMSON_STEM
  - WARPED_STEM
  # Optionally add leaves
  - OAK_LEAVES
  - SPRUCE_LEAVES
  # etc.
```

---

### Scenario 3: Farm World
**Goal**: Crops can be harvested and regrow automatically

**Configuration:**
```yaml
# config.yml
world-name: "farm"

regen-times:
  wheat: 30              # 30 seconds
  carrots: 30
  potatoes: 30
  beetroots: 30
  nether_wart: 45
  cocoa: 40

enable-cobble:
  wheat: false           # Always use air for crops
  carrots: false
  potatoes: false
  beetroots: false
  nether_wart: false
  cocoa: false

direct-to-inventory: true
```

```yaml
# blacklist.yml
breakable-blocks:
  - WHEAT
  - CARROTS
  - POTATOES
  - BEETROOTS
  - NETHER_WART
  - COCOA
  # Optionally allow tilling
  - GRASS_BLOCK
  - DIRT
```

---

### Scenario 4: Mixed Resource World
**Goal**: Ores, logs, and crops all regenerate

**Configuration:**
```yaml
# config.yml
world-name: "resource"

regen-times:
  # Ores - Long times
  diamond_ore: 300
  emerald_ore: 300
  gold_ore: 180
  iron_ore: 120
  coal_ore: 60
  
  # Logs - Medium times
  oak_log: 45
  spruce_log: 45
  birch_log: 45
  
  # Crops - Short times
  wheat: 20
  carrots: 20
  potatoes: 20

enable-cobble:
  # Ores use cobblestone
  diamond_ore: true
  gold_ore: true
  iron_ore: true
  coal_ore: true
  
  # Logs and crops use air
  oak_log: false
  spruce_log: false
  wheat: false
  carrots: false
  potatoes: false

direct-to-inventory: true
```

---

### Scenario 5: PvP Resource World
**Goal**: Fast regeneration, prevent building

**Configuration:**
```yaml
# config.yml
world-name: "pvp_resource"

regen-times:
  # Very fast regeneration for PvP competition
  diamond_ore: 30
  gold_ore: 20
  iron_ore: 15
  coal_ore: 10

enable-cobble:
  diamond_ore: false     # Use air for faster gameplay
  gold_ore: false
  iron_ore: false
  coal_ore: false

direct-to-inventory: true
```

```yaml
# blacklist.yml
breakable-blocks:
  # Only ores, no building blocks
  - DIAMOND_ORE
  - GOLD_ORE
  - IRON_ORE
  - COAL_ORE
  - EMERALD_ORE
  # Don't add stone, cobblestone, dirt, etc.
```

---

### Scenario 6: Nether Resource World
**Goal**: Nether-specific ores regenerate

**Configuration:**
```yaml
# config.yml
world-name: "resource_nether"

regen-times:
  nether_gold_ore: 60
  nether_quartz_ore: 45
  ancient_debris: 900    # 15 minutes (very rare)

enable-cobble:
  nether_gold_ore: true
  nether_quartz_ore: true
  ancient_debris: true   # Use cobblestone for rare blocks

direct-to-inventory: true
```

```yaml
# blacklist.yml
breakable-blocks:
  - NETHER_GOLD_ORE
  - NETHER_QUARTZ_ORE
  - ANCIENT_DEBRIS
  - CRIMSON_STEM
  - WARPED_STEM
```

---

### Scenario 7: Training/Tutorial World
**Goal**: Very fast regeneration for practice

**Configuration:**
```yaml
# config.yml
world-name: "tutorial"

regen-times:
  # Everything regenerates super fast
  diamond_ore: 5
  iron_ore: 3
  coal_ore: 2
  oak_log: 3
  wheat: 5

enable-cobble:
  # Use cobblestone for visibility
  diamond_ore: true
  iron_ore: true
  coal_ore: true
  oak_log: true
  wheat: false

direct-to-inventory: true

messages:
  block-will-regen: "&aThis block will regenerate in &e{time} &aseconds! &7(Tutorial Mode)"
```

---

### Scenario 8: Event World
**Goal**: Medium-speed regeneration with custom messages

**Configuration:**
```yaml
# config.yml
world-name: "event"

regen-times:
  diamond_ore: 90
  gold_ore: 60
  iron_ore: 45

enable-cobble:
  diamond_ore: true
  gold_ore: true
  iron_ore: true

direct-to-inventory: true

messages:
  plugin-enabled: "&6[Event World] &eBlock Regen Active!"
  block-will-regen: "&6⚡ &eThis ore will respawn in &6{time}s &e⚡"
  no-permission: "&c✖ &7You can't break this block in the event world!"
```

---

### Scenario 9: Survival+ World
**Goal**: Only stone/cobblestone regenerates

**Configuration:**
```yaml
# config.yml
world-name: "survival_plus"

regen-times:
  stone: 20
  cobblestone: 15
  andesite: 20
  diorite: 20
  granite: 20

enable-cobble:
  stone: false          # Stone → Air → Stone
  cobblestone: false
  andesite: false
  diorite: false
  granite: false

direct-to-inventory: false  # Let items drop naturally
```

```yaml
# blacklist.yml
breakable-blocks:
  - STONE
  - COBBLESTONE
  - ANDESITE
  - DIORITE
  - GRANITE
```

---

### Scenario 10: Custom Messages (RP Server)
**Goal**: Roleplay-friendly messages

**Configuration:**
```yaml
# config.yml
messages:
  plugin-enabled: "&7⚔ &f[Kingdom Resources] &7The land's magic has awakened..."
  plugin-disabled: "&7⚔ &f[Kingdom Resources] &7The land's magic has faded..."
  block-regenerated: "&7✨ A resource has been restored by nature's magic"
  no-permission: "&c⚔ &7The kingdom protects this sacred ground!"
  block-will-regen: "&7✨ &fThe earth's magic will restore this resource in &e{time} &fmoments..."
  config-reloaded: "&a⚔ &f[Kingdom Resources] &7The magical essence has been renewed!"
```

---

## Advanced Customizations

### Add Custom Blocks

To add any block type:

1. **Check Material Name**: Find the exact name at https://hub.spigotmc.org/javadocs/bukkit/org/bukkit/Material.html

2. **Add to blacklist.yml**:
```yaml
breakable-blocks:
  - AMETHYST_CLUSTER
  - GLOWSTONE
  - ANCIENT_DEBRIS
```

3. **Add to config.yml**:
```yaml
regen-times:
  amethyst_cluster: 120
  glowstone: 60
  ancient_debris: 900

enable-cobble:
  amethyst_cluster: false
  glowstone: false
  ancient_debris: true
```

4. **Reload**: `/blockregen reload`

---

### Disable Direct Inventory for Specific Setup

If you want items to drop on the ground (for collection/sorting systems):

```yaml
direct-to-inventory: false
```

This works well with:
- Hopper collection systems
- Automatic farms
- Item sorting systems

---

### Multiple Worlds (Workaround)

The plugin supports one world at a time. For multiple worlds:

**Option 1**: Multiple Instances
- Create separate plugin instances with different configs
- Rename JAR files differently

**Option 2**: Use Primary World
- Set the most important world
- Use other protection plugins for additional worlds

---

### Performance Tuning

For servers with many players:

```yaml
# Increase regen times to reduce task count
regen-times:
  coal_ore: 120    # Instead of 30
  iron_ore: 180    # Instead of 45
  diamond_ore: 300 # Instead of 120
```

Fewer concurrent regenerations = Better performance

---

### Custom Drop Rates

The plugin uses vanilla Fortune calculations. To modify drop rates, you would need to edit the code in `BlockBreakListener.java` → `getOreDrop()` method.

Example modification:
```java
case DIAMOND_ORE:
case DEEPSLATE_DIAMOND_ORE:
    amount = (1 + random.nextInt(fortuneLevel + 1)) * 2; // Double drops
    return new ItemStack(Material.DIAMOND, amount);
```

---

## Testing Configurations

### Quick Test World

```yaml
world-name: "test"

regen-times:
  diamond_ore: 3    # 3 seconds for quick testing
  oak_log: 2
  wheat: 2

enable-cobble:
  diamond_ore: true
  oak_log: false
  wheat: false

direct-to-inventory: true
```

Test each block type, verify:
- ✅ Drops correct items
- ✅ Uses correct placeholder
- ✅ Regenerates in correct time
- ✅ Restores exact state

---

## Troubleshooting Checklist

**Blocks not regenerating:**
- [ ] Correct world name in config?
- [ ] Block in blacklist.yml?
- [ ] Check console for errors?
- [ ] Config reloaded after changes?

**Wrong drops:**
- [ ] Fortune enchantment working?
- [ ] Check getOreDrop() logic for that ore
- [ ] Inventory full? (check ground)

**Protection not working:**
- [ ] World name exact match? (case-sensitive)
- [ ] Block NOT in blacklist?
- [ ] Player has bypass permission?

**Performance issues:**
- [ ] Too many concurrent regens?
- [ ] Increase regen times
- [ ] Reduce active mining area

---

## Best Practices

1. **Test in Test World First**: Always test configs in a test world before production

2. **Balance Regen Times**: 
   - Rare ores: 5-10 minutes
   - Common ores: 1-3 minutes
   - Logs: 30-60 seconds
   - Crops: 15-30 seconds

3. **Use Appropriate Placeholders**:
   - Ores: Cobblestone (shows "mining in progress")
   - Logs: Air (cleaner look)
   - Crops: Air (necessary for farming)

4. **Direct to Inventory**: Usually enabled for better UX

5. **Custom Messages**: Match your server's theme/style

6. **Regular Backups**: Backup configs before major changes

7. **Monitor Performance**: Check TPS with many active regens

8. **Player Communication**: Announce regen times to players

---

## Complete Example: Public Resource Server

```yaml
# config.yml
world-name: "resources"

regen-times:
  # Tier 1 - Common (2 minutes)
  coal_ore: 120
  deepslate_coal_ore: 120
  copper_ore: 120
  deepslate_copper_ore: 120
  
  # Tier 2 - Uncommon (5 minutes)
  iron_ore: 300
  deepslate_iron_ore: 300
  lapis_ore: 300
  deepslate_lapis_ore: 300
  redstone_ore: 300
  deepslate_redstone_ore: 300
  
  # Tier 3 - Rare (10 minutes)
  gold_ore: 600
  deepslate_gold_ore: 600
  
  # Tier 4 - Very Rare (15 minutes)
  diamond_ore: 900
  deepslate_diamond_ore: 900
  emerald_ore: 900
  deepslate_emerald_ore: 900
  
  # Resources
  oak_log: 45
  spruce_log: 45
  birch_log: 45
  jungle_log: 60
  
  # Crops
  wheat: 30
  carrots: 30
  potatoes: 30

enable-cobble:
  # All ores use cobblestone
  coal_ore: true
  iron_ore: true
  gold_ore: true
  diamond_ore: true
  emerald_ore: true
  # ... (set true for all ores)
  
  # Logs and crops use air
  oak_log: false
  wheat: false
  # ... (set false for logs and crops)

direct-to-inventory: true

messages:
  plugin-enabled: "&a[Resources] &7Resource regeneration is now active!"
  plugin-disabled: "&c[Resources] &7Resource regeneration has been disabled!"
  block-regenerated: ""  # Silent regeneration
  no-permission: "&c⚠ &7This area is protected! Only resources can be mined."
  block-will-regen: "&7⏱ &fThis resource will regenerate in &e{time} &fseconds"
  config-reloaded: "&a[Resources] &7Configuration reloaded successfully!"
```

```yaml
# blacklist.yml
breakable-blocks:
  # All ores
  - COAL_ORE
  - DEEPSLATE_COAL_ORE
  - IRON_ORE
  - DEEPSLATE_IRON_ORE
  - GOLD_ORE
  - DEEPSLATE_GOLD_ORE
  - DIAMOND_ORE
  - DEEPSLATE_DIAMOND_ORE
  - EMERALD_ORE
  - DEEPSLATE_EMERALD_ORE
  - COPPER_ORE
  - DEEPSLATE_COPPER_ORE
  - LAPIS_ORE
  - DEEPSLATE_LAPIS_ORE
  - REDSTONE_ORE
  - DEEPSLATE_REDSTONE_ORE
  - NETHER_GOLD_ORE
  - NETHER_QUARTZ_ORE
  
  # All logs
  - OAK_LOG
  - SPRUCE_LOG
  - BIRCH_LOG
  - JUNGLE_LOG
  - ACACIA_LOG
  - DARK_OAK_LOG
  - MANGROVE_LOG
  - CHERRY_LOG
  - CRIMSON_STEM
  - WARPED_STEM
  
  # All crops
  - WHEAT
  - CARROTS
  - POTATOES
  - BEETROOTS
  - NETHER_WART
  - COCOA
```

This configuration creates a balanced public resource world where:
- Common ores regenerate quickly
- Rare ores take longer
- Trees and crops regenerate at reasonable rates
- Building is prevented (only resources in blacklist)
- Visual feedback with cobblestone placeholders
- User-friendly messages

