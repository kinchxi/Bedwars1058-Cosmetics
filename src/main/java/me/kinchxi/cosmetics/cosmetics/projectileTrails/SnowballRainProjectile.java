package me.kinchxi.cosmetics.cosmetics.projectileTrails;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import me.kinchxi.cosmetics.util.ItemBuilder;
import me.kinchxi.cosmetics.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class SnowballRainProjectile
extends ProjectileTrailCosmetic {
    @Override
    public String getDisplayName() {
        return "Snowball Rain";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Snowball Rain", "&7Projectile Trail.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SNOW_BALL);
    }

    @Override
    public int getPrice() {
        return 75000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 21;
    }

    @Override
    public void runParticleEffect(Location loc) {
        Item i = loc.getWorld().dropItem(loc, new ItemBuilder(Material.SNOW_BALL).setDisplayName(String.valueOf(System.currentTimeMillis())).build());
        i.setPickupDelay(Integer.MAX_VALUE);
        i.setVelocity(new Vector(MathUtil.getNegative(0.0, 0.1), 0.1, MathUtil.getNegative(0.0, 0.1)));
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> ((Item)i).remove(), 60L);
    }
}
