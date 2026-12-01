package com.yourname.otchlan;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class OtchlanCommand implements CommandExecutor {

    private final OtchlanPlugin plugin;

    public OtchlanCommand(OtchlanPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + plugin.getConfigManager().getMessage("players-only"));
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            if (!player.hasPermission("otchlan.use")) {
                player.sendMessage(ChatColor.RED + plugin.getConfigManager().getMessage("no-permission"));
                return true;
            }

            // Check if abyss is available
            if (!plugin.isAbyssOpen()) {
                player.sendMessage(ChatColor.RED + plugin.getConfigManager().getMessage("abyss-not-available"));
                return true;
            }

            player.openInventory(plugin.getAbyss());
            String openMessage = plugin.getConfigManager().getMessage("abyss-opened");
            player.sendMessage(ChatColor.GREEN + openMessage);
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (!player.hasPermission("otchlan.admin")) {
                player.sendMessage(ChatColor.RED + plugin.getConfigManager().getMessage("no-permission"));
                return true;
            }
            plugin.reloadPlugin();
            String reloadMessage = plugin.getConfigManager().getMessage("config-reloaded");
            player.sendMessage(ChatColor.GREEN + reloadMessage);
            return true;
        }

        return false;
    }
}
