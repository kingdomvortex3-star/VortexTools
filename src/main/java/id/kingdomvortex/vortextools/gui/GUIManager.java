
package id.kingdomvortex.vortextools.gui;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public class GUIManager {

    private final VortexTools plugin;
    private final NamespacedKey actionKey;

    public GUIManager(VortexTools plugin) {
        this.plugin = plugin;
        this.actionKey = new NamespacedKey(plugin, "gui_action");
    }

    public void openMain(Player player) {
        Inventory inv = Bukkit.createInventory(
                null, 54, "ᴠᴏʀᴛᴇxᴛᴏᴏʟs");

        PlayerData data = getData(player);
        if (data == null) return;

        Tier tier = Tier.fromLevel(data.getLevel());

        fill(inv);

        inv.setItem(4, createItem(
                Material.NETHER_STAR,
                "§bᴠᴏʀᴛᴇxᴛᴏᴏʟs",
                List.of(
                        "§7Custom Tool Progression",
                        "§7Level: §f" + data.getLevel(),
                        "§7Tier: §b" + tier.getDisplayName(),
                        "§7Total XP: §f" + data.getXp()
                ), "profile"));

        inv.setItem(20, createItem(
                Material.EXPERIENCE_BOTTLE,
                "§aʟᴇᴠᴇʟ & xᴘ",
                List.of(
                        "§7Lihat perkembangan level.",
                        "§eKlik untuk membuka."
                ), "level"));

        inv.setItem(22, createItem(
                Material.NETHER_STAR,
                "§bᴍᴀɴᴀ",
                List.of(
                        "§7Mana: §f" + data.getMana()
                                + "/" + tier.getMaxMana(),
                        "§7Regenerasi: §a+5 / 5 detik",
                        "§eKlik untuk membuka."
                ), "mana"));

        inv.setItem(24, createItem(
                Material.DIAMOND_PICKAXE,
                "§6ᴍɪɴɪɴɢ ᴘʀᴏɢʀᴇss",
                List.of(
                        "§7Lihat ore yang bisa ditambang.",
                        "§eKlik untuk membuka."
                ), "mining"));

        inv.setItem(29, createItem(
                Material.ENCHANTED_BOOK,
                "§dᴀʙɪʟɪᴛɪᴇs",
                List.of(
                        "§7Daftar skill setiap tier.",
                        "§eKlik untuk membuka."
                ), "abilities"));

        inv.setItem(31, createItem(
                Material.NETHERITE_INGOT,
                "§6ᴛɪᴇʀ ᴘʀᴏɢʀᴇssɪᴏɴ",
                List.of(
                        "§7Wood hingga Netherite.",
                        "§eKlik untuk membuka."
                ), "tiers"));

        inv.setItem(33, createItem(
                Material.BOOK,
                "§eᴘʟᴀʏᴇʀ sᴛᴀᴛɪsᴛɪᴄs",
                List.of(
                        "§7Ore mined: §f" + data.getOresMined(),
                        "§7Abilities used: §f"
                                + data.getAbilitiesUsed(),
                        "§eKlik untuk membuka."
                ), "stats"));

        inv.setItem(49, createItem(
                Material.BARRIER,
                "§cᴄʟᴏsᴇ",
                List.of("§7Tutup menu."), "close"));

        player.openInventory(inv);
    }

    public void openProfile(Player player) {
        Inventory inv = createSubMenu(player, "ᴘʟᴀʏᴇʀ ᴘʀᴏꜰɪʟᴇ");
        if (inv == null) return;

        PlayerData data = getData(player);
        Tier tier = Tier.fromLevel(data.getLevel());

        inv.setItem(22, createItem(
                Material.PLAYER_HEAD,
                "§b" + player.getName(),
                List.of(
                        "§7Level: §f" + data.getLevel(),
                        "§7Tier: §b" + tier.getDisplayName(),
                        "§7XP: §f" + data.getXp(),
                        "§7Mana: §f" + data.getMana()
                                + "/" + tier.getMaxMana(),
                        "§7Ore mined: §f" + data.getOresMined()
                ), "none"));

        addBack(inv);
        player.openInventory(inv);
    }

    public void openLevel(Player player) {
        Inventory inv = createSubMenu(player, "ʟᴇᴠᴇʟ & xᴘ");
        if (inv == null) return;

        PlayerData data = getData(player);
        Tier tier = Tier.fromLevel(data.getLevel());

        long next = plugin.getLevelManager()
                .getNextLevelXp(data.getLevel());

        long remaining = plugin.getLevelManager()
                .getRemainingXp(data);

        inv.setItem(22, createItem(
                Material.EXPERIENCE_BOTTLE,
                "§aʟᴇᴠᴇʟ " + data.getLevel(),
                List.of(
                        "§7Tier: §b" + tier.getDisplayName(),
                        "§7Total XP: §f" + data.getXp(),
                        "§7Next level XP: §f" + next,
                        "§7Remaining: §e" + remaining
                ), "none"));

        addBack(inv);
        player.openInventory(inv);
    }

    public void openMana(Player player) {
        Inventory inv = createSubMenu(player, "ᴍᴀɴᴀ");
        if (inv == null) return;

        PlayerData data = getData(player);
        Tier tier = Tier.fromLevel(data.getLevel());

        inv.setItem(22, createItem(
                Material.BEACON,
                "§bᴍᴀɴᴀ sᴛᴀᴛᴜs",
                List.of(
                        "§7Current: §f" + data.getMana(),
                        "§7Maximum: §f" + tier.getMaxMana(),
                        "§7Regeneration: §a+5 / 5 seconds",
                        "§7Tier: §b" + tier.getDisplayName()
                ), "none"));

        addBack(inv);
        player.openInventory(inv);
    }

    public void openMining(Player player) {
        Inventory inv = createSubMenu(player, "ᴍɪɴɪɴɢ ᴘʀᴏɢʀᴇss");
        if (inv == null) return;

        PlayerData data = getData(player);
        Tier tier = Tier.fromLevel(data.getLevel());

        Material[] ores = {
                Material.COAL_ORE,
                Material.COPPER_ORE,
                Material.GOLD_ORE,
                Material.IRON_ORE,
                Material.REDSTONE_ORE,
                Material.LAPIS_ORE,
                Material.NETHER_QUARTZ_ORE,
                Material.NETHER_GOLD_ORE,
                Material.DIAMOND_ORE,
                Material.EMERALD_ORE,
                Material.ANCIENT_DEBRIS,
                Material.GILDED_BLACKSTONE
        };

        int slot = 10;

        for (Material ore : ores) {
            Tier required = getRequiredTier(ore);
            if (required == null) continue;

            boolean unlocked = tier.canUse(required);

            inv.setItem(slot, createItem(
                    unlocked ? ore : Material.GRAY_STAINED_GLASS_PANE,
                    unlocked
                            ? "§a" + format(ore.name())
                            : "§cᴜɴʟᴏᴄᴋᴇᴅ ʟᴏᴄᴋᴇᴅ",
                    List.of(
                            "§7Required tier: §f"
                                    + required.getDisplayName(),
                            unlocked
                                    ? "§aᴜɴʟᴏᴄᴋᴇᴅ"
                                    : "§cʟᴏᴄᴋᴇᴅ"
                    ), "none"));

            slot++;
            if (slot == 17) slot = 19;
            if (slot == 26) slot = 28;
            if (slot >= 35) break;
        }

        addBack(inv);
        player.openInventory(inv);
    }

    public void openTiers(Player player) {
        Inventory inv = createSubMenu(player, "ᴛɪᴇʀ ᴘʀᴏɢʀᴇssɪᴏɴ");
        if (inv == null) return;

        PlayerData data = getData(player);
        Tier current = Tier.fromLevel(data.getLevel());

        int[] slots = {10, 12, 14, 16, 28, 30, 32};

        Tier[] tiers = Tier.values();

        for (int i = 0; i < tiers.length; i++) {
            Tier tier = tiers[i];
            boolean unlocked = current.ordinal() >= tier.ordinal();

            inv.setItem(slots[i], createItem(
                    unlocked ? Material.LIME_DYE
                            : Material.GRAY_DYE,
                    (unlocked ? "§a" : "§c")
                            + tier.getDisplayName(),
                    List.of(
                            "§7Level: §f"
                                    + tier.getMinimumLevel()
                                    + " - "
                                    + (tier.getMaximumLevel()
                                    == Integer.MAX_VALUE
                                    ? "∞"
                                    : tier.getMaximumLevel()),
                            "§7Maximum Mana: §b"
                                    + tier.getMaxMana(),
                            unlocked
                                    ? "§aᴜɴʟᴏᴄᴋᴇᴅ"
                                    : "§cʟᴏᴄᴋᴇᴅ"
                    ), "none"));
        }

        addBack(inv);
        player.openInventory(inv);
    }

    public void openAbilities(Player player) {
        Inventory inv = createSubMenu(player, "ᴀʙɪʟɪᴛɪᴇs");
        if (inv == null) return;

        Material[] materials = {
                Material.DIAMOND_PICKAXE,
                Material.DIAMOND_AXE,
                Material.DIAMOND_SHOVEL,
                Material.DIAMOND_HOE,
                Material.DIAMOND_SWORD
        };

        String[] names = {
                "ᴘɪᴄᴋᴀxᴇ ᴀʙɪʟɪᴛɪᴇs",
                "ᴀxᴇ ᴀʙɪʟɪᴛɪᴇs",
                "sʜᴏᴠᴇʟ ᴀʙɪʟɪᴛɪᴇs",
                "ʜᴏᴇ ᴀʙɪʟɪᴛɪᴇs",
                "sᴡᴏʀᴅ ᴀʙɪʟɪᴛɪᴇs"
        };

        String[] actions = {
                "ability_pickaxe",
                "ability_axe",
                "ability_shovel",
                "ability_hoe",
                "ability_sword"
        };

        int[] slots = {10, 12, 14, 16, 31};

        for (int i = 0; i < materials.length; i++) {
            inv.setItem(slots[i], createItem(
                    materials[i],
                    "§d" + names[i],
                    List.of(
                            "§7Lihat kemampuan khusus tool.",
                            "§eKlik untuk membuka."
                    ), actions[i]));
        }

        addBack(inv);
        player.openInventory(inv);
    }

    public void openStats(Player player) {
        Inventory inv = createSubMenu(player, "ᴘʟᴀʏᴇʀ sᴛᴀᴛs");
        if (inv == null) return;

        PlayerData data = getData(player);

        inv.setItem(22, createItem(
                Material.BOOK,
                "§eᴘʟᴀʏᴇʀ sᴛᴀᴛɪsᴛɪᴄs",
                List.of(
                        "§7Level: §f" + data.getLevel(),
                        "§7Total XP: §f" + data.getXp(),
                        "§7Ores mined: §f" + data.getOresMined(),
                        "§7Abilities used: §f"
                                + data.getAbilitiesUsed()
                ), "none"));

        addBack(inv);
        player.openInventory(inv);
    }

    private Inventory createSubMenu(Player player, String title) {
        if (getData(player) == null) return null;

        Inventory inv = Bukkit.createInventory(
                null, 45, "ᴠᴛ | " + title);

        fill(inv);
        return inv;
    }

    private void addBack(Inventory inv) {
        inv.setItem(40, createItem(
                Material.ARROW,
                "§eʙᴀᴄᴋ",
                List.of("§7Kembali ke menu utama."),
                "back"));
    }

    private void fill(Inventory inv) {
        ItemStack glass = createItem(
                Material.GRAY_STAINED_GLASS_PANE,
                " ",
                List.of(),
                "none");

        for (int i = 0; i < inv.getSize(); i++) {
            inv.setItem(i, glass);
        }
    }

    private ItemStack createItem(Material material,
                                 String name,
                                 List<String> lore,
                                 String action) {

        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(new ArrayList<>(lore));

            meta.getPersistentDataContainer().set(
                    actionKey,
                    PersistentDataType.STRING,
                    action
            );

            item.setItemMeta(meta);
        }

        return item;
    }

    public String getAction(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;

        return item.getItemMeta()
                .getPersistentDataContainer()
                .get(actionKey, PersistentDataType.STRING);
    }

    private PlayerData getData(Player player) {
        return plugin.getPlayerData(player.getUniqueId());
    }

    private Tier getRequiredTier(Material material) {
        String name = material.name();

        if (name.contains("COAL_ORE")) return Tier.WOOD;
        if (name.contains("COPPER_ORE")) return Tier.STONE;

        if (name.equals("GOLD_ORE") ||
                name.equals("DEEPSLATE_GOLD_ORE")) {
            return Tier.COPPER;
        }

        if (name.contains("IRON_ORE") ||
                name.equals("NETHER_QUARTZ_ORE") ||
                name.equals("NETHER_GOLD_ORE")) {
            return Tier.GOLD;
        }

        if (name.contains("REDSTONE_ORE") ||
                name.contains("LAPIS_ORE")) {
            return Tier.IRON;
        }

        if (name.contains("DIAMOND_ORE") ||
                name.contains("EMERALD_ORE") ||
                name.equals("ANCIENT_DEBRIS") ||
                name.equals("GILDED_BLACKSTONE")) {
            return Tier.DIAMOND;
        }

        return null;
    }

    private String format(String input) {
        String result = input.toLowerCase()
                .replace('_', ' ');

        return result.substring(0, 1).toUpperCase()
                + result.substring(1);
    }
}
