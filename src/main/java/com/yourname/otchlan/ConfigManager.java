package com.yourname.otchlan;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ConfigManager {

    private final OtchlanPlugin plugin;
    private FileConfiguration messagesConfig;
    private File messagesFile;
    private Map<String, String> messages;

    public ConfigManager(OtchlanPlugin plugin) {
        this.plugin = plugin;
        this.messages = new HashMap<>();
    }

    public void loadConfig() {
        plugin.saveDefaultConfig();
        loadMessages();
    }

    private void loadMessages() {
        createMessagesFile();
        messagesConfig = YamlConfiguration.loadConfiguration(messagesFile);

        // Load default messages
        messages.put("abyss-title", messagesConfig.getString("messages.abyss-title", "§8Otchłań"));
        messages.put("collection-warning", messagesConfig.getString("messages.collection-warning",
                "§cUWAGA! Za {time} sekund wszystkie przedmioty zostaną pochłonięte przez otchłań!"));
        messages.put("items-collected", messagesConfig.getString("messages.items-collected",
                "§aOtchłań pochłonęła {count} przedmiotów!"));
        messages.put("abyss-opened", messagesConfig.getString("messages.abyss-opened",
                "§aOtwarto otchłań!"));
        messages.put("abyss-cleaned", messagesConfig.getString("messages.abyss-cleaned",
                "§eOtchłań została automatycznie wyczyszczona."));
        messages.put("abyss-full", messagesConfig.getString("messages.abyss-full",
                "§cOtchłań jest pełna! {count} przedmiotów pozostało na ziemi."));
        messages.put("abyss-available", messagesConfig.getString("messages.abyss-available",
                "§aOtchłań jest teraz dostępna przez {time} sekund! Użyj /otchlan aby ją otworzyć."));
        messages.put("abyss-closed", messagesConfig.getString("messages.abyss-closed",
                "§cOtchłań została zamknięta. Spróbuj ponownie po następnym zbieraniu przedmiotów."));
        messages.put("abyss-not-available", messagesConfig.getString("messages.abyss-not-available",
                "§cOtchłań nie jest obecnie dostępna. Będzie dostępna po następnym zbieraniu przedmiotów."));
        messages.put("players-only", messagesConfig.getString("messages.players-only",
                "Ta komenda może być użyta tylko przez graczy!"));
        messages.put("config-reloaded", messagesConfig.getString("messages.config-reloaded",
                "Konfiguracja została przeładowana!"));
        messages.put("no-permission", messagesConfig.getString("messages.no-permission",
                "§cNie masz uprawnień do użycia tej komendy!"));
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
}
