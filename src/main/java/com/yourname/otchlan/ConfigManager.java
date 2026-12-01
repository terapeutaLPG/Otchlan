package com.yourname.otchlan;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class ConfigManager {

    private final OtchlanPlugin plugin;
    private FileConfiguration messagesConfig;
    private File messagesFile;
    private Map<String, String> messages;
    private String prefix;

    public ConfigManager(OtchlanPlugin plugin) {
        this.plugin = plugin;
        this.messages = new HashMap<>();
    }

    public void loadConfig() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        loadMessages();
    }

    private void loadMessages() {
        createMessagesFile();
        messagesConfig = YamlConfiguration.loadConfiguration(messagesFile);
        messages.clear();

        prefix = color(messagesConfig.getString("messages.prefix", "§8[§e§lOtchłań§8]§r "));

        put("separator", "§8§m────────────────────────────");
        put("abyss-title", "§e✦ §aOtchłań");
        put("countdown", "{prefix}§aZa §b§l{time}§a sekund otchłań pochłonie przedmioty!");
        put("countdown-final", "{prefix}§e§l{time}§a...");
        put("items-collected", "{prefix}§aPochłonięto §b§l{count}§a przedmiotów!");
        put("abyss-opened", "{prefix}§aOtworzono otchłań.");
        put("abyss-cleaned", "{prefix}§7Otchłań została wyczyszczona.");
        put("abyss-full", "{prefix}§cOtchłań jest pełna! §b{count}§c przedmiotów pozostało na ziemi.");
        put("abyss-available", "{prefix}§a§lOtchłań jest otwarta przez §b{time}§a sekund! §7Użyj §e/otchlan");
        put("abyss-closing-soon", "{prefix}§eOtchłań zamknie się za §b§l{time}§e sek.");
        put("abyss-closed", "{prefix}§cOtchłań została zamknięta. §7Poczekaj na następne zbieranie.");
        put("abyss-not-available", "{prefix}§cOtchłań jest obecnie zamknięta. §7Pojawi się po następnym zbieraniu.");
        put("players-only", "{prefix}§cTa komenda jest tylko dla graczy!");
        put("config-reloaded", "{prefix}§aKonfiguracja przeładowana!");
        put("no-permission", "{prefix}§cBrak uprawnień!");
    }

    private void put(String key, String defaultValue) {
        String raw = messagesConfig.getString("messages." + key, defaultValue);
        messages.put(key, color(raw).replace("{prefix}", prefix));
    }

    private String color(String text) {
        return ChatColor.translateAlternateColorCodes('&', text == null ? "" : text);
    }

    private void createMessagesFile() {
        messagesFile = new File(plugin.getDataFolder(), "messages.yml");
        if (!messagesFile.exists()) {
            messagesFile.getParentFile().mkdirs();
            plugin.saveResource("messages.yml", false);
        }
    }

    public String getMessage(String key) {
        return messages.getOrDefault(key, "Message not found: " + key);
    }

    public String getPrefix() {
        return prefix;
    }
}
