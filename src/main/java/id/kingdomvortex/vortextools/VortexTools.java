
package id.kingdomvortex.vortextools;

import id.kingdomvortex.vortextools.command.VortexCommand;
import id.kingdomvortex.vortextools.database.DatabaseManager;
import id.kingdomvortex.vortextools.level.LevelManager;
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
            getLogger().severe(
                    "Could not connect to SQLite database: "
                            + exception.getMessage()
            );
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        levelManager = new LevelManager(this);

        getServer().getPluginManager().registerEvents(this, this);
        getServer().getPluginManager().registerEvents(
                new MiningListener(this), this);
        getServer().getPluginManager().registerEvents(
                new ToolRestrictionListener(this), this);

        if (getCommand("vtools") != null) {
            getCommand("vtools").setExecutor(
                    new VortexCommand(this));
        }

        startManaRegeneration();

        for (Player player : getServer().getOnlinePlayers()) {
            loadPlayer(player);
        }

        getLogger().info("VortexTools 1.0.0 has been enabled!");
    }

    @Override
    public void onDisable() {
        for (PlayerData data : playerData.values()) {
            try {
                databaseManager.savePlayer(data);
            } catch (SQLException exception) {
                getLogger().severe(
                        "Could not save " + data.getPlayerName()
                );
            }
        }

        if (databaseManager != null) {
            databaseManager.close();
        }

        getLogger().info("VortexTools has been disabled.");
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

            int maxMana = levelManager == null
                    ? 100
                    : id.kingdomvortex.vortextools.level.Tier
                    .fromLevel(data.getLevel()).getMaxMana();

            data.setMana(Math.min(data.getMana(), maxMana));
            playerData.put(player.getUniqueId(), data);

        } catch (SQLException exception) {
            getLogger().severe(
                    "Could not load player " + player.getName()
                            + ": " + exception.getMessage()
            );
        }
    }

    public PlayerData getPlayerData(UUID uuid) {
        return playerData.get(uuid);
    }

    public LevelManager getLevelManager() {
        return levelManager;
    }

    public void savePlayer(PlayerData data) {
        try {
            databaseManager.savePlayer(data);
        } catch (SQLException exception) {
            getLogger().severe(
                    "Could not save player " + data.getPlayerName()
                            + ": " + exception.getMessage()
            );
        }
    }

    public String getMessage(String path) {
        String raw = getMessagesConfig().getString(
                path, "&cMissing message: " + path);

        return colorize(getMessagesConfig().getString(
                "prefix", "") + raw);
    }

    public org.bukkit.configuration.file.FileConfiguration
    getMessagesConfig() {
        return org.bukkit.configuration.file.YamlConfiguration
                .loadConfiguration(
                        new java.io.File(getDataFolder(), "messages.yml"));
    }

    public static String colorize(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    private void startManaRegeneration() {
        int amount = getConfig().getInt("mana.regeneration", 5);
        int interval = getConfig().getInt(
                "mana.regeneration-interval-seconds", 5);

        getServer().getScheduler().runTaskTimer(
                this,
                () -> {
                    for (Player player : getServer().getOnlinePlayers()) {
                        PlayerData data = getPlayerData(
                                player.getUniqueId());

                        if (data == null) continue;

                        int maxMana = id.kingdomvortex.vortextools.level.Tier
                                .fromLevel(data.getLevel()).getMaxMana();

                        if (data.getMana() < maxMana) {
                            data.setMana(Math.min(
                                    maxMana, data.getMana() + amount));
                        }
                    }
                },
                interval * 20L,
                interval * 20L
        );
    }
}
