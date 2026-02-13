package com.primaxstudios.listener;

import com.primaxstudios.config.ConfigManager;
import com.primaxstudios.manager.RegenManager;
import com.primaxstudios.model.BlockRegenData;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
import org.bukkit.block.data.BlockData;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

import java.util.*;

public class BlockBreakListener implements Listener {
    private final ConfigManager configManager;
    private final RegenManager regenManager;
    private final Set<Material> ores;
    private final Set<Material> logs;
    private final Set<Material> crops;

    public BlockBreakListener(ConfigManager configManager, RegenManager regenManager) {
        this.configManager = configManager;
        this.regenManager = regenManager;

        // Initialize material sets
        this.ores = new HashSet<>(Arrays.asList(
            Material.COAL_ORE, Material.DEEPSLATE_COAL_ORE,
            Material.IRON_ORE, Material.DEEPSLATE_IRON_ORE,
            Material.GOLD_ORE, Material.DEEPSLATE_GOLD_ORE,
            Material.DIAMOND_ORE, Material.DEEPSLATE_DIAMOND_ORE,
            Material.EMERALD_ORE, Material.DEEPSLATE_EMERALD_ORE,
            Material.LAPIS_ORE, Material.DEEPSLATE_LAPIS_ORE,
            Material.REDSTONE_ORE, Material.DEEPSLATE_REDSTONE_ORE,
            Material.COPPER_ORE, Material.DEEPSLATE_COPPER_ORE,
            Material.NETHER_GOLD_ORE, Material.NETHER_QUARTZ_ORE
        ));

        this.logs = new HashSet<>(Arrays.asList(
            Material.OAK_LOG, Material.SPRUCE_LOG, Material.BIRCH_LOG,
            Material.JUNGLE_LOG, Material.ACACIA_LOG, Material.DARK_OAK_LOG,
            Material.MANGROVE_LOG, Material.CHERRY_LOG,
            Material.CRIMSON_STEM, Material.WARPED_STEM
        ));

        this.crops = new HashSet<>(Arrays.asList(
            Material.WHEAT, Material.CARROTS, Material.POTATOES,
            Material.BEETROOTS, Material.NETHER_WART, Material.COCOA
        ));
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBlockBreak(BlockBreakEvent event) {
        if (event.isCancelled()) {
            return;
        }

        Player player = event.getPlayer();
        Block block = event.getBlock();
        Location location = block.getLocation();
        Material blockType = block.getType();

        // Get the protected world name from config
        String protectedWorld = configManager.getConfig().getString("world-name", "spawn");

        // Check if the block is in the protected world
        if (!location.getWorld().getName().equalsIgnoreCase(protectedWorld)) {
            return; // Not in protected world, allow normal breaking
        }

        // Get breakable blocks from blacklist
        List<String> breakableBlocks = configManager.getBlacklistConfig().getStringList("breakable-blocks");
        Set<Material> breakableSet = new HashSet<>();
        for (String materialName : breakableBlocks) {
            try {
                breakableSet.add(Material.valueOf(materialName));
            } catch (IllegalArgumentException e) {
                // Invalid material name in config
            }
        }

        // Check if the block can be broken
        if (!breakableSet.contains(blockType)) {
            // Block is not in the breakable list, cancel the event
            event.setCancelled(true);
            String message = configManager.getConfig().getString("messages.no-permission", "&cYou don't have permission to break blocks here!");
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
            return;
        }

        // Check if crops are fully grown
        if (crops.contains(blockType)) {
            BlockData blockData = block.getBlockData();
            if (blockData instanceof Ageable) {
                Ageable ageable = (Ageable) blockData;
                if (ageable.getAge() < ageable.getMaximumAge()) {
                    // Crop not fully grown, don't process regeneration
                    return;
                }
            }
        }

        // Cancel default drops
        event.setDropItems(false);

        // Handle the block breaking with regeneration
        handleBlockRegen(event, player, block, blockType);
    }

    private void handleBlockRegen(BlockBreakEvent event, Player player, Block block, Material blockType) {
        FileConfiguration config = configManager.getConfig();
        Location location = block.getLocation();
        BlockData originalBlockData = block.getBlockData().clone();

        // Get material key (lowercase with underscores)
        String materialKey = blockType.name().toLowerCase();

        // Get regen time from config
        int regenTime = config.getInt("regen-times." + materialKey, 30);

        // Get cobblestone setting
        boolean useCobble = config.getBoolean("enable-cobble." + materialKey, false);

        // Get drops and add to inventory if configured
        Collection<ItemStack> drops = getDrops(block, player.getInventory().getItemInMainHand(), player);

        boolean directToInventory = config.getBoolean("direct-to-inventory", true);

        if (directToInventory) {
            // Add items directly to player's inventory
            for (ItemStack drop : drops) {
                HashMap<Integer, ItemStack> leftover = player.getInventory().addItem(drop);
                // Drop items that don't fit
                for (ItemStack leftoverItem : leftover.values()) {
                    player.getWorld().dropItemNaturally(location, leftoverItem);
                }
            }
        } else {
            // Drop items naturally
            for (ItemStack drop : drops) {
                player.getWorld().dropItemNaturally(location, drop);
            }
        }

        // Give XP
        if (player.getGameMode() != GameMode.CREATIVE) {
            event.setExpToDrop(getExpDropped(blockType));
        }

        // Schedule regeneration
        BlockRegenData regenData = new BlockRegenData(location, blockType, originalBlockData, regenTime, useCobble);
        regenManager.scheduleRegen(regenData);

        // Send notification message
        String message = config.getString("messages.block-will-regen", "");
        if (!message.isEmpty()) {
            message = ChatColor.translateAlternateColorCodes('&', message);
            message = message.replace("{time}", String.valueOf(regenTime));
            player.sendMessage(message);
        }
    }

    private Collection<ItemStack> getDrops(Block block, ItemStack tool, Player player) {
        Collection<ItemStack> drops = new ArrayList<>();
        Material blockType = block.getType();

        // Handle ores - drop the smelted version
        if (ores.contains(blockType)) {
            ItemStack drop = getOreDrop(blockType, tool);
            if (drop != null) {
                drops.add(drop);
            }
        } else {
            // For logs and crops, use natural drops
            drops = block.getDrops(tool, player);
        }

        return drops;
    }

    private ItemStack getOreDrop(Material ore, ItemStack tool) {
        int fortuneLevel = tool.getEnchantmentLevel(Enchantment.LOOT_BONUS_BLOCKS);
        int amount;

        // Calculate fortune bonus
        if (fortuneLevel > 0) {
            Random random = new Random();
            switch (ore) {
                case COAL_ORE:
                case DEEPSLATE_COAL_ORE:
                    amount = 1 + random.nextInt(fortuneLevel + 1);
                    return new ItemStack(Material.COAL, amount);
                case IRON_ORE:
                case DEEPSLATE_IRON_ORE:
                    return new ItemStack(Material.RAW_IRON, 1);
                case GOLD_ORE:
                case DEEPSLATE_GOLD_ORE:
                    return new ItemStack(Material.RAW_GOLD, 1);
                case DIAMOND_ORE:
                case DEEPSLATE_DIAMOND_ORE:
                    amount = 1 + random.nextInt(fortuneLevel + 1);
                    return new ItemStack(Material.DIAMOND, amount);
                case EMERALD_ORE:
                case DEEPSLATE_EMERALD_ORE:
                    amount = 1 + random.nextInt(fortuneLevel + 1);
                    return new ItemStack(Material.EMERALD, amount);
                case LAPIS_ORE:
                case DEEPSLATE_LAPIS_ORE:
                    amount = (4 + random.nextInt(5)) * (1 + fortuneLevel);
                    return new ItemStack(Material.LAPIS_LAZULI, amount);
                case REDSTONE_ORE:
                case DEEPSLATE_REDSTONE_ORE:
                    amount = (4 + random.nextInt(2)) * (1 + fortuneLevel);
                    return new ItemStack(Material.REDSTONE, amount);
                case COPPER_ORE:
                case DEEPSLATE_COPPER_ORE:
                    amount = (2 + random.nextInt(4)) * (1 + fortuneLevel);
                    return new ItemStack(Material.RAW_COPPER, amount);
                case NETHER_GOLD_ORE:
                    amount = (2 + random.nextInt(4)) * (1 + fortuneLevel);
                    return new ItemStack(Material.GOLD_NUGGET, amount);
                case NETHER_QUARTZ_ORE:
                    amount = 1 + random.nextInt(fortuneLevel + 1);
                    return new ItemStack(Material.QUARTZ, amount);
            }
        } else {
            // No fortune
            switch (ore) {
                case COAL_ORE:
                case DEEPSLATE_COAL_ORE:
                    return new ItemStack(Material.COAL, 1);
                case IRON_ORE:
                case DEEPSLATE_IRON_ORE:
                    return new ItemStack(Material.RAW_IRON, 1);
                case GOLD_ORE:
                case DEEPSLATE_GOLD_ORE:
                    return new ItemStack(Material.RAW_GOLD, 1);
                case DIAMOND_ORE:
                case DEEPSLATE_DIAMOND_ORE:
                    return new ItemStack(Material.DIAMOND, 1);
                case EMERALD_ORE:
                case DEEPSLATE_EMERALD_ORE:
                    return new ItemStack(Material.EMERALD, 1);
                case LAPIS_ORE:
                case DEEPSLATE_LAPIS_ORE:
                    return new ItemStack(Material.LAPIS_LAZULI, 4 + new Random().nextInt(5));
                case REDSTONE_ORE:
                case DEEPSLATE_REDSTONE_ORE:
                    return new ItemStack(Material.REDSTONE, 4 + new Random().nextInt(2));
                case COPPER_ORE:
                case DEEPSLATE_COPPER_ORE:
                    return new ItemStack(Material.RAW_COPPER, 2 + new Random().nextInt(4));
                case NETHER_GOLD_ORE:
                    return new ItemStack(Material.GOLD_NUGGET, 2 + new Random().nextInt(4));
                case NETHER_QUARTZ_ORE:
                    return new ItemStack(Material.QUARTZ, 1);
            }
        }

        return null;
    }

    private int getExpDropped(Material material) {
        Random random = new Random();
        switch (material) {
            case COAL_ORE:
            case DEEPSLATE_COAL_ORE:
                return random.nextInt(3);
            case IRON_ORE:
            case DEEPSLATE_IRON_ORE:
            case GOLD_ORE:
            case DEEPSLATE_GOLD_ORE:
            case COPPER_ORE:
            case DEEPSLATE_COPPER_ORE:
                return random.nextInt(5);
            case DIAMOND_ORE:
            case DEEPSLATE_DIAMOND_ORE:
            case EMERALD_ORE:
            case DEEPSLATE_EMERALD_ORE:
                return 3 + random.nextInt(5);
            case LAPIS_ORE:
            case DEEPSLATE_LAPIS_ORE:
                return 2 + random.nextInt(5);
            case REDSTONE_ORE:
            case DEEPSLATE_REDSTONE_ORE:
                return 1 + random.nextInt(5);
            case NETHER_GOLD_ORE:
            case NETHER_QUARTZ_ORE:
                return random.nextInt(4);
            default:
                return 0;
        }
    }
}


