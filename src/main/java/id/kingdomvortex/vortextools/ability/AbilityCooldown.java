
package id.kingdomvortex.vortextools.ability;

import java.util.UUID;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AbilityCooldown {

    private final Map<String, Long> cooldowns =
            new ConcurrentHashMap<>();

    private String createKey(UUID uuid, String abilityId) {
        return uuid.toString() + ":" + abilityId;
    }

    public boolean isOnCooldown(UUID uuid, Ability ability) {
        return getRemainingMillis(uuid, ability) > 0;
    }

    public long getRemainingMillis(UUID uuid, Ability ability) {
        String key = createKey(uuid, ability.getId());

        Long expireTime = cooldowns.get(key);

        if (expireTime == null) {
            return 0;
        }

        long remaining = expireTime - System.currentTimeMillis();

        if (remaining <= 0) {
            cooldowns.remove(key, expireTime);
            return 0;
        }

        return remaining;
    }

    public long getRemainingSeconds(UUID uuid, Ability ability) {
        long millis = getRemainingMillis(uuid, ability);

        return (millis + 999) / 1000;
    }

    public void startCooldown(UUID uuid, Ability ability) {
        long duration = ability.getCooldownSeconds() * 1000L;

        cooldowns.put(
                createKey(uuid, ability.getId()),
                System.currentTimeMillis() + duration
        );
    }

    public void clearCooldown(UUID uuid, Ability ability) {
        cooldowns.remove(createKey(uuid, ability.getId()));
    }

    public void clearPlayer(UUID uuid) {
        String prefix = uuid.toString() + ":";

        cooldowns.keySet().removeIf(key -> key.startsWith(prefix));
    }

    public void clearAll() {
        cooldowns.clear();
    }
}
