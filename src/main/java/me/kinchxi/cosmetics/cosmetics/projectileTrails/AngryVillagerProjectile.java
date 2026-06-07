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

public class AngryVillagerProjectile
extends ProjectileTrailCosmetic {
    @Override
    public String getDisplayName() {
        return "Angry Villager";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Angry Villager", "&7Projectile Trail.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.IRON_SWORD);
    }

    @Override
    public int getPrice() {
        return 25000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 16;
    }

    @Override
    public void runParticleEffect(Location loc) {
        new ParticleBuilder(loc, EnumParticle.VILLAGER_ANGRY).play();
    }
}
