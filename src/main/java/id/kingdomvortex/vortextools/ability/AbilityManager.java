
package id.kingdomvortex.vortextools.ability;

import id.kingdomvortex.vortextools.level.Tier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AbilityManager {

    private final List<Ability> abilities = new ArrayList<>();

    private final AbilityCooldown cooldown = new AbilityCooldown();

    public AbilityManager() {
        registerAbilities();
    }

    private void registerAbilities() {

        // PICKAXE

        register(
                "nature_touch", "ɴᴀᴛᴜʀᴇ ᴛᴏᴜᴄʜ",
                Tier.WOOD, AbilityType.PICKAXE,
                15, 20, "ᴍɪɴɪɴɢ ᴘᴏᴡᴇʀ ɴᴀᴛᴜʀᴇ."
        );

        register(
                "earth_power", "ᴇᴀʀᴛʜ ᴘᴏᴡᴇʀ",
                Tier.STONE, AbilityType.PICKAXE,
                20, 25, "ᴍᴇɴɪɴɢᴋᴀᴛᴋᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴛᴀɴᴀʜ."
        );

        register(
                "thunder_power", "ᴛʜᴜɴᴅᴇʀ ᴘᴏᴡᴇʀ",
                Tier.COPPER, AbilityType.PICKAXE,
                25, 30, "ᴍᴇᴍᴀɴɢɢɪʟ ᴋᴇᴋᴜᴀᴛᴀɴ ᴘᴇᴛɪʀ."
        );

        register(
                "fortune_power", "ғᴏʀᴛᴜɴᴇ ᴘᴏᴡᴇʀ",
                Tier.GOLD, AbilityType.PICKAXE,
                30, 35, "ᴍᴇɴɪɴɢᴋᴀᴛᴋᴀɴ ᴋᴇᴜɴᴛᴜɴɢᴀɴ ᴛᴀᴍʙᴀɴɢ."
        );

        register(
                "mining_frenzy", "ᴍɪɴɪɴɢ ғʀᴇɴᴢʏ",
                Tier.IRON, AbilityType.PICKAXE,
                35, 40, "ᴍᴇᴍʙᴇʀɪᴋᴀɴ ᴋᴇᴄᴇᴘᴀᴛᴀɴ ᴛᴀᴍʙᴀɴɢ."
        );

        register(
                "vein_mining", "ᴠᴇɪɴ ᴍɪɴɪɴɢ",
                Tier.DIAMOND, AbilityType.PICKAXE,
                40, 45, "ᴍᴇɴᴀᴍʙᴀɴɢ ᴠᴇɪɴ ʙɪᴊɪʜ ᴛᴀᴍʙᴀɴɢ."
        );

        register(
                "nether_explosion", "ɴᴇᴛʜᴇʀ ᴇxᴘʟᴏѕɪᴏɴ",
                Tier.NETHERITE, AbilityType.PICKAXE,
                50, 60, "ᴍᴇʟᴇᴘᴀѕᴋᴀɴ ᴇɴᴇʀɢɪ ɴᴇᴛʜᴇʀ."
        );

        // AXE

        register(
                "nature_chop", "ɴᴀᴛᴜʀᴇ ᴄʜᴏᴘ",
                Tier.WOOD, AbilityType.AXE,
                15, 20, "ᴍᴇɴᴇʙᴀɴɢ ᴅᴇɴɢᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴀʟᴀᴍ."
        );

        register(
                "tree_feller", "ᴛʀᴇᴇ ғᴇʟʟᴇʀ",
                Tier.STONE, AbilityType.AXE,
                20, 25, "ᴍᴇᴍᴜᴅᴀʜᴋᴀɴ ᴘᴇɴᴇʙᴀɴɢᴀɴ ᴘᴏʜᴏɴ."
        );

        register(
                "lightning_chop", "ʟɪɢʜᴛɴɪɴɢ ᴄʜᴏᴘ",
                Tier.COPPER, AbilityType.AXE,
                25, 30, "ᴍᴇɴɢɢᴜɴᴀᴋᴀɴ ᴇɴᴇʀɢɪ ᴘᴇᴛɪʀ."
        );

        register(
                "golden_chop", "ɢᴏʟᴅᴇɴ ᴄʜᴏᴘ",
                Tier.GOLD, AbilityType.AXE,
                30, 35, "ᴍᴇɴɪɴɢᴋᴀᴛᴋᴀɴ ʜᴀѕɪʟ ᴛᴇʙᴀɴɢᴀɴ."
        );

        register(
                "heavy_chop", "ʜᴇᴀᴠʏ ᴄʜᴏᴘ",
                Tier.IRON, AbilityType.AXE,
                35, 40, "ᴛᴇʙᴀɴɢᴀɴ ᴅᴇɴɢᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ʙᴇѕᴀʀ."
        );

        register(
                "arcane_feller", "ᴀʀᴄᴀɴᴇ ғᴇʟʟᴇʀ",
                Tier.DIAMOND, AbilityType.AXE,
                40, 45, "ᴍᴇɴɢɢᴜɴᴀᴋᴀɴ ᴇɴᴇʀɢɪ ᴀʀᴄᴀɴᴇ."
        );

        register(
                "infernal_cleave", "ɪɴғᴇʀɴᴀʟ ᴄʟᴇᴀᴠᴇ",
                Tier.NETHERITE, AbilityType.AXE,
                50, 60, "ᴛᴇʙᴀɴɢᴀɴ ᴅᴀʀɪ ᴋᴇᴋᴜᴀᴛᴀɴ ɴᴇᴛʜᴇʀ."
        );

        // SHOVEL

        register(
                "nature_dig", "ɴᴀᴛᴜʀᴇ ᴅɪɢ",
                Tier.WOOD, AbilityType.SHOVEL,
                15, 20, "ᴍᴇɴɢɢᴀʟɪ ᴅᴇɴɢᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴀʟᴀᴍ."
        );

        register(
                "earth_break", "ᴇᴀʀᴛʜ ʙʀᴇᴀᴋ",
                Tier.STONE, AbilityType.SHOVEL,
                20, 25, "ᴍᴇᴍʙᴇʟᴀʜ ᴛᴀɴᴀʜ ᴅᴇɴɢᴀɴ ᴄᴇᴘᴀᴛ."
        );

        register(
                "thunder_dig", "ᴛʜᴜɴᴅᴇʀ ᴅɪɢ",
                Tier.COPPER, AbilityType.SHOVEL,
                25, 30, "ᴍᴇɴɢɢᴜɴᴀᴋᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴘᴇᴛɪʀ."
        );

        register(
                "golden_excavation", "ɢᴏʟᴅᴇɴ ᴇxᴄᴀᴠᴀᴛɪᴏɴ",
                Tier.GOLD, AbilityType.SHOVEL,
                30, 35, "ᴍᴇɴɪɴɢᴋᴀᴛᴋᴀɴ ʜᴀѕɪʟ ɢᴀʟɪᴀɴ."
        );

        register(
                "earth_breaker", "ᴇᴀʀᴛʜ ʙʀᴇᴀᴋᴇʀ",
                Tier.IRON, AbilityType.SHOVEL,
                35, 40, "ᴍᴇᴍʙᴜᴋᴀ ᴀʀᴇᴀ ɢᴀʟɪᴀɴ ʟᴇʙɪʜ ʟᴜᴀѕ."
        );

        register(
                "arcane_excavation", "ᴀʀᴄᴀɴᴇ ᴇxᴄᴀᴠᴀᴛɪᴏɴ",
                Tier.DIAMOND, AbilityType.SHOVEL,
                40, 45, "ɢᴀʟɪᴀɴ ᴅᴇɴɢᴀɴ ᴇɴᴇʀɢɪ ᴀʀᴄᴀɴᴇ."
        );

        register(
                "cataclysm_dig", "ᴄᴀᴛᴀᴄʟʏѕᴍ ᴅɪɢ",
                Tier.NETHERITE, AbilityType.SHOVEL,
                50, 60, "ᴍᴇɴɢʜᴀѕɪʟᴋᴀɴ ᴅᴀᴍᴘᴀᴋ ɢᴀʟɪᴀɴ ʙᴇѕᴀʀ."
        );

        // HOE

        register(
                "nature_harvest", "ɴᴀᴛᴜʀᴇ ʜᴀʀᴠᴇѕᴛ",
                Tier.WOOD, AbilityType.HOE,
                15, 20, "ᴘᴀɴᴇɴ ᴅᴇɴɢᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴀʟᴀᴍ."
        );

        register(
                "earth_harvest", "ᴇᴀʀᴛʜ ʜᴀʀᴠᴇѕᴛ",
                Tier.STONE, AbilityType.HOE,
                20, 25, "ᴍᴇɴɪɴɢᴋᴀᴛᴋᴀɴ ʜᴀѕɪʟ ᴘᴀɴᴇɴ."
        );

        register(
                "thunder_harvest", "ᴛʜᴜɴᴅᴇʀ ʜᴀʀᴠᴇѕᴛ",
                Tier.COPPER, AbilityType.HOE,
                25, 30, "ᴘᴀɴᴇɴ ᴅᴇɴɢᴀɴ ᴇɴᴇʀɢɪ ᴘᴇᴛɪʀ."
        );

        register(
                "golden_harvest", "ɢᴏʟᴅᴇɴ ʜᴀʀᴠᴇѕᴛ",
                Tier.GOLD, AbilityType.HOE,
                30, 35, "ᴍᴇᴍʙᴇʀɪᴋᴀɴ ʜᴀѕɪʟ ᴘᴀɴᴇɴ ʟᴇʙɪʜ ʙᴀɴʏᴀᴋ."
        );

        register(
                "harvest_boost", "ʜᴀʀᴠᴇѕᴛ ʙᴏᴏѕᴛ",
                Tier.IRON, AbilityType.HOE,
                35, 40, "ᴍᴇᴍᴘᴇʀᴄᴇᴘᴀᴛ ᴘᴀɴᴇɴ."
        );

        register(
                "nature_blessing", "ɴᴀᴛᴜʀᴇ ʙʟᴇѕѕɪɴɢ",
                Tier.DIAMOND, AbilityType.HOE,
                40, 45, "ᴍᴇᴍʙᴇʀɪᴋᴀɴ ʙᴇʀᴋᴀᴛ ᴀʟᴀᴍ ᴘᴀᴅᴀ ᴘᴀɴᴇɴ."
        );

        register(
                "eternal_harvest", "ᴇᴛᴇʀɴᴀʟ ʜᴀʀᴠᴇѕᴛ",
                Tier.NETHERITE, AbilityType.HOE,
                50, 60, "ᴘᴀɴᴇɴ ᴅᴇɴɢᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴍᴀᴋѕɪᴍᴀʟ."
        );

        // SWORD

        register(
                "nature_strike", "ɴᴀᴛᴜʀᴇ ѕᴛʀɪᴋᴇ",
                Tier.WOOD, AbilityType.SWORD,
                15, 20, "ѕᴇʀᴀɴɢᴀɴ ᴅᴇɴɢᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴀʟᴀᴍ."
        );

        register(
                "earth_strike", "ᴇᴀʀᴛʜ ѕᴛʀɪᴋᴇ",
                Tier.STONE, AbilityType.SWORD,
                20, 25, "ѕᴇʀᴀɴɢᴀɴ ᴅᴇɴɢᴀɴ ᴇɴᴇʀɢɪ ᴛᴀɴᴀʜ."
        );

        register(
                "thunder_strike", "ᴛʜᴜɴᴅᴇʀ ѕᴛʀɪᴋᴇ",
                Tier.COPPER, AbilityType.SWORD,
                25, 30, "ѕᴇʀᴀɴɢᴀɴ ᴅᴇɴɢᴀɴ ᴘᴇᴛɪʀ."
        );

        register(
                "golden_slash", "ɢᴏʟᴅᴇɴ ѕʟᴀѕʜ",
                Tier.GOLD, AbilityType.SWORD,
                30, 35, "ᴛᴇʙᴀѕᴀɴ ᴅᴇɴɢᴀɴ ᴇɴᴇʀɢɪ ᴇᴍᴀѕ."
        );

        register(
                "guardian_strike", "ɢᴜᴀʀᴅɪᴀɴ ѕᴛʀɪᴋᴇ",
                Tier.IRON, AbilityType.SWORD,
                35, 40, "ѕᴇʀᴀɴɢᴀɴ ᴅᴇɴɢᴀɴ ᴋᴇᴋᴜᴀᴛᴀɴ ᴘᴇʟɪɴᴅᴜɴɢ."
        );

        register(
                "arcane_burst", "ᴀʀᴄᴀɴᴇ ʙᴜʀѕᴛ",
                Tier.DIAMOND, AbilityType.SWORD,
                40, 45, "ᴍᴇʟᴇᴘᴀѕᴋᴀɴ ʟᴇᴅᴀᴋᴀɴ ᴇɴᴇʀɢɪ ᴀʀᴄᴀɴᴇ."
        );

        register(
                "infernal_execution", "ɪɴғᴇʀɴᴀʟ ᴇxᴇᴄᴜᴛɪᴏɴ",
                Tier.NETHERITE, AbilityType.SWORD,
                50, 60, "ѕᴇʀᴀɴɢᴀɴ ᴅᴀʀɪ ᴋᴇᴋᴜᴀᴛᴀɴ ɴᴇᴛʜᴇʀ."
        );
    }

    private void register(
            String id,
            String name,
            Tier tier,
            AbilityType type,
            int manaCost,
            int cooldownSeconds,
            String description
    ) {
        abilities.add(new Ability(
                id,
                name,
                tier,
                type,
                manaCost,
                cooldownSeconds,
                description
        ));
    }

    public List<Ability> getAllAbilities() {
        return Collections.unmodifiableList(abilities);
    }

    public List<Ability> getAbilities(AbilityType type) {
        List<Ability> result = new ArrayList<>();

        for (Ability ability : abilities) {
            if (ability.getType() == type) {
                result.add(ability);
            }
        }

        return Collections.unmodifiableList(result);
    }

    public List<Ability> getUnlockedAbilities(int playerLevel) {
        List<Ability> result = new ArrayList<>();

        for (Ability ability : abilities) {
            if (ability.isUnlocked(playerLevel)) {
                result.add(ability);
            }
        }

        return Collections.unmodifiableList(result);
    }

    public Ability getAbility(AbilityType type, Tier tier) {
        for (Ability ability : abilities) {
            if (ability.getType() == type &&
                    ability.getTier() == tier) {
                return ability;
            }
        }

        return null;
    }

    public Ability getAbility(String id) {
        for (Ability ability : abilities) {
            if (ability.getId().equalsIgnoreCase(id)) {
                return ability;
            }
        }

        return null;
    }

    public AbilityCooldown getCooldown() {
        return cooldown;
    }

    public int getAbilityCount() {
        return abilities.size();
    }
}
