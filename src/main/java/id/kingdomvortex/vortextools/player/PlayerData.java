
package id.kingdomvortex.vortextools.player;

import java.util.UUID;

public class PlayerData {

    private final UUID uuid;
    private String playerName;
    private int level;
    private long xp;
    private int mana;
    private long oresMined;
    private long abilitiesUsed;

    public PlayerData(UUID uuid, String playerName,
                      int level, long xp, int mana,
                      long oresMined, long abilitiesUsed) {
        this.uuid = uuid;
        this.playerName = playerName;
        this.level = Math.max(1, level);
        this.xp = Math.max(0, xp);
        this.mana = Math.max(0, mana);
        this.oresMined = Math.max(0, oresMined);
        this.abilitiesUsed = Math.max(0, abilitiesUsed);
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = Math.max(1, level);
    }

    public long getXp() {
        return xp;
    }

    public void setXp(long xp) {
        this.xp = Math.max(0, xp);
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = Math.max(0, mana);
    }

    public long getOresMined() {
        return oresMined;
    }

    public void addOreMined() {
        oresMined++;
    }

    public long getAbilitiesUsed() {
        return abilitiesUsed;
    }

    public void addAbilityUsed() {
        abilitiesUsed++;
    }
}
