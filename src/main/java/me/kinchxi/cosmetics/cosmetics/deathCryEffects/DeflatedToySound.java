package me.kinchxi.cosmetics.cosmetics.deathCryEffects;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import me.kinchxi.cosmetics.util.ItemBuilder;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class DeflatedToySound
extends DeathCryEffect {
    @Override
    public String getDisplayName() {
        return "Deflated Toy";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Deflated Toy", "&7Death Cry when you die.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.RAW_FISH).setData(3).build();
    }

    @Override
    public int getPrice() {
        return 5000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.COMMON;
    }

    @Override
    public int getId() {
        return 2;
    }

    @Override
    public void runSound(Location location) {
        location.getWorld().playSound(location, Sound.BAT_DEATH, 1.0f, 0.0f);
    }

    @Override
    public void runPreview(Player player) {
        player.playSound(player.getLocation(), Sound.BAT_DEATH, 1.0f, 0.0f);
    }
}
