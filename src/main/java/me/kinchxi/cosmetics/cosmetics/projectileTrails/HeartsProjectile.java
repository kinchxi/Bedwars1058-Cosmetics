package me.kinchxi.cosmetics.cosmetics.projectileTrails;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import me.kinchxi.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class HeartsProjectile
extends ProjectileTrailCosmetic {
    @Override
    public String getDisplayName() {
        return "Hearts";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Hearts Projectile", "&7Trail.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.GOLDEN_APPLE);
    }

    @Override
    public int getPrice() {
        return 100000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 26;
    }

    @Override
    public void runParticleEffect(Location loc) {
        new ParticleBuilder(loc, EnumParticle.HEART).play();
    }
}
