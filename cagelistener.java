package me.marwan.cagepet;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class CageListener implements Listener {

    @EventHandler
    public void onRightClick(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof Player target)) return;
        Player player = event.getPlayer();

        if (!player.getInventory().getItemInMainHand().isSimilar(CagePet.getCageItem())) return;

        event.setCancelled(true);

        if (CageManager.isCaged(target)) {
            player.sendMessage("§cاللاعب مسجون بالفعل!");
            return;
        }

        CageManager.cage(target);
        target.sendMessage("§cتم حبسك في قفص!");
        player.sendMessage("§aحبست اللاعب بنجاح");

        // ActionBar
        target.sendActionBar("§cأنت مسجون | §eCage Level: §a" + LevelManager.getLevel(player));

        // بناء القفص
        buildCage(target.getLocation());

        // مدة السجن
        int time = 5 + LevelManager.getLevel(player) / 3;

        new BukkitRunnable() {
            @Override
            public void run() {
                removeCage(target.getLocation());
                CageManager.uncage(target);
                target.sendMessage("§aتم فك القفص!");
                if (LevelManager.getLevel(player) < 100) LevelManager.addLevel(player);
            }
        }.runTaskLater(Bukkit.getPlugin(CagePet.class), 20L * time);
    }

    private void buildCage(Location l) {
        for (int x = -1; x <= 1; x++) {
            for (int y = 0; y <= 2; y++) {
                for (int z = -1; z <= 1; z++) {
                    Location blockLoc = l.clone().add(x, y, z);
                    if (y == 2) blockLoc.getBlock().setType(Material.IRON_BARS);
                    else if (Math.abs(x) == 1 || Math.abs(z) == 1) {
                        if (Math.abs(x) == 1 && Math.abs(z) == 1) blockLoc.getBlock().setType(Material.OBSIDIAN);
                        else blockLoc.getBlock().setType(Material.IRON_BARS);
                    }
                }
            }
        }
    }

    private void removeCage(Location l) {
        for (int x = -1; x <= 1; x++) {
            for (int y = 0; y <= 2; y++) {
                for (int z = -1; z <= 1; z++) {
                    l.clone().add(x, y, z).getBlock().setType(Material.AIR);
                }
            }
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        if (CageManager.isCaged(e.getPlayer())) {
            e.setCancelled(true);
            e.getPlayer().sendMessage("§cلا يمكنك كسر القفص أثناء السجن!");
        }
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent e) {
        if (CageManager.isCaged(e.getPlayer())) {
            e.setCancelled(true);
            e.getPlayer().sendMessage("§cلا يمكنك استخدام الأوامر أثناء السجن!");
        }
    }
}