package me.marwan.cagepet;

import org.bukkit.entity.Player;
import java.util.HashSet;
import java.util.UUID;

public class CageManager {
    public static HashSet<UUID> cagedPlayers = new HashSet<>();

    public static void cage(Player p) { cagedPlayers.add(p.getUniqueId()); }
    public static void uncage(Player p) { cagedPlayers.remove(p.getUniqueId()); }
    public static boolean isCaged(Player p) { return cagedPlayers.contains(p.getUniqueId()); }
}