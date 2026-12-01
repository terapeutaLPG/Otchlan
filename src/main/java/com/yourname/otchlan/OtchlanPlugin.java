package com.yourname.otchlan;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Item;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class OtchlanPlugin extends JavaPlugin {

    private Inventory abyss;
    private int collectionInterval;
    private int warningTime;
    private boolean autoCleanup;
    private int minAge;
    private int abyssOpenTime;
    private List<Material> excludedItems;
    private ConfigManager configManager;
    private boolean warningActive = false;
    private boolean abyssOpen = false;
    private BukkitRunnable abyssCloseTask;

    @Override
    public void onEnable() {
        configManager = new ConfigManager(this);
        configManager.loadConfig();

        loadSettings();
        createAbyssInventory();

        getCommand("otchlan").setExecutor(new OtchlanCommand(this));

        startCollectionTask();

        getLogger().info("Otchłań plugin has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Otchłań plugin has been disabled!");
    }

    private void loadSettings() {
        collectionInterval = getConfig().getInt("collection-interval", 300); // 5 minutes
        warningTime = getConfig().getInt("warning-time", 10); // 10 seconds
        autoCleanup = getConfig().getBoolean("auto-cleanup", true);
        minAge = getConfig().getInt("settings.min-age", 0);
        abyssOpenTime = getConfig().getInt("settings.abyss-open-time", 30); // 30 seconds

        // Load excluded items
        excludedItems = new ArrayList<>();
        List<String> excludedItemNames = getConfig().getStringList("settings.excluded-items");
        for (String itemName : excludedItemNames) {
            try {
                Material material = Material.valueOf(itemName.toUpperCase());
                excludedItems.add(material);
            } catch (IllegalArgumentException e) {
                getLogger().warning("Unknown material in excluded-items: " + itemName);
            }
        }

        // Reload config values when called
        reloadConfig();
    }

    private void createAbyssInventory() {
        String title = configManager.getMessage("abyss-title");
        abyss = Bukkit.createInventory(null, 54, title);
    }

    private void startCollectionTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!warningActive) {
                    sendWarningAndCollect();
                }
            }
        }.runTaskTimer(this, collectionInterval * 20L, collectionInterval * 20L);
    }

    private void sendWarningAndCollect() {
        warningActive = true;

        String warningMessage = configManager.getMessage("collection-warning")
                .replace("{time}", String.valueOf(warningTime));
        Bukkit.broadcastMessage(ChatColor.RED + warningMessage);

        new BukkitRunnable() {
            @Override
            public void run() {
                collectItems();
                warningActive = false;
            }
        }.runTaskLater(this, warningTime * 20L);
    }

    private void collectItems() {
        int itemsCollected = 0;
        int itemsLeft = 0;
        List<Item> itemsToRemove = new ArrayList<>();
        List<String> enabledWorlds = getConfig().getStringList("settings.enabled-worlds");

        for (World world : Bukkit.getWorlds()) {
            // Skip world if enabled-worlds is specified and this world is not in the list
            if (!enabledWorlds.isEmpty() && !enabledWorlds.contains(world.getName())) {
                continue;
            }
            for (Item item : world.getEntitiesByClass(Item.class)) {
                ItemStack itemStack = item.getItemStack();

                // Check if item type is excluded
                if (excludedItems.contains(itemStack.getType())) {
                    continue;
                }

                // Check if item is old enough (using ticksLived instead of getSpawnTime)
                if (minAge > 0) {
                    int ticksLived = item.getTicksLived();
                    int ageInSeconds = ticksLived / 20; // 20 ticks = 1 second
                    if (ageInSeconds < minAge) {
                        continue;
                    }
                }

                if (abyss.firstEmpty() != -1) {
                    abyss.addItem(itemStack);
                    itemsToRemove.add(item);
                    itemsCollected++;
                } else {
                    itemsLeft++;
                }
            }
        }

        for (Item item : itemsToRemove) {
            item.remove();
        }

        String collectionMessage = configManager.getMessage("items-collected")
                .replace("{count}", String.valueOf(itemsCollected));
        Bukkit.broadcastMessage(ChatColor.GREEN + collectionMessage);

        if (itemsLeft > 0) {
            String abyssFullMessage = configManager.getMessage("abyss-full")
                    .replace("{count}", String.valueOf(itemsLeft));
            Bukkit.broadcastMessage(ChatColor.YELLOW + abyssFullMessage);
        }

        // Open abyss for limited time if items were collected
        if (itemsCollected > 0) {
            openAbyssTemporarily();
        }

        if (autoCleanup && isEmpty()) {
            cleanupAbyss();
        }
    }

    private boolean isEmpty() {
        for (ItemStack item : abyss.getContents()) {
            if (item != null) {
                return false;
            }
        }
        return true;
    }

    private void cleanupAbyss() {
        abyss.clear();
        String cleanupMessage = configManager.getMessage("abyss-cleaned");
        Bukkit.broadcastMessage(ChatColor.YELLOW + cleanupMessage);
    }

    public void reloadPlugin() {
        configManager.loadConfig();
        loadSettings();
        createAbyssInventory();
    }

    private void openAbyssTemporarily() {
        abyssOpen = true;

        // Cancel previous close task if exists
        if (abyssCloseTask != null && !abyssCloseTask.isCancelled()) {
            abyssCloseTask.cancel();
        }

        String abyssOpenMessage = configManager.getMessage("abyss-available")
                .replace("{time}", String.valueOf(abyssOpenTime));
        Bukkit.broadcastMessage(ChatColor.GREEN + abyssOpenMessage);

        // Schedule automatic closing
        abyssCloseTask = new BukkitRunnable() {
            @Override
            public void run() {
                closeAbyss();
            }
        };
        abyssCloseTask.runTaskLater(this, abyssOpenTime * 20L);
    }

    private void closeAbyss() {
        abyssOpen = false;
        String abyssClosedMessage = configManager.getMessage("abyss-closed");
        Bukkit.broadcastMessage(ChatColor.YELLOW + abyssClosedMessage);
    }

    public boolean isAbyssOpen() {
        return abyssOpen;
    }

    public Inventory getAbyss() {
        return abyss;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
}
