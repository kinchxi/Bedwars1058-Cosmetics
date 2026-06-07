package me.kinchxi.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import me.kinchxi.cosmetics.util.ItemBuilder;
import me.kinchxi.cosmetics.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Pig;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class PigsplosionEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Pigsplosion";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will spawn a", "&7bunch of baby pigs.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.MONSTER_EGG).setData(90).addTag("id", this.getId()).build();
    }

    @Override
    public int getPrice() {
        return 300000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 15;
    }

    @Override
    public void runEffect(Location bedLocation) {
        for (int i = 0; i < 5; ++i) {
            Pig pig = (Pig)bedLocation.getWorld().spawnEntity(bedLocation.clone().add((double)new Random().nextInt(3), 0.0, (double)new Random().nextInt(3)), EntityType.PIG);
            pig.setVelocity(new Vector(MathUtil.getNegative(0.0, 0.2), 0.0, MathUtil.getNegative(0.0, 0.2)));
            pig.setBaby();
            pig.setSaddle(true);
            pig.setCanPickupItems(false);
            pig.setCustomNameVisible(false);
            pig.setRemoveWhenFarAway(true);
            Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> ((Pig)pig).remove(), 80L);
        }
    }
}
