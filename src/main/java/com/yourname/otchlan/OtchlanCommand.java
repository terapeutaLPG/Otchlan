package com.yourname.otchlan;

import org.bukkit.Sound;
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
            sender.sendMessage(plugin.getConfigManager().getMessage("players-only"));
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            if (!player.hasPermission("otchlan.use")) {
                player.sendMessage(plugin.getConfigManager().getMessage("no-permission"));
                return true;
            }

            if (!plugin.isAbyssOpen()) {
                player.sendMessage(plugin.getConfigManager().getMessage("abyss-not-available"));
                player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                return true;
            }

            player.openInventory(plugin.getAbyss());
            player.sendMessage(plugin.getConfigManager().getMessage("abyss-opened"));
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (!player.hasPermission("otchlan.admin")) {
                player.sendMessage(plugin.getConfigManager().getMessage("no-permission"));
                return true;
            }
            plugin.reloadPlugin();
            player.sendMessage(plugin.getConfigManager().getMessage("config-reloaded"));
            return true;
        }

        return false;
    }
}
