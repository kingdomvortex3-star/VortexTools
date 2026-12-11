
package id.kingdomvortex.vortextools.ability;

public enum AbilityType {

    PICKAXE("ᴘɪᴄᴋᴀxᴇ"),
    AXE("ᴀxᴇ"),
    SHOVEL("ѕʜᴏᴠᴇʟ"),
    HOE("ʜᴏᴇ"),
    SWORD("ѕᴡᴏʀᴅ");

    private final String displayName;

    AbilityType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
