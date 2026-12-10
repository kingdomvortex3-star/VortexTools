
package id.kingdomvortex.vortextools.level;

import org.bukkit.Material;

import java.util.Locale;

public enum Tier {

    WOOD(1, 4, "ᴡᴏᴏᴅ", 100),
    STONE(5, 9, "ѕᴛᴏɴᴇ", 150),
    COPPER(10, 14, "ᴄᴏᴘᴘᴇʀ", 200),
    GOLD(15, 19, "ɢᴏʟᴅ", 250),
    IRON(20, 24, "ɪʀᴏɴ", 300),
    DIAMOND(25, 29, "ᴅɪᴀᴍᴏɴᴅ", 350),
    NETHERITE(30, Integer.MAX_VALUE, "ɴᴇᴛʜᴇʀɪᴛᴇ", 400);

    private final int minimumLevel;
    private final int maximumLevel;
    private final String displayName;
    private final int maxMana;

    Tier(int minimumLevel, int maximumLevel,
         String displayName, int maxMana) {
        this.minimumLevel = minimumLevel;
        this.maximumLevel = maximumLevel;
        this.displayName = displayName;
        this.maxMana = maxMana;
    }

    public int getMinimumLevel() {
        return minimumLevel;
    }

    public int getMaximumLevel() {
        return maximumLevel;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public static Tier fromLevel(int level) {
        for (Tier tier : values()) {
            if (level >= tier.minimumLevel &&
                    level <= tier.maximumLevel) {
                return tier;
            }
        }
        return WOOD;
    }

    public static Tier fromMaterial(Material material) {
        if (material == null) return null;

        String name = material.name();

        if (name.startsWith("NETHERITE_")) return NETHERITE;
        if (name.startsWith("DIAMOND_")) return DIAMOND;
        if (name.startsWith("IRON_")) return IRON;
        if (name.startsWith("GOLDEN_")) return GOLD;

        if (name.startsWith("COPPER_")) return COPPER;
        if (name.startsWith("STONE_")) return STONE;
        if (name.startsWith("WOODEN_")) return WOOD;

        return null;
    }

    public boolean canUse(Tier required) {
        return required == null || ordinal() >= required.ordinal();
    }

    public static String normalize(String name) {
        return name.toUpperCase(Locale.ROOT);
    }
}
