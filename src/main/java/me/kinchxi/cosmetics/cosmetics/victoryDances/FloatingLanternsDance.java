package me.kinchxi.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import me.kinchxi.cosmetics.util.MathUtil;
import me.kinchxi.cosmetics.util.SkullUtil;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class FloatingLanternsDance
extends VictoryDanceCosmetic {
    final String texture = "";

    @Override
    public String getDisplayName() {
        return "Floating Lanterns";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Spawn floating lanterns to", "&7brighten up the night.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("");
    }

    @Override
    public int getPrice() {
        return 30000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 8;
    }

    @Override
    public void runEffect(Player player) {
        Location loc = player.getLocation().clone();
        for (int i = 0; i < 20; ++i) {
            Bat bat = (Bat)loc.getWorld().spawn(loc.clone().add(MathUtil.getNegative(1.0, 10.0), MathUtil.getRandom(5.0, 15.0), MathUtil.getNegative(1.0, 10.0)), Bat.class);
            bat.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0, false, false), true);
            ArmorStand stand = (ArmorStand)loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
            bat.setPassenger((Entity)stand);
            stand.setVisible(false);
            stand.setGravity(false);
            stand.setHelmet(SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTZlOTM0NjdhM2EwNzkyMjdmNGE3ZDNlYmE3NjE3NTM2ZGE0OTFiYzJmYzZkNzNlZTM5NjhkM2NmMWE2YTUifX19"));
        }
    }
}
