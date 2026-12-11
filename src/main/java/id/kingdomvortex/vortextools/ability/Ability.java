
package id.kingdomvortex.vortextools.ability;

import id.kingdomvortex.vortextools.level.Tier;

public class Ability {

    private final String id;
    private final String name;
    private final Tier tier;
    private final AbilityType type;
    private final int manaCost;
    private final int cooldownSeconds;
    private final String description;

    public Ability(
            String id,
            String name,
            Tier tier,
            AbilityType type,
            int manaCost,
            int cooldownSeconds,
            String description
    ) {
        this.id = id;
        this.name = name;
        this.tier = tier;
        this.type = type;
        this.manaCost = manaCost;
        this.cooldownSeconds = cooldownSeconds;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Tier getTier() {
        return tier;
    }

    public AbilityType getType() {
        return type;
    }

    public int getManaCost() {
        return manaCost;
    }

    public int getCooldownSeconds() {
        return cooldownSeconds;
    }

    public String getDescription() {
        return description;
    }

    public int getRequiredLevel() {
        return tier.getMinimumLevel();
    }

    public boolean isUnlocked(int playerLevel) {
        return playerLevel >= getRequiredLevel();
    }
}
