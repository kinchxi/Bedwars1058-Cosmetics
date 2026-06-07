package me.kinchxi.cosmetics.cosmetics.projectileTrails;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import me.kinchxi.cosmetics.util.ParticleBuilder;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class BlueDustProjectile
extends ProjectileTrailCosmetic {
    @Override
    public String getDisplayName() {
        return "Blue Dust";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Blue Dust Projectile", "&7Trail.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.INK_SACK, 1, (short)4);
    }

    @Override
    public int getPrice() {
        return 10000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 9;
    }

    @Override
    public void runParticleEffect(Location loc) {
        ParticleBuilder.playColoredDust(loc, Color.fromRGB((int)5, (int)1, (int)128));
    }
}
