package me.kinchxi.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import me.kinchxi.cosmetics.util.MathUtil;
import me.kinchxi.cosmetics.util.ParticleBuilder;
import me.kinchxi.cosmetics.util.SkullUtil;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

public class LadyBugEffect
extends BedDestroyCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjBmNDI4OGFlMDhhMzhkMmFiOWNmMzQzMTQxNjQ3ZTRmM2JlMTZjNWE5MjdlNzIyNGEzYjFkZWNhY2ZmMjU5In19fQ==";

    @Override
    public String getDisplayName() {
        return "Lady Bug";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays a Lady Bug Bed", "&7Destroy when you break a bed.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjBmNDI4OGFlMDhhMzhkMmFiOWNmMzQzMTQxNjQ3ZTRmM2JlMTZjNWE5MjdlNzIyNGEzYjFkZWNhY2ZmMjU5In19fQ==");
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
        return 17;
    }

    @Override
    public void runEffect(Location bedLocation) {
        for (int i = 0; i < 5; ++i) {
            this.spawn(bedLocation.clone().add(MathUtil.getNegative(2, 6), (double)MathUtil.getRandom(2, 6), MathUtil.getNegative(2, 6)));
        }
    }

    public void spawn(Location location) {
        final Bat bat = (Bat)location.getWorld().spawn(location, Bat.class);
        bat.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0, false, false), true);
        final ArmorStand stand = (ArmorStand)location.getWorld().spawn(location, ArmorStand.class);
        stand.setVisible(false);
        stand.setGravity(false);
        stand.setHelmet(this.getIcon());
        bat.setPassenger((Entity)stand);
        new BukkitRunnable(){
            int i = 50;

            public void run() {
                if (this.i <= 0) {
                    this.cancel();
                    stand.remove();
                    bat.remove();
                    return;
                }
                new ParticleBuilder(stand.getLocation().clone().add(0.0, 1.5, 0.0), EnumParticle.REDSTONE).play();
                --this.i;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 2L);
    }
}
