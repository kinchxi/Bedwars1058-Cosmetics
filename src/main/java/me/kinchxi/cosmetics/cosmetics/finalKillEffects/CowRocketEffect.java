package me.kinchxi.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import me.kinchxi.cosmetics.util.InstantFirework;
import me.kinchxi.cosmetics.util.Misc;
import me.kinchxi.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class CowRocketEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Cow Rocket";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Kill an enemy will launch a", "&7cow over the moon.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.COOKED_BEEF);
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
        return 41;
    }

    @Override
    public void runEffect(final Location location) {
        location.add(0.0, 2.0, 0.0);
        final Entity entity = location.getWorld().spawnEntity(location, EntityType.MUSHROOM_COW);
        Misc.noAI(entity);
        entity.setVelocity(new Vector(0, 0, 0));
        entity.setCustomNameVisible(false);
        new BukkitRunnable(){
            int y = 0;
            float pitch = 0.5f;

            public void run() {
                if (this.y == 30) {
                    this.cancel();
                    new InstantFirework(FireworkEffect.builder().withColor(Color.BLACK).with(FireworkEffect.Type.BALL_LARGE).build(), entity.getLocation());
                    entity.remove();
                    return;
                }
                entity.teleport(entity.getLocation().add(0.0, (double)this.y / 10.0, 0.0));
                if (this.y % 2 == 0) {
                    new ParticleBuilder(entity.getLocation(), EnumParticle.LAVA).setCount(5).play();
                    location.getWorld().playSound(location, Sound.ITEM_PICKUP, 1.0f, this.pitch);
                    this.pitch += 0.1f;
                }
                ++this.y;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 1L);
    }
}
