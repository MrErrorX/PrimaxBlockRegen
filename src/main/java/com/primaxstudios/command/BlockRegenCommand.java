package com.primaxstudios.command;

import com.primaxstudios.config.ConfigManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BlockRegenCommand implements CommandExecutor, TabCompleter {
    private final ConfigManager configManager;

    public BlockRegenCommand(ConfigManager configManager) {
        this.configManager = configManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "reload":
                if (!sender.hasPermission("primaxblockregen.reload")) {
                    sender.sendMessage(ChatColor.RED + "You don't have permission to use this command!");
                    return true;
                }
                configManager.reloadConfigs();
                String message = configManager.getConfig().getString("messages.config-reloaded",
                    "&a[PrimaxBlockRegen] &7Configuration reloaded!");
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
                return true;

            case "help":
                sendHelp(sender);
                return true;

            default:
                sender.sendMessage(ChatColor.RED + "Unknown subcommand. Use /blockregen help");
                return true;
        }
    }

    private void sendHelp(CommandSender sender) {
        sender.sendMessage(ChatColor.GOLD + "========== PrimaxBlockRegen ==========");
        sender.sendMessage(ChatColor.YELLOW + "/blockregen reload " + ChatColor.GRAY + "- Reload configuration files");
        sender.sendMessage(ChatColor.YELLOW + "/blockregen help " + ChatColor.GRAY + "- Show this help message");
        sender.sendMessage(ChatColor.GOLD + "====================================");
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            completions.addAll(Arrays.asList("reload", "help"));
        }

        return completions;
    }
}

