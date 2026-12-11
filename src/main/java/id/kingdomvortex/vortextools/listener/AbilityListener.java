
package id.kingdomvortex.vortextools.listener;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.ability.Ability;
import id.kingdomvortex.vortextools.ability.AbilityExecutor;
import id.kingdomvortex.vortextools.ability.AbilityType;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

public class AbilityListener implements Listener {

    private final VortexTools plugin;
    private final AbilityExecutor executor;

    public AbilityListener(VortexTools plugin) {
        this.plugin = plugin;
        this.executor = new AbilityExecutor(plugin);
    }

    @EventHandler(
            priority = EventPriority.HIGH,
            ignoreCancelled = true
    )
    public void onAbilityUse(PlayerInteractEvent event) {

        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Action action = event.getAction();

        if (action != Action.RIGHT_CLICK_AIR
                && action != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        Player player = event.getPlayer();

        if (!player.isSneaking()) {
            return;
        }

        ItemStack item = event.getItem();

        if (item == null || item.getType().isAir()) {
            return;
        }

        AbilityType type = getAbilityType(item.getType());

        if (type == null) {
            return;
        }

        PlayerData data = plugin.getPlayerData(
                player.getUniqueId());

        if (data == null) {
            return;
        }

        Tier playerTier = Tier.fromLevel(data.getLevel());
        Tier toolTier = Tier.fromMaterial(item.getType());

        Ability ability = plugin.getAbilityManager()
                .getAbility(type, playerTier);

        if (ability == null) {
            return;
        }

        event.setCancelled(true);

        if (toolTier == null) {
            player.sendMessage(VortexTools.colorize(
                    "&8[&bᴠᴏʀᴛᴇxᴛᴏᴏʟs&8] "
                            + "&cᴛᴏᴏʟ ɪɴɪ ᴛɪᴅᴀᴋ ᴍᴇɴᴅᴜᴋᴜɴɢ ᴀʙɪʟɪᴛʏ."
            ));
            return;
        }

        if (!playerTier.canUse(toolTier)) {
            player.sendMessage(VortexTools.colorize(
                    "&8[&bᴠᴏʀᴛᴇxᴛᴏᴏʟs&8] "
                            + "&cᴛɪᴇʀ ᴛᴏᴏʟ ᴋᴀᴍᴜ ᴛᴇʀʟᴀʟᴜ ᴛɪɴɢɢɪ."
            ));
            return;
        }

        executor.execute(player, ability);
    }

    private AbilityType getAbilityType(Material material) {
        String name = material.name();

        if (name.endsWith("_PICKAXE")) {
            return AbilityType.PICKAXE;
        }

        if (name.endsWith("_AXE")) {
            return AbilityType.AXE;
        }

        if (name.endsWith("_SHOVEL")) {
            return AbilityType.SHOVEL;
        }

        if (name.endsWith("_HOE")) {
            return AbilityType.HOE;
        }

        if (name.endsWith("_SWORD")) {
            return AbilityType.SWORD;
        }

        return null;
    }
}
