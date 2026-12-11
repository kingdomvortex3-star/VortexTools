
package id.kingdomvortex.vortextools.ability;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class AbilityExecutor {

    private final VortexTools plugin;

    public AbilityExecutor(VortexTools plugin) {
        this.plugin = plugin;
    }

    public boolean execute(Player player, Ability ability) {
        if (player == null || ability == null) {
            return false;
        }

        PlayerData data = plugin.getPlayerData(player.getUniqueId());

        if (data == null) {
            send(player, "&cᴅᴀᴛᴀ ᴘʟᴀʏᴇʀ ʙᴇʟᴜᴍ ᴛᴇʀѕᴇᴅɪᴀ.");
            return false;
        }

        if (!ability.isUnlocked(data.getLevel())) {
            send(player, "&cᴋᴀᴍᴜ ʙᴇʟᴜᴍ ᴍᴇᴍʙᴜᴋᴀ ᴀʙɪʟɪᴛʏ ɪɴɪ.");
            return false;
        }

        AbilityCooldown cooldown =
                plugin.getAbilityManager().getCooldown();

        if (cooldown.isOnCooldown(player.getUniqueId(), ability)) {
            long remaining = cooldown.getRemainingSeconds(
                    player.getUniqueId(), ability);

            send(player, "&cᴀʙɪʟɪᴛʏ ᴄᴏᴏʟᴅᴏᴡɴ: &f"
                    + remaining + "s");
            return false;
        }

        if (data.getMana() < ability.getManaCost()) {
            send(player, "&cᴍᴀɴᴀ ᴛɪᴅᴀᴋ ᴄᴜᴋᴜᴘ! &7ᴅɪʙᴜᴛᴜʜᴋᴀɴ: &b"
                    + ability.getManaCost());
            return false;
        }

        if (!applyAbility(player, ability)) {
            send(player, "&cᴀʙɪʟɪᴛʏ ɢᴀɢᴀʟ ᴅɪᴀᴋᴛɪғᴋᴀɴ.");
            return false;
        }

        data.setMana(data.getMana() - ability.getManaCost());
        data.addAbilityUsed();

        cooldown.startCooldown(player.getUniqueId(), ability);

        plugin.savePlayer(data);

        send(player, "&aᴀʙɪʟɪᴛʏ ᴀᴋᴛɪғ! &f"
                + ability.getName()
                + " &7| ᴍᴀɴᴀ: &b-"
                + ability.getManaCost());

        return true;
    }

    private boolean applyAbility(Player player, Ability ability) {
        String id = ability.getId();

        switch (id) {

            // PICKAXE

            case "nature_touch":
                effect(player, PotionEffectType.HASTE, 160, 0);
                effect(player, PotionEffectType.NIGHT_VISION, 240, 0);
                particles(player, Particle.HAPPY_VILLAGER);
                break;

            case "earth_power":
                effect(player, PotionEffectType.HASTE, 200, 1);
                effect(player, PotionEffectType.RESISTANCE, 160, 0);
                particles(player, Particle.BLOCK);
                break;

            case "thunder_power":
                effect(player, PotionEffectType.HASTE, 200, 1);
                effect(player, PotionEffectType.SPEED, 160, 0);
                particles(player, Particle.ELECTRIC_SPARK);
                break;

            case "fortune_power":
                effect(player, PotionEffectType.HASTE, 240, 1);
                effect(player, PotionEffectType.LUCK, 240, 0);
                particles(player, Particle.ENCHANT);
                break;

            case "mining_frenzy":
                effect(player, PotionEffectType.HASTE, 240, 2);
                effect(player, PotionEffectType.SPEED, 200, 1);
                particles(player, Particle.CRIT);
                break;

            case "vein_mining":
                effect(player, PotionEffectType.HASTE, 300, 2);
                effect(player, PotionEffectType.NIGHT_VISION, 300, 0);
                effect(player, PotionEffectType.RESISTANCE, 200, 0);
                particles(player, Particle.ENCHANT);
                break;

            case "nether_explosion":
                effect(player, PotionEffectType.HASTE, 300, 3);
                effect(player, PotionEffectType.FIRE_RESISTANCE, 300, 0);
                effect(player, PotionEffectType.RESISTANCE, 200, 1);
                particles(player, Particle.FLAME);
                break;

            // AXE

            case "nature_chop":
                effect(player, PotionEffectType.HASTE, 160, 0);
                effect(player, PotionEffectType.SPEED, 160, 0);
                particles(player, Particle.HAPPY_VILLAGER);
                break;

            case "tree_feller":
                effect(player, PotionEffectType.HASTE, 220, 1);
                effect(player, PotionEffectType.JUMP_BOOST, 160, 0);
                particles(player, Particle.CRIT);
                break;

            case "lightning_chop":
                effect(player, PotionEffectType.STRENGTH, 180, 0);
                effect(player, PotionEffectType.SPEED, 180, 1);
                particles(player, Particle.ELECTRIC_SPARK);
                break;

            case "golden_chop":
                effect(player, PotionEffectType.HASTE, 220, 1);
                effect(player, PotionEffectType.LUCK, 220, 0);
                particles(player, Particle.WAX_ON);
                break;

            case "heavy_chop":
                effect(player, PotionEffectType.STRENGTH, 220, 1);
                effect(player, PotionEffectType.RESISTANCE, 220, 0);
                particles(player, Particle.CRIT);
                break;

            case "arcane_feller":
                effect(player, PotionEffectType.STRENGTH, 260, 1);
                effect(player, PotionEffectType.HASTE, 220, 1);
                particles(player, Particle.ENCHANT);
                break;

            case "infernal_cleave":
                effect(player, PotionEffectType.STRENGTH, 300, 2);
                effect(player, PotionEffectType.FIRE_RESISTANCE, 300, 0);
                effect(player, PotionEffectType.RESISTANCE, 220, 1);
                particles(player, Particle.FLAME);
                break;

            // SHOVEL

            case "nature_dig":
                effect(player, PotionEffectType.HASTE, 160, 0);
                effect(player, PotionEffectType.JUMP_BOOST, 160, 0);
                particles(player, Particle.HAPPY_VILLAGER);
                break;

            case "earth_break":
                effect(player, PotionEffectType.HASTE, 200, 1);
                effect(player, PotionEffectType.RESISTANCE, 160, 0);
                particles(player, Particle.BLOCK);
                break;

            case "thunder_dig":
                effect(player, PotionEffectType.HASTE, 200, 1);
                effect(player, PotionEffectType.SPEED, 200, 1);
                particles(player, Particle.ELECTRIC_SPARK);
                break;

            case "golden_excavation":
                effect(player, PotionEffectType.HASTE, 240, 1);
                effect(player, PotionEffectType.LUCK, 240, 0);
                particles(player, Particle.WAX_ON);
                break;

            case "earth_breaker":
                effect(player, PotionEffectType.HASTE, 260, 2);
                effect(player, PotionEffectType.RESISTANCE, 220, 1);
                particles(player, Particle.BLOCK);
                break;

            case "arcane_excavation":
                effect(player, PotionEffectType.HASTE, 280, 2);
                effect(player, PotionEffectType.JUMP_BOOST, 240, 1);
                effect(player, PotionEffectType.NIGHT_VISION, 280, 0);
                particles(player, Particle.ENCHANT);
                break;

            case "cataclysm_dig":
                effect(player, PotionEffectType.HASTE, 300, 3);
                effect(player, PotionEffectType.RESISTANCE, 260, 1);
                effect(player, PotionEffectType.FIRE_RESISTANCE, 300, 0);
                particles(player, Particle.FLAME);
                break;

            // HOE

            case "nature_harvest":
                effect(player, PotionEffectType.SPEED, 180, 0);
                effect(player, PotionEffectType.REGENERATION, 120, 0);
                particles(player, Particle.HAPPY_VILLAGER);
                break;

            case "earth_harvest":
                effect(player, PotionEffectType.SPEED, 200, 1);
                effect(player, PotionEffectType.RESISTANCE, 160, 0);
                particles(player, Particle.COMPOSTER);
                break;

            case "thunder_harvest":
                effect(player, PotionEffectType.SPEED, 220, 1);
                effect(player, PotionEffectType.JUMP_BOOST, 200, 1);
                particles(player, Particle.ELECTRIC_SPARK);
                break;

            case "golden_harvest":
                effect(player, PotionEffectType.SPEED, 240, 1);
                effect(player, PotionEffectType.LUCK, 240, 0);
                particles(player, Particle.WAX_ON);
                break;

            case "harvest_boost":
                effect(player, PotionEffectType.SPEED, 260, 2);
                effect(player, PotionEffectType.HASTE, 220, 1);
                particles(player, Particle.COMPOSTER);
                break;

            case "nature_blessing":
                effect(player, PotionEffectType.REGENERATION, 240, 1);
                effect(player, PotionEffectType.ABSORPTION, 240, 0);
                effect(player, PotionEffectType.SPEED, 220, 1);
                particles(player, Particle.HAPPY_VILLAGER);
                break;

            case "eternal_harvest":
                effect(player, PotionEffectType.REGENERATION, 300, 1);
                effect(player, PotionEffectType.ABSORPTION, 300, 1);
                effect(player, PotionEffectType.SPEED, 260, 2);
                particles(player, Particle.ENCHANT);
                break;

            // SWORD

            case "nature_strike":
                effect(player, PotionEffectType.STRENGTH, 160, 0);
                effect(player, PotionEffectType.SPEED, 160, 0);
                particles(player, Particle.HAPPY_VILLAGER);
                break;

            case "earth_strike":
                effect(player, PotionEffectType.STRENGTH, 200, 0);
                effect(player, PotionEffectType.RESISTANCE, 180, 0);
                particles(player, Particle.BLOCK);
                break;

            case "thunder_strike":
                effect(player, PotionEffectType.STRENGTH, 200, 1);
                effect(player, PotionEffectType.SPEED, 180, 1);
                particles(player, Particle.ELECTRIC_SPARK);
                break;

            case "golden_slash":
                effect(player, PotionEffectType.STRENGTH, 220, 1);
                effect(player, PotionEffectType.LUCK, 220, 0);
                particles(player, Particle.WAX_ON);
                break;

            case "guardian_strike":
                effect(player, PotionEffectType.STRENGTH, 240, 1);
                effect(player, PotionEffectType.RESISTANCE, 240, 1);
                effect(player, PotionEffectType.ABSORPTION, 200, 0);
                particles(player, Particle.CRIT);
                break;

            case "arcane_burst":
                effect(player, PotionEffectType.STRENGTH, 260, 2);
                effect(player, PotionEffectType.SPEED, 240, 1);
                effect(player, PotionEffectType.RESISTANCE, 220, 1);
                particles(player, Particle.ENCHANT);
                break;

            case "infernal_execution":
                effect(player, PotionEffectType.STRENGTH, 300, 2);
                effect(player, PotionEffectType.RESISTANCE, 300, 1);
                effect(player, PotionEffectType.FIRE_RESISTANCE, 300, 0);
                particles(player, Particle.FLAME);
                break;

            default:
                return false;
        }

        player.playSound(
                player.getLocation(),
                Sound.ENTITY_PLAYER_LEVELUP,
                0.8f,
                1.3f
        );

        return true;
    }

    private void effect(
            Player player,
            PotionEffectType type,
            int durationSeconds,
            int amplifier
    ) {
        player.addPotionEffect(new PotionEffect(
                type,
                durationSeconds * 20,
                amplifier,
                false,
                true,
                true
        ));
    }

    private void particles(Player player, Particle particle) {
        Location location = player.getLocation().add(0, 1, 0);

        player.getWorld().spawnParticle(
                particle,
                location,
                25,
                0.6,
                0.7,
                0.6,
                0.05
        );
    }

    private void send(Player player, String message) {
        player.sendMessage(VortexTools.colorize(
                "&8[&bᴠᴏʀᴛᴇxᴛᴏᴏʟs&8] " + message
        ));
    }
}
