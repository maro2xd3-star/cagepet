package me.marwan.cagepet;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.UUID;

public class CagePet extends JavaPlugin {

    private static ItemStack cageItem;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        LevelManager.setup(this);

        createCageItem();
        Bukkit.getPluginManager().registerEvents(new CageListener(), this);
        getCommand("cage").setExecutor(new CageCommand());

        getLogger().info("CagePet Enabled!");
    }

    public static ItemStack getCageItem() {
        return cageItem;
    }

    private void createCageItem() {
        cageItem = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) cageItem.getItemMeta();

        meta.setDisplayName("§cCage Pet §7[§eLevel 1§7]");
        meta.setLore(Arrays.asList("§7كليك يمين على لاعب", "§7لسجنه داخل قفص"));

        // Base64 Texture الخاص بالصورة
        GameProfile profile = new GameProfile(UUID.randomUUID(), null);
        profile.getProperties().put("textures",
                new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWJhZGYwMDU3NTdlZjRhNGM2NGFkYmE1MmMwN2Q5ZjVhODhjY2YxMTRiOWRkMDk5YmRhNzVmNWQyZGE1YjIxNyJ9fX0="));

        try {
            Field field = meta.getClass().getDeclaredField("profile");
            field.setAccessible(true);
            field.set(meta, profile);
        } catch (Exception e) {
            e.printStackTrace();
        }

        cageItem.setItemMeta(meta);
    }
}