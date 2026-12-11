
package id.kingdomvortex.vortextools.gui;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class GUIListener implements Listener {

    private final VortexTools plugin;
    private final GUIManager gui;

    public GUIListener(VortexTools plugin, GUIManager gui) {
        this.plugin = plugin;
        this.gui = gui;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        Inventory top = event.getView().getTopInventory();
        String title = event.getView().getTitle();

        boolean isVortexGUI =
                title.equals("ᴠᴏʀᴛᴇxᴛᴏᴏʟs")
                || title.startsWith("ᴠᴛ | ");

        if (!isVortexGUI) {
            return;
        }

        event.setCancelled(true);

        if (event.getClickedInventory() == null) {
            return;
        }

        if (event.getClickedInventory() != top) {
            return;
        }

        int slot = event.getSlot();

        ItemStack item = event.getCurrentItem();

        if (item == null || item.getType().isAir()) {
            return;
        }

        // Back button pada halaman detail ability.
        if (title.contains("sᴋɪʟʟs") && slot == 40) {
            gui.openAbilities(player);
            return;
        }

        String action = gui.getAction(item);

        if (action == null) {
            return;
        }

        switch (action) {

            case "close" -> player.closeInventory();

            case "back" -> gui.openMain(player);

            case "profile" -> gui.openProfile(player);

            case "level" -> gui.openLevel(player);

            case "mana" -> gui.openMana(player);

            case "mining" -> gui.openMining(player);

            case "abilities" -> gui.openAbilities(player);

            case "tiers" -> gui.openTiers(player);

            case "stats" -> gui.openStats(player);

            case "ability_pickaxe" -> openAbilityInfo(
                    player,
                    "ᴘɪᴄᴋᴀxᴇ",
                    Material.DIAMOND_PICKAXE
            );

            case "ability_axe" -> openAbilityInfo(
                    player,
                    "ᴀxᴇ",
                    Material.DIAMOND_AXE
            );

            case "ability_shovel" -> openAbilityInfo(
                    player,
                    "sʜᴏᴠᴇʟ",
                    Material.DIAMOND_SHOVEL
            );

            case "ability_hoe" -> openAbilityInfo(
                    player,
                    "ʜᴏᴇ",
                    Material.DIAMOND_HOE
            );

            case "ability_sword" -> openAbilityInfo(
                    player,
                    "sᴡᴏʀᴅ",
                    Material.DIAMOND_SWORD
            );

            default -> {
                // Tidak melakukan apa pun.
            }
        }
    }

    private void openAbilityInfo(
            Player player,
            String type,
            Material material
    ) {
        PlayerData data = plugin.getPlayerData(
                player.getUniqueId()
        );

        if (data == null) {
            player.closeInventory();
            return;
        }

        Tier playerTier = Tier.fromLevel(data.getLevel());

        Inventory inv = Bukkit.createInventory(
                null,
                45,
                "ᴠᴛ | " + type + " sᴋɪʟʟs"
        );

        ItemStack filler = new ItemStack(
                Material.GRAY_STAINED_GLASS_PANE
        );

        var fillerMeta = filler.getItemMeta();

        if (fillerMeta != null) {
            fillerMeta.setDisplayName(" ");
            filler.setItemMeta(fillerMeta);
        }

        for (int i = 0; i < inv.getSize(); i++) {
            inv.setItem(i, filler);
        }

        String[] descriptions = getDescriptions(type);

        int[] slots = {
                10, 12, 14, 16, 22, 28, 30
        };

        Tier[] tiers = Tier.values();

        for (int i = 0; i < tiers.length; i++) {

            Tier requiredTier = tiers[i];

            boolean unlocked =
                    playerTier.ordinal() >= requiredTier.ordinal();

            ItemStack icon = new ItemStack(
                    unlocked ? material : Material.BARRIER
            );

            var meta = icon.getItemMeta();

            if (meta == null) {
                continue;
            }

            meta.setDisplayName(
                    (unlocked ? "§a" : "§c")
                            + requiredTier.getDisplayName()
                            + " §7- §f"
                            + descriptions[i]
            );

            meta.setLore(List.of(
                    "§7Required level: §f"
                            + requiredTier.getMinimumLevel(),

                    "§7Maximum Mana: §b"
                            + requiredTier.getMaxMana(),

                    "§7Status: "
                            + (unlocked
                            ? "§aᴜɴʟᴏᴄᴋᴇᴅ"
                            : "§cʟᴏᴄᴋᴇᴅ"),

                    " ",

                    unlocked
                            ? "§eᴜɴʟᴏᴄᴋᴇᴅ ᴀᴜᴛᴏᴍᴀᴛɪᴄᴀʟʟʏ"
                            : "§cʀᴇᴀᴄʜ ʟᴇᴠᴇʟ "
                            + requiredTier.getMinimumLevel(),

                    "§8Ability system will be connected."
            ));

            icon.setItemMeta(meta);
            inv.setItem(slots[i], icon);
        }

        // Back button.
        ItemStack back = new ItemStack(Material.ARROW);

        var backMeta = back.getItemMeta();

        if (backMeta != null) {
            backMeta.setDisplayName("§eʙᴀᴄᴋ");
            backMeta.setLore(List.of(
                    "§7Kembali ke daftar abilities."
            ));

            back.setItemMeta(backMeta);
        }

        inv.setItem(40, back);

        player.openInventory(inv);
    }

    private String[] getDescriptions(String type) {

        return switch (type) {

            case "ᴘɪᴄᴋᴀxᴇ" -> new String[]{
                    "Nature Touch",
                    "Earth Power",
                    "Thunder Power",
                    "Fortune Power",
                    "Mining Frenzy",
                    "Vein Mining",
                    "Nether Explosion"
            };

            case "ᴀxᴇ" -> new String[]{
                    "Nature Chop",
                    "Tree Feller",
                    "Lightning Chop",
                    "Golden Chop",
                    "Heavy Chop",
                    "Arcane Feller",
                    "Infernal Cleave"
            };

            case "sʜᴏᴠᴇʟ" -> new String[]{
                    "Nature Dig",
                    "Earth Break",
                    "Thunder Dig",
                    "Golden Excavation",
                    "Earth Breaker",
                    "Arcane Excavation",
                    "Cataclysm Dig"
            };

            case "ʜᴏᴇ" -> new String[]{
                    "Nature Harvest",
                    "Earth Harvest",
                    "Thunder Harvest",
                    "Golden Harvest",
                    "Harvest Boost",
                    "Nature Blessing",
                    "Eternal Harvest"
            };

            default -> new String[]{
                    "Nature Strike",
                    "Earth Strike",
                    "Thunder Strike",
                    "Golden Slash",
                    "Guardian Strike",
                    "Arcane Burst",
                    "Infernal Execution"
            };
        };
    }
}
