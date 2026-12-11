
package id.kingdomvortex.vortextools;

import id.kingdomvortex.vortextools.ability.AbilityManager;
import id.kingdomvortex.vortextools.command.VortexCommand;
import id.kingdomvortex.vortextools.database.DatabaseManager;
import id.kingdomvortex.vortextools.gui.GUIManager;
import id.kingdomvortex.vortextools.gui.GUIListener;
import id.kingdomvortex.vortextools.level.LevelManager;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.listener.AbilityListener;
import id.kingdomvortex.vortextools.listener.MiningListener;
import id.kingdomvortex.vortextools.listener.ToolRestrictionListener;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.sql.SQLException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class VortexTools extends JavaPlugin implements Listener {

    private DatabaseManager databaseManager;
    private LevelManager levelManager;
    private GUIManager guiManager;
    private AbilityManager abilityManager;

    private final Map<UUID, PlayerData> playerData =
            new ConcurrentHashMap<>();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        saveResource("messages.yml", false);

        databaseManager = new DatabaseManager(this);

        try {
            databaseManager.connect();
        } catch (SQLException exception) {
            getLogger().severe("SQLite error: "
                    + exception.getMessage());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        levelManager = new LevelManager(this);
        guiManager = new GUIManager(this);
        abilityManager = new AbilityManager();

        getServer().getPluginManager().registerEvents(this, this);

        getServer().getPluginManager().registerEvents(
                new MiningListener(this), this);

        getServer().getPluginManager().registerEvents(
                new ToolRestrictionListener(this), this);

        getServer().getPluginManager().registerEvents(
                new GUIListener(this, guiManager), this);

        getServer().getPluginManager().registerEvents(
                new AbilityListener(this), this);

        if (getCommand("vtools") != null) {
            getCommand("vtools").setExecutor(
                    new VortexCommand(this));
        }

        startManaRegeneration();
        startHudTask();

        for (Player player : getServer().getOnlinePlayers()) {
            loadPlayer(player);
        }

        getLogger().info("VortexTools 1.0.0 enabled.");
        getLogger().info("Registered "
                + abilityManager.getAbilityCount()
                + " abilities.");
    }

    @Override
    public void onDisable() {
        for (PlayerData data : playerData.values()) {
            savePlayer(data);
        }

        if (databaseManager != null) {
            databaseManager.close();
        }

        getLogger().info("VortexTools disabled.");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        loadPlayer(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        PlayerData data = playerData.remove(
                event.getPlayer().getUniqueId());

        if (data != null) {
            savePlayer(data);
        }
    }

    public void loadPlayer(Player player) {
        try {
            PlayerData data = databaseManager.loadPlayer(
                    player.getUniqueId(), player.getName());

            int maxMana = Tier.fromLevel(
                    data.getLevel()).getMaxMana();

            data.setMana(Math.min(data.getMana(), maxMana));

            playerData.put(player.getUniqueId(), data);

        } catch (SQLException exception) {
            getLogger().severe("Could not load "
                    + player.getName() + ": "
                    + exception.getMessage());
        }
    }

    public PlayerData getPlayerData(UUID uuid) {
        return playerData.get(uuid);
    }

    public LevelManager getLevelManager() {
        return levelManager;
    }

    public GUIManager getGUIManager() {
        return guiManager;
    }

    public AbilityManager getAbilityManager() {
        return abilityManager;
    }

    public void savePlayer(PlayerData data) {
        if (databaseManager == null) return;

        try {
            databaseManager.savePlayer(data);
        } catch (SQLException exception) {
            getLogger().severe("Could not save "
                    + data.getPlayerName() + ": "
                    + exception.getMessage());
        }
    }

    public String getMessage(String path) {
        var messages = getMessagesConfig();

        String prefix = messages.getString("prefix", "");
        String message = messages.getString(
                path, "&cMissing message: " + path);

        return colorize(prefix + message);
    }

    public org.bukkit.configuration.file.FileConfiguration
    getMessagesConfig() {
        return org.bukkit.configuration.file.YamlConfiguration
                .loadConfiguration(
                        new java.io.File(
                                getDataFolder(), "messages.yml"));
    }

    public static String colorize(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    private void startHudTask() {
        getServer().getScheduler().runTaskTimer(
                this,
                () -> {
                    for (Player player : getServer().getOnlinePlayers()) {
                        PlayerData data = getPlayerData(
                                player.getUniqueId());

                        if (data == null) continue;

                        Tier tier = Tier.fromLevel(data.getLevel());

                        int maxMana = tier.getMaxMana();
                        int mana = Math.min(
                                data.getMana(), maxMana);

                        String hud = "§8[ §b"
                                + tier.getDisplayName()
                                + " §8] "
                                + "§8[ §fLVL "
                                + data.getLevel()
                                + " §8] "
                                + "§8[ §bMANA "
                                + mana + "§7/"
                                + maxMana
                                + " §8]";

                        player.sendActionBar(
                                net.kyori.adventure.text.Component
                                        .text(hud));
                    }
                },
                20L,
                20L
        );
    }

    private void startManaRegeneration() {
        int amount = getConfig().getInt(
                "mana.regeneration", 5);

        int interval = getConfig().getInt(
                "mana.regeneration-interval-seconds", 5);

        getServer().getScheduler().runTaskTimer(
                this,
                () -> {
                    for (Player player : getServer().getOnlinePlayers()) {
                        PlayerData data = getPlayerData(
                                player.getUniqueId());

                        if (data == null) continue;

                        int max = Tier.fromLevel(
                                data.getLevel()).getMaxMana();

                        if (data.getMana() < max) {
                            data.setMana(Math.min(
                                    max, data.getMana() + amount));
                        }
                    }
                },
                interval * 20L,
                interval * 20L
        );
    }
}
