package com.yourname.otchlan;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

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
    private BukkitTask collectionTask;
    private BukkitTask countdownTask;
    private BukkitTask abyssCloseTask;
    private BukkitTask abyssCloseWarnTask;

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
        cancelTask(collectionTask);
        cancelTask(countdownTask);
        cancelTask(abyssCloseTask);
        cancelTask(abyssCloseWarnTask);
        getLogger().info("Otchłań plugin has been disabled!");
    }

    private void loadSettings() {
        collectionInterval = getConfig().getInt("collection-interval", 300);
        warningTime = getConfig().getInt("warning-time", 30);
        autoCleanup = getConfig().getBoolean("auto-cleanup", true);
        minAge = getConfig().getInt("settings.min-age", 0);
        abyssOpenTime = getConfig().getInt("settings.abyss-open-time", 60);

        excludedItems = new ArrayList<>();
        List<String> excludedItemNames = getConfig().getStringList("settings.excluded-items");
        for (String itemName : excludedItemNames) {
            try {
                excludedItems.add(Material.valueOf(itemName.toUpperCase()));
            } catch (IllegalArgumentException e) {
                getLogger().warning("Unknown material in excluded-items: " + itemName);
            }
        }
    }

    private void createAbyssInventory() {
        int size = getConfig().getInt("settings.max-items", 54);
        if (size % 9 != 0 || size < 9 || size > 54) {
            size = 54;
        }
        String title = configManager.getMessage("abyss-title");
        abyss = Bukkit.createInventory(null, size, title);
    }

    private void startCollectionTask() {
        cancelTask(collectionTask);
        collectionTask = new BukkitRunnable() {
            @Override
            public void run() {
                if (!warningActive && !abyssOpen) {
                    startCountdown();
                }
            }
        }.runTaskTimer(this, collectionInterval * 20L, collectionInterval * 20L);
    }

    private void startCountdown() {
        warningActive = true;
        cancelTask(countdownTask);

        broadcast(configManager.getMessage("separator"));
        announceCountdown(warningTime);

        countdownTask = new BukkitRunnable() {
            int remaining = warningTime - 1;

            @Override
            public void run() {
                if (remaining <= 0) {
                    collectItems();
                    warningActive = false;
                    cancel();
                    return;
                }

                if (shouldAnnounce(remaining)) {
                    announceCountdown(remaining);
                }
                remaining--;
            }
        }.runTaskTimer(this, 20L, 20L);
    }

    private boolean shouldAnnounce(int seconds) {
        if (seconds <= 10) {
            return true;
        }
        return seconds == 30 || seconds == 20;
    }

    private void announceCountdown(int seconds) {
        String key = seconds <= 10 ? "countdown-final" : "countdown";
        broadcast(configManager.getMessage(key).replace("{time}", String.valueOf(seconds)));
    }

    private void collectItems() {
        int itemsCollected = 0;
        int itemsLeft = 0;
        List<Item> itemsToRemove = new ArrayList<>();
        List<String> enabledWorlds = getConfig().getStringList("settings.enabled-worlds");

        for (World world : Bukkit.getWorlds()) {
            if (!enabledWorlds.isEmpty() && !enabledWorlds.contains(world.getName())) {
                continue;
            }
            for (Item item : world.getEntitiesByClass(Item.class)) {
                ItemStack itemStack = item.getItemStack();

                if (excludedItems.contains(itemStack.getType())) {
                    continue;
                }

                if (minAge > 0) {
                    int ageInSeconds = item.getTicksLived() / 20;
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

        broadcast(configManager.getMessage("separator"));
        broadcast(configManager.getMessage("items-collected").replace("{count}", String.valueOf(itemsCollected)));

        if (itemsLeft > 0) {
            broadcast(configManager.getMessage("abyss-full").replace("{count}", String.valueOf(itemsLeft)));
        }

        if (itemsCollected > 0) {
            openAbyssTemporarily();
        } else {
            broadcast(configManager.getMessage("separator"));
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
        broadcast(configManager.getMessage("abyss-cleaned"));
    }

    public void reloadPlugin() {
        cancelTask(countdownTask);
        cancelTask(abyssCloseTask);
        cancelTask(abyssCloseWarnTask);
        warningActive = false;
        abyssOpen = false;
        configManager.loadConfig();
        loadSettings();
        createAbyssInventory();
        startCollectionTask();
    }

    private void openAbyssTemporarily() {
        abyssOpen = true;
        cancelTask(abyssCloseTask);
        cancelTask(abyssCloseWarnTask);

        broadcast(configManager.getMessage("abyss-available").replace("{time}", String.valueOf(abyssOpenTime)));
        broadcast(configManager.getMessage("separator"));

        if (abyssOpenTime > 10) {
            abyssCloseWarnTask = new BukkitRunnable() {
                @Override
                public void run() {
                    if (!abyssOpen) {
                        return;
                    }
                    broadcast(configManager.getMessage("abyss-closing-soon").replace("{time}", "10"));
                }
            }.runTaskLater(this, (abyssOpenTime - 10) * 20L);
        }

        abyssCloseTask = new BukkitRunnable() {
            @Override
            public void run() {
                closeAbyss();
            }
        }.runTaskLater(this, abyssOpenTime * 20L);
    }

    private void closeAbyss() {
        abyssOpen = false;
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.getOpenInventory() != null
                    && player.getOpenInventory().getTopInventory().equals(abyss)) {
                player.closeInventory();
            }
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
        }
        broadcast(configManager.getMessage("abyss-closed"));
        broadcast(configManager.getMessage("separator"));
    }

    private void broadcast(String message) {
        Bukkit.broadcastMessage(message);
    }

    private void cancelTask(BukkitTask task) {
        if (task != null) {
            task.cancel();
        }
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
