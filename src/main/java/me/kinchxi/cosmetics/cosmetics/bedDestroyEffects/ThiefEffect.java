package me.kinchxi.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import me.kinchxi.cosmetics.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.MaterialData;
import org.bukkit.plugin.Plugin;

public class ThiefEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Thief";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Thief Bed Destroy", "&7when you break a bed.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.ENDER_PEARL).addTag("id", this.getId()).build();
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
        return 9;
    }

    @Override
    public void runEffect(Location bedLocation) {
        bedLocation.add(2.0, 0.0, 2.0);
        Enderman enderman = (Enderman)bedLocation.getWorld().spawnEntity(bedLocation, EntityType.ENDERMAN);
        enderman.setCarriedMaterial(new MaterialData(Material.BED_BLOCK));
        enderman.setCanPickupItems(false);
        enderman.setCustomNameVisible(false);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> ((Enderman)enderman).remove(), 60L);
    }
}
