
package id.kingdomvortex.vortextools.command;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Comparator;

public class VortexCommand implements CommandExecutor {

    private final VortexTools plugin;

    public VortexCommand(VortexTools plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command,
                             String label, String[] args) {

        if (args.length == 0) {

package id.kingdomvortex.vortextools.command;

import id.kingdomvortex.vortextools.VortexTools;
import id.kingdomvortex.vortextools.level.Tier;
import id.kingdomvortex.vortextools.player.PlayerData;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Comparator;

public class VortexCommand implements CommandExecutor {

    private final VortexTools plugin;

    public VortexCommand(VortexTools plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command,
                             String label, String[] args) {

        if (args.length == 0) {
            if (sender instanceof Player player) {
                plugin.getGUIManager().openMain(player);
            } else {
                sender.sendMessage("This command is for players.");
            }
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "level", "stats" -> {
                if (sender instanceof Player player) {
                    showProfile(player);
                }
            }

            case "mana" -> {
                if (sender instanceof Player player) {
                    PlayerData data = plugin.getPlayerData(
                            player.getUniqueId());

                    if (data == null) return true;

                    int max = Tier.fromLevel(
                            data.getLevel()).getMaxMana();

                    sender.sendMessage(plugin.getMessage("mana.status")
                            .replace("{mana}", String.valueOf(data.getMana()))
                            .replace("{max_mana}", String.valueOf(max)));
                }
            }

            case "top" -> showTop(sender);

            case "reload" -> {
                if (!requireAdmin(sender)) return true;

                plugin.reloadConfig();
                sender.sendMessage(plugin.getMessage("general.reload"));
            }

            case "setlevel" -> {
                if (!requireAdmin(sender)) return true;

                if (args.length < 3) {
                    sender.sendMessage(
                            "§c/vtools setlevel <player> <level>");
                    return true;
                }

                Player target = Bukkit.getPlayerExact(args[1]);

                if (target == null) {
                    sender.sendMessage(plugin.getMessage(
                            "general.player-not-found"));
                    return true;
                }

                try {
                    int level = Integer.parseInt(args[2]);

                    plugin.getLevelManager().setLevel(target, level);

                    PlayerData data = plugin.getPlayerData(
                            target.getUniqueId());

                    sender.sendMessage(plugin.getMessage(
                            "admin.setlevel")
                            .replace("{player}", target.getName())
                            .replace("{level}",
                                    String.valueOf(data.getLevel())));

                } catch (NumberFormatException exception) {
                    sender.sendMessage("§cLevel harus berupa angka.");
                }
            }

            case "addxp", "removexp" -> {
                if (!requireAdmin(sender)) return true;

                if (args.length < 3) {
                    sender.sendMessage(
                            "§c/vtools " + args[0]
                                    + " <player> <amount>");
                    return true;
                }

                Player target = Bukkit.getPlayerExact(args[1]);

                if (target == null) {
                    sender.sendMessage(plugin.getMessage(
                            "general.player-not-found"));
                    return true;
                }

                try {
                    long amount = Long.parseLong(args[2]);

                    if (amount <= 0) {
                        sender.sendMessage(
                                "§cJumlah XP harus lebih dari 0.");
                        return true;
                    }

                    PlayerData data = plugin.getPlayerData(
                            target.getUniqueId());

                    if (args[0].equalsIgnoreCase("addxp")) {
                        plugin.getLevelManager().addXp(target, amount);

                        sender.sendMessage(plugin.getMessage(
                                "admin.addxp")
                                .replace("{player}", target.getName())
                                .replace("{amount}",
                                        String.valueOf(amount)));

                    } else {
                        data.setXp(Math.max(
                                0, data.getXp() - amount));

                        int level = plugin.getLevelManager()
                                .getLevelFromXp(data.getXp());

                        data.setLevel(level);

                        int maxMana = Tier.fromLevel(level)
                                .getMaxMana();

                        data.setMana(Math.min(
                                data.getMana(), maxMana));

                        plugin.savePlayer(data);

                        sender.sendMessage(plugin.getMessage(
                                "admin.removexp")
                                .replace("{player}", target.getName())
                                .replace("{amount}",
                                        String.valueOf(amount)));
                    }

                } catch (NumberFormatException exception) {
                    sender.sendMessage(
                            "§cJumlah XP harus berupa angka.");
                }
            }

            default -> {
                sender.sendMessage("§bᴠᴏʀᴛᴇxᴛᴏᴏʟs §7- Commands");
                sender.sendMessage("§f/vtools §7- Open GUI");
                sender.sendMessage("§f/vtools level §7- Level");
                sender.sendMessage("§f/vtools mana §7- Mana");
                sender.sendMessage("§f/vtools top §7- Leaderboard");

                if (sender.hasPermission("vortextools.admin")) {
                    sender.sendMessage("§c/vtools reload");
                    sender.sendMessage(
                            "§c/vtools setlevel <player> <level>");
                    sender.sendMessage(
                            "§c/vtools addxp <player> <amount>");
                    sender.sendMessage(
                            "§c/vtools removexp <player> <amount>");
                }
            }
        }

        return true;
    }

    private void showProfile(Player player) {
        PlayerData data = plugin.getPlayerData(player.getUniqueId());
        if (data == null) return;

        Tier tier = Tier.fromLevel(data.getLevel());

        player.sendMessage("§8§m------------------------------");
        player.sendMessage("§b§lᴠᴏʀᴛᴇxᴛᴏᴏʟs §7- §fᴘʀᴏꜰɪʟᴇ");
        player.sendMessage("§7Level: §f" + data.getLevel());
        player.sendMessage("§7Tier: §b" + tier.getDisplayName());
        player.sendMessage("§7Total XP: §f" + data.getXp());
        player.sendMessage("§7Remaining XP: §e"
                + plugin.getLevelManager().getRemainingXp(data));
        player.sendMessage("§7Mana: §b" + data.getMana()
                + "§7/§b" + tier.getMaxMana());
        player.sendMessage("§8§m------------------------------");
    }

    private void showTop(CommandSender sender) {
        var sorted = plugin.getServer().getOnlinePlayers()
                .stream()
                .map(player -> plugin.getPlayerData(
                        player.getUniqueId()))
                .filter(data -> data != null)
                .sorted(Comparator.comparingLong(
                        PlayerData::getXp).reversed())
                .limit(10)
                .toList();

        sender.sendMessage("§8§m-------- §bᴠᴏʀᴛᴇxᴛᴏᴏʟs ᴛᴏᴘ §8§m--------");

        int position = 1;

        for (PlayerData data : sorted) {
            sender.sendMessage("§b#" + position + " §f"
                    + data.getPlayerName()
                    + " §7- §e" + data.getXp() + " XP");
            position++;
        }

        if (sorted.isEmpty()) {
            sender.sendMessage("§7Belum ada data leaderboard.");
        }
    }

    private boolean requireAdmin(CommandSender sender) {
        if (sender.hasPermission("vortextools.admin")) {
            return true;
        }

        sender.sendMessage(plugin.getMessage(
                "general.no-permission"));
        return false;
    }
}
