
package id.kingdomvortex.vortextools.listener;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class MiningListener implements Listener {

    private final VortexTools plugin;

    private final Set<String> placedBlocks =
            ConcurrentHashMap.newKeySet();

    private final Map<Material, Long> oreXp = Map.ofEntries(
            Map.entry(Material.COAL_ORE, 5L),
            Map.entry(Material.DEEPSLATE_COAL_ORE, 5L),

            Map.entry(Material.COPPER_ORE, 7L),
            Map.entry(Material.DEEPSLATE_COPPER_ORE, 7L),

            Map.entry(Material.IRON_ORE, 10L),
            Map.entry(Material.DEEPSLATE_IRON_ORE, 10L),

            Map.entry(Material.GOLD_ORE, 12L),
            Map.entry(Material.DEEPSLATE_GOLD_ORE, 12L),

            Map.entry(Material.REDSTONE_ORE, 8L),
            Map.entry(Material.DEEPSLATE_REDSTONE_ORE, 8L),

            Map.entry(Material.LAPIS_ORE, 8L),
            Map.entry(Material.DEEPSLATE_LAPIS_ORE, 8L),

            Map.entry(Material.NETHER_QUARTZ_ORE, 8L),
            Map.entry(Material.NETHER_GOLD_ORE, 10L),

            Map.entry(Material.DIAMOND_ORE, 22L),
            Map.entry(Material.DEEPSLATE_DIAMOND_ORE, 22L),

            Map.entry(Material.EMERALD_ORE, 25L),
            Map.entry(Material.DEEPSLATE_EMERALD_ORE, 25L),

            Map.entry(Material.ANCIENT_DEBRIS, 35L)
    );

    public MiningListener(VortexTools plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (!plugin.getConfig().getBoolean(
                "mining.prevent-placed-ore-xp", true)) {
            return;
        }

        placedBlocks.add(getBlockKey(event.getBlock()));
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (!plugin.getConfig().getBoolean(
                "mining.enabled", true)) {
            return;
        }

        Player player = event.getPlayer();
        Block block = event.getBlock();
        Material material = block.getType();

        if (placedBlocks.remove(getBlockKey(block))) {
            return;
        }

        Tier requiredTier = getRequiredTier(material);
        if (requiredTier == null) return;

        PlayerData data = plugin.getPlayerData(player.getUniqueId());
        if (data == null) return;

        Tier playerTier = Tier.fromLevel(data.getLevel());

        ItemStack tool = player.getInventory().getItemInMainHand();
        Tier toolTier = Tier.fromMaterial(tool.getType());

        if (toolTier == null ||
                !tool.getType().name().endsWith("_PICKAXE")) {
            event.setCancelled(true);
            player.sendMessage(plugin.getMessage("mining.locked"));
            return;
        }

        if (!toolTier.canUse(requiredTier) ||
                !playerTier.canUse(requiredTier) ||
                !playerTier.canUse(toolTier)) {

            event.setCancelled(true);
            player.sendMessage(plugin.getMessage("mining.locked"));
            return;
        }

        if (material == Material.GILDED_BLACKSTONE) {
            if (!playerTier.canUse(Tier.DIAMOND) ||
                    !toolTier.canUse(Tier.DIAMOND)) {
                event.setCancelled(true);
                player.sendMessage(plugin.getMessage("mining.locked"));
                return;
            }

            data.addOreMined();
            plugin.getLevelManager().addXp(player, 12);
            return;
        }

        Long xp = oreXp.get(material);
        if (xp == null) return;

        data.addOreMined();
        plugin.getLevelManager().addXp(player, xp);

        plugin.savePlayer(data);
    }

    private Tier getRequiredTier(Material material) {
        String name = material.name();

        if (name.contains("COAL_ORE")) return Tier.WOOD;

        if (name.contains("COPPER_ORE")) return Tier.STONE;

        if (name.contains("GOLD_ORE") ||
                name.equals("NETHER_QUARTZ_ORE")) {
            return Tier.COPPER;
        }

        if (name.contains("IRON_ORE")) return Tier.GOLD;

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

    private String getBlockKey(Block block) {
        return block.getWorld().getUID() + ":"
                + block.getX() + ":"
                + block.getY() + ":"
                + block.getZ();
    }
}
