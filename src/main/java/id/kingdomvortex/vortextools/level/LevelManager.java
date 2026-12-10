
package id.kingdomvortex.vortextools.level;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.player.PlayerData;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public class LevelManager {

    private final VortexTools plugin;

    public LevelManager(VortexTools plugin) {
        this.plugin = plugin;
    }

    public long getRequiredXp(int level) {
        ConfigurationSection section =
                plugin.getConfig().getConfigurationSection(
                        "level.xp-per-level");

        if (section == null) return 0;

        return section.getLong(String.valueOf(level), 0);
    }

    public int getLevelFromXp(long xp) {
        int maxLevel = plugin.getConfig().getInt(
                "level.max-level", 30);

        int result = 1;

        for (int level = 1; level <= maxLevel; level++) {
            if (xp >= getRequiredXp(level)) {
                result = level;
            } else {
                break;
            }
        }

        return result;
    }

    public long getNextLevelXp(int level) {
        int maxLevel = plugin.getConfig().getInt(
                "level.max-level", 30);

        if (level >= maxLevel) return getRequiredXp(maxLevel);

        return getRequiredXp(level + 1);
    }

    public long getRemainingXp(PlayerData data) {
        if (data.getLevel() >= plugin.getConfig().getInt(
                "level.max-level", 30)) {
            return 0;
        }

        return Math.max(0,
                getNextLevelXp(data.getLevel()) - data.getXp());
    }

    public void addXp(Player player, long amount) {
        if (amount <= 0) return;

        PlayerData data = plugin.getPlayerData(player.getUniqueId());
        if (data == null) return;

        int oldLevel = data.getLevel();
        Tier oldTier = Tier.fromLevel(oldLevel);

        data.setXp(data.getXp() + amount);

        int newLevel = getLevelFromXp(data.getXp());
        data.setLevel(newLevel);

        Tier newTier = Tier.fromLevel(newLevel);

        if (newLevel > oldLevel) {
            String message = plugin.getMessage("level.level-up")
                    .replace("{level}", String.valueOf(newLevel));

            player.sendMessage(message);

            if (newTier != oldTier) {
                handleTierUp(player, oldTier, newTier, data);
            }
        }

        int maxMana = newTier.getMaxMana();
        data.setMana(Math.min(data.getMana(), maxMana));

        plugin.savePlayer(data);
    }

    public void setLevel(Player player, int level) {
        int maxLevel = plugin.getConfig().getInt(
                "level.max-level", 30);

        level = Math.max(1, Math.min(maxLevel, level));

        PlayerData data = plugin.getPlayerData(player.getUniqueId());
        if (data == null) return;

        Tier oldTier = Tier.fromLevel(data.getLevel());

        data.setLevel(level);
        data.setXp(getRequiredXp(level));

        Tier newTier = Tier.fromLevel(level);
        data.setMana(Math.min(data.getMana(), newTier.getMaxMana()));

        if (oldTier != newTier) {
            handleTierUp(player, oldTier, newTier, data);
        }

        plugin.savePlayer(data);
    }

    private void handleTierUp(Player player, Tier oldTier,
                              Tier newTier, PlayerData data) {

        String message = plugin.getMessage("level.tier-up")
                .replace("{player}", player.getName())
                .replace("{tier}", newTier.getDisplayName());

        if (plugin.getConfig().getBoolean(
                "broadcast.tier-up.enabled", true)) {

            for (Player online : plugin.getServer().getOnlinePlayers()) {
                online.sendMessage(message);
            }
        } else {
            player.sendMessage(message);
        }

        if (plugin.getConfig().getBoolean(
                "broadcast.tier-up.title", true)) {

            player.sendTitle(
                    "§b✦ ᴛɪᴇʀ ᴜᴘ! ✦",
                    "§f" + newTier.getDisplayName(),
                    10, 60, 20
            );
        }

        if (plugin.getConfig().getBoolean(
                "broadcast.tier-up.sound", true)) {
            player.playSound(
                    player.getLocation(),
                    org.bukkit.Sound.ENTITY_PLAYER_LEVELUP,
                    1.0f, 1.2f
            );
        }
    }
}
