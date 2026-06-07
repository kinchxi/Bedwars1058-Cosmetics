package me.kinchxi.cosmetics.cosmetics.finalKillEffects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import me.kinchxi.cosmetics.util.MathUtil;
import me.kinchxi.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class SnowplosionEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Snowplosion";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Killing an enemy will make them", "&7explode into snowballs,", "&7splattering snow everywhere.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SNOW);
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
        return 38;
    }

    @Override
    public void runEffect(Location location) {
        location.add(0.0, 1.5, 0.0);
        final ArrayList<Item> snowballs = new ArrayList<Item>();
        final ArrayList<Block> blocks = new ArrayList<Block>();
        for (int i = 0; i < 75; ++i) {
            Item snowball = location.getWorld().dropItemNaturally(location, new ItemStack(Material.SNOW_BALL));
            snowball.setPickupDelay(Integer.MAX_VALUE);
            snowball.setVelocity(new Vector(MathUtil.getNegative(0.0, 0.5), MathUtil.getRandom(0.0, 0.7), MathUtil.getNegative(0.0, 0.5)));
            snowballs.add(snowball);
        }
        new BukkitRunnable(){

            public void run() {
                if (snowballs.stream().allMatch(Entity::isDead)) {
                    this.cancel();
                    snowballs.clear();
                    return;
                }
                snowballs.forEach(s -> {
                    if (!s.isDead() && s.isOnGround()) {
                        s.remove();
                        Block block = s.getLocation().getBlock();
                        if (block.getType().equals((Object)Material.AIR)) {
                            block.setType(Material.SNOW);
                            blocks.add(block);
                        }
                    }
                });
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 1L);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> {
            location.getWorld().playSound(location, Sound.DIG_SNOW, 1.0f, 1.0f);
            blocks.forEach(b -> {
                new ParticleBuilder(b.getLocation(), EnumParticle.FIREWORKS_SPARK).setCount(2).setVelocity(0.1f).play();
                b.setType(Material.AIR);
            });
        }, 80L);
    }
}
