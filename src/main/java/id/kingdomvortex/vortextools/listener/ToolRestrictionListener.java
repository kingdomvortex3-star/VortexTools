
package id.kingdomvortex.vortextools.listener;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ToolRestrictionListener implements Listener {

    private final VortexTools plugin;

    public ToolRestrictionListener(VortexTools plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (!plugin.getConfig().getBoolean(
                "tool-restriction.enabled", true)) {
            return;
        }

        Action action = event.getAction();

        if (action != Action.RIGHT_CLICK_AIR &&
                action != Action.RIGHT_CLICK_BLOCK &&
                action != Action.LEFT_CLICK_AIR &&
                action != Action.LEFT_CLICK_BLOCK) {
            return;
        }

        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item == null || item.getType().isAir()) return;

        if (!isRestrictedTool(item.getType())) return;

        if (!canUse(player, item)) {
            event.setCancelled(true);
            applyPenalty(player);
        }
    }

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player)) return;

        ItemStack item = player.getInventory().getItemInMainHand();

        if (!isRestrictedTool(item.getType())) return;

        if (!canUse(player, item)) {
            event.setCancelled(true);
            applyPenalty(player);
        }
    }

    private boolean isRestrictedTool(Material material) {
        String name = material.name();

        return name.endsWith("_PICKAXE")
                || name.endsWith("_AXE")
                || name.endsWith("_SHOVEL")
                || name.endsWith("_HOE")
                || name.endsWith("_SWORD");
    }

    private boolean canUse(Player player, ItemStack item) {
        PlayerData data = plugin.getPlayerData(player.getUniqueId());
        if (data == null) return true;

        Tier required = Tier.fromMaterial(item.getType());
        if (required == null) return true;

        Tier playerTier = Tier.fromLevel(data.getLevel());

        return playerTier.canUse(required);
    }

    private void applyPenalty(Player player) {
        player.sendMessage(plugin.getMessage("mining.locked"));

        if (!plugin.getConfig().getBoolean(
                "tool-restriction.slowness.enabled", true)) {
            return;
        }

        int duration = plugin.getConfig().getInt(
                "tool-restriction.slowness.duration-seconds", 5);

        int amplifier = plugin.getConfig().getInt(
                "tool-restriction.slowness.amplifier", 1);

        player.addPotionEffect(new PotionEffect(
                PotionEffectType.SLOWNESS,
                duration * 20,
                amplifier,
                false,
                true,
                true
        ));
    }
}
