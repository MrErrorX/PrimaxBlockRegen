package com.primaxstudios.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.logging.Level;

public class ConfigManager {
    private final JavaPlugin plugin;
    private FileConfiguration blacklistConfig = null;
    private File blacklistFile = null;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        saveDefaultConfig();
        loadBlacklistConfig();
    }

    public void saveDefaultConfig() {
        plugin.saveDefaultConfig();
    }

    public void reloadConfigs() {
        plugin.reloadConfig();
        reloadBlacklistConfig();
    }

    public FileConfiguration getConfig() {
        return plugin.getConfig();
    }

    // Blacklist config methods
    public void reloadBlacklistConfig() {
        if (blacklistFile == null) {
            blacklistFile = new File(plugin.getDataFolder(), "blacklist.yml");
        }
        blacklistConfig = YamlConfiguration.loadConfiguration(blacklistFile);

        InputStream defaultStream = plugin.getResource("blacklist.yml");
        if (defaultStream != null) {
            YamlConfiguration defaultConfig = YamlConfiguration.loadConfiguration(new InputStreamReader(defaultStream));
            blacklistConfig.setDefaults(defaultConfig);
        }
    }

    public FileConfiguration getBlacklistConfig() {
        if (blacklistConfig == null) {
            reloadBlacklistConfig();
        }
        return blacklistConfig;
    }

    public void saveBlacklistConfig() {
        if (blacklistConfig == null || blacklistFile == null) {
            return;
        }
        try {
            getBlacklistConfig().save(blacklistFile);
        } catch (IOException ex) {
            plugin.getLogger().log(Level.SEVERE, "Could not save config to " + blacklistFile, ex);
        }
    }

    public void loadBlacklistConfig() {
        blacklistFile = new File(plugin.getDataFolder(), "blacklist.yml");
        if (!blacklistFile.exists()) {
            plugin.saveResource("blacklist.yml", false);
        }
        reloadBlacklistConfig();
    }
}

