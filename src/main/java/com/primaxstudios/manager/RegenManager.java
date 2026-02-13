package com.primaxstudios.manager;

import com.primaxstudios.model.BlockRegenData;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class RegenManager {
    private final JavaPlugin plugin;
    private final FileConfiguration config;
    private final Map<Location, Integer> activeRegens;

    public RegenManager(JavaPlugin plugin, FileConfiguration config) {
        this.plugin = plugin;
        this.config = config;
        this.activeRegens = new HashMap<>();
    }

    public void scheduleRegen(BlockRegenData data) {
        Location loc = data.getLocation();

        // Check if this location is already scheduled
        if (activeRegens.containsKey(loc)) {
            return;
        }

        // Set placeholder block (cobblestone or air)
        Block block = loc.getBlock();
        if (data.isUseCobblestone()) {
            block.setType(Material.COBBLESTONE);
        } else {
            block.setType(Material.AIR);
        }

        // Schedule regeneration
        long tickDelay = data.getRegenTime() * 20L; // Convert seconds to ticks
        int taskId = Bukkit.getScheduler().runTaskLater(plugin, () -> {
            regenerateBlock(data);
            activeRegens.remove(loc);
        }, tickDelay).getTaskId();

        activeRegens.put(loc, taskId);
    }

    private void regenerateBlock(BlockRegenData data) {
        Block block = data.getLocation().getBlock();

        // Restore the original block
        block.setType(data.getOriginalMaterial());
        block.setBlockData(data.getOriginalBlockData());

        // Optional: Send message if configured
        String message = config.getString("messages.block-regenerated", "");
        if (!message.isEmpty()) {
            message = ChatColor.translateAlternateColorCodes('&', message);
            message = message.replace("{location}",
                String.format("X: %d, Y: %d, Z: %d",
                    data.getLocation().getBlockX(),
                    data.getLocation().getBlockY(),
                    data.getLocation().getBlockZ()));
            // Log to console instead of messaging players
            plugin.getLogger().info(ChatColor.stripColor(message));
        }
    }

    public boolean isRegenerating(Location location) {
        return activeRegens.containsKey(location);
    }

    public void cancelAll() {
        for (int taskId : activeRegens.values()) {
            Bukkit.getScheduler().cancelTask(taskId);
        }
        activeRegens.clear();
    }

    public int getActiveRegensCount() {
        return activeRegens.size();
    }
}


