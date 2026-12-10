
package id.kingdomvortex.vortextools.database;

import id.kingdomvortex.vortextools.player.PlayerData;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.sql.*;
import java.util.UUID;

public class DatabaseManager {

    private final JavaPlugin plugin;
    private Connection connection;

    public DatabaseManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void connect() throws SQLException {
        File file = new File(plugin.getDataFolder(),
                plugin.getConfig().getString(
                        "database.file", "vortextools.db"));

        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        connection = DriverManager.getConnection(
                "jdbc:sqlite:" + file.getAbsolutePath());

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS players (
                    uuid TEXT PRIMARY KEY,
                    name TEXT NOT NULL,
                    level INTEGER NOT NULL DEFAULT 1,
                    xp INTEGER NOT NULL DEFAULT 0,
                    mana INTEGER NOT NULL DEFAULT 100,
                    ores_mined INTEGER NOT NULL DEFAULT 0,
                    abilities_used INTEGER NOT NULL DEFAULT 0
                )
                """);
        }
    }

    public PlayerData loadPlayer(UUID uuid, String name)
            throws SQLException {

        String sql = "SELECT * FROM players WHERE uuid = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, uuid.toString());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PlayerData data = new PlayerData(
                            uuid,
                            name,
                            rs.getInt("level"),
                            rs.getLong("xp"),
                            rs.getInt("mana"),
                            rs.getLong("ores_mined"),
                            rs.getLong("abilities_used")
                    );

                    data.setPlayerName(name);
                    return data;
                }
            }
        }

        PlayerData data = new PlayerData(
                uuid, name, 1, 0, 100, 0, 0
        );

        savePlayer(data);
        return data;
    }

    public void savePlayer(PlayerData data) throws SQLException {
        String sql = """
            INSERT INTO players
            (uuid, name, level, xp, mana, ores_mined, abilities_used)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            ON CONFLICT(uuid) DO UPDATE SET
                name = excluded.name,
                level = excluded.level,
                xp = excluded.xp,
                mana = excluded.mana,
                ores_mined = excluded.ores_mined,
                abilities_used = excluded.abilities_used
            """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, data.getUuid().toString());
            ps.setString(2, data.getPlayerName());
            ps.setInt(3, data.getLevel());
            ps.setLong(4, data.getXp());
            ps.setInt(5, data.getMana());
            ps.setLong(6, data.getOresMined());
            ps.setLong(7, data.getAbilitiesUsed());
            ps.executeUpdate();
        }
    }

    public void close() {
        if (connection == null) return;

        try {
            connection.close();
        } catch (SQLException exception) {
            plugin.getLogger().severe(
                    "Failed to close SQLite: " + exception.getMessage()
            );
        }
    }
}
