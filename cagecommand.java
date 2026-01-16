package me.marwan.cagepet;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class CageCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!sender.hasPermission("cage.admin")) {
            sender.sendMessage("§cليس لديك صلاحية!");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("§e/cage give <player>");
            sender.sendMessage("§e/cage upgrade <player> <amount>");
            sender.sendMessage("§e/cage set <player> <level>");
            return true;
        }

        if (args[0].equalsIgnoreCase("give") && args.length == 2) {
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) return true;

            ItemStack item = CagePet.getCageItem().clone();
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName("§cCage Pet §7[§eLevel " + LevelManager.getLevel(target) + "§7]");
            item.setItemMeta(meta);

            target.getInventory().addItem(item);
            sender.sendMessage("§aتم إعطاء Cage Pet للاعب " + target.getName());
        }

        if (args[0].equalsIgnoreCase("upgrade") && args.length == 3) {
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) return true;

            int amount = Integer.parseInt(args[2]);
            for (int i = 0; i < amount; i++) LevelManager.addLevel(target);

            sender.sendMessage("§aتم ترقية اللاعب " + target.getName());
            target.sendMessage("§eتم ترقية Cage Pet Level!");
        }

        if (args[0].equalsIgnoreCase("set") && args.length == 3) {
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) return true;

            int lvl = Integer.parseInt(args[2]);
            LevelManager.setLevel(target, lvl);

            sender.sendMessage("§aتم تعيين Level للاعب " + target.getName());
        }

        return true;
    }
}