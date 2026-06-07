package me.kinchxi.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import me.kinchxi.cosmetics.util.ItemBuilder;
import me.kinchxi.cosmetics.util.MathUtil;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class ToyStickDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Toy Stick";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7This humble baton sold at", "&7'Sticks R Us' is actually a", "&7magic wand. Also, it blows up", "&7islands.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.STICK);
    }

    @Override
    public int getPrice() {
        return 50000;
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
    public void runEffect(Player player) {
        ItemStack item = new ItemBuilder(Material.STICK).setDisplayName("&bToy Stick &7(Click Block)").setLore("&7Click a block to make", "&7amazing explosion!", "", "&7Right/Left click to use!").addTag("data", "ToyStickDance").build();
        player.getInventory().setItemInHand(item);
    }

    public static void animateBlock(Block b) {
        if (b == null) {
            return;
        }
        FallingBlock fb = b.getWorld().spawnFallingBlock(b.getLocation().add(0.0, 1.0, 0.0), b.getType(), b.getData());
        fb.setDropItem(false);
        b.setType(Material.AIR);
        fb.setVelocity(new Vector(MathUtil.getNegative(1.0, 2.0), 0.5, MathUtil.getNegative(1.0, 2.0)));
    }
}
