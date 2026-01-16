package me.marwan.cagepet;

import org.bukkit.entity.Player;

public class LevelManager {

    private static CagePet plugin;

    public static void setup(CagePet pl) { plugin = pl; }

    public static int getLevel(Player player) {
        return plugin.getConfig().getInt("players." + player.getUniqueId(), 1);
    }

    public static void addLevel(Player player) {
        int lvl = getLevel(player);
        if (lvl < 100) {
            plugin.getConfig().set("players." + player.getUniqueId(), lvl + 1);
            plugin.saveConfig();
        }
    }

    public static void setLevel(Player player, int lvl) {
        if (lvl < 1) lvl = 1;
        if (lvl > 100) lvl = 100;
        plugin.getConfig().set("players." + player.getUniqueId(), lvl);
        plugin.saveConfig();
    }
}