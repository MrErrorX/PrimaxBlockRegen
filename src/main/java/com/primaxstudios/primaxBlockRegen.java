package com.primaxstudios;

import com.primaxstudios.command.BlockRegenCommand;
import com.primaxstudios.config.ConfigManager;
import com.primaxstudios.listener.BlockBreakListener;
import com.primaxstudios.manager.RegenManager;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class primaxBlockRegen extends JavaPlugin {

    private ConfigManager configManager;
    private RegenManager regenManager;

    @Override
    public void onEnable() {
        // Initialize configuration manager
        configManager = new ConfigManager(this);

        // Initialize regeneration manager
        regenManager = new RegenManager(this, configManager.getConfig());

        // Register event listener
        getServer().getPluginManager().registerEvents(
            new BlockBreakListener(configManager, regenManager), this
        );

        // Register command
        BlockRegenCommand commandHandler = new BlockRegenCommand(configManager);
        getCommand("blockregen").setExecutor(commandHandler);
        getCommand("blockregen").setTabCompleter(commandHandler);

        // Send startup message
        String message = configManager.getConfig().getString("messages.plugin-enabled",
            "&a[PrimaxBlockRegen] &7Plugin has been enabled!");
        getLogger().info(ChatColor.stripColor(ChatColor.translateAlternateColorCodes('&', message)));
    }

    @Override
    public void onDisable() {
        // Cancel all active regeneration tasks
        if (regenManager != null) {
            regenManager.cancelAll();
        }

        // Send shutdown message
        String message = configManager.getConfig().getString("messages.plugin-disabled",
            "&c[PrimaxBlockRegen] &7Plugin has been disabled!");
        getLogger().info(ChatColor.stripColor(ChatColor.translateAlternateColorCodes('&', message)));
    }
}
