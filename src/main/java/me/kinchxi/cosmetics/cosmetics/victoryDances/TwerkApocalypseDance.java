package me.kinchxi.cosmetics.cosmetics.victoryDances;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import me.kinchxi.cosmetics.util.Cuboid;
import me.kinchxi.cosmetics.util.MathUtil;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class TwerkApocalypseDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Twerk Apocalypse";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Spawn tons more of yourself and", "&7have them twerk");
    }

    @Override
    public ItemStack getIcon() {
        ItemStack boots = new ItemStack(Material.LEATHER_BOOTS);
        LeatherArmorMeta meta = (LeatherArmorMeta)boots.getItemMeta();
        meta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
        meta.setColor(Color.fromRGB((int)255, (int)0, (int)85));
        boots.setItemMeta((ItemMeta)meta);
        return boots;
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
        return 21;
    }

    @Override
    public void runEffect(Player player) {
        Location location = player.getLocation();
        final ArrayList<NPC> npcs = new ArrayList<NPC>();
        List<Block> freeBlocks = this.getFreeBlocks(location);
        for (int i = 0; i < 20; ++i) {
            location.setPitch(0.0f);
            NPC npc = Cosmetics.getNPCRegistry().createNPC(EntityType.PLAYER, player.getPlayerListName());
            Location loc = freeBlocks.get(new Random().nextInt(freeBlocks.size())).getLocation();
            loc.setYaw((float)MathUtil.getRandom(0.0, 360.0));
            npc.spawn(loc);
            npcs.add(npc);
        }
        new BukkitRunnable(){
            int time = 20;

            public void run() {
                if (this.time <= 0) {
                    npcs.forEach(NPC::destroy);
                    npcs.clear();
                    this.cancel();
                    return;
                }
                for (NPC npc : npcs) {
                    if (npc == null) continue;
                    Player p = (Player)npc.getEntity();
                    p.setSneaking(!p.isSneaking());
                }
                --this.time;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 10L);
    }

    public List<Block> getFreeBlocks(Location location) {
        return new Cuboid(location, 20).getAirBlocks().stream().filter(b -> !b.getLocation().clone().subtract(0.0, 0.1, 0.0).getBlock().getType().equals((Object)Material.AIR)).filter(b -> b.getLocation().clone().add(0.0, 1.0, 0.0).getBlock().getType().equals((Object)Material.AIR)).filter(b -> b.getLocation().clone().add(1.0, 0.0, 0.0).getBlock().getType().equals((Object)Material.AIR)).filter(b -> b.getLocation().clone().add(0.0, 0.0, 1.0).getBlock().getType().equals((Object)Material.AIR)).filter(b -> b.getLocation().clone().subtract(1.0, 0.0, 1.0).getBlock().getType().equals((Object)Material.AIR)).filter(b -> b.getLocation().clone().add(1.0, 0.0, 0.0).getBlock().getType().equals((Object)Material.AIR)).filter(b -> b.getLocation().clone().subtract(0.0, 0.0, 1.0).getBlock().getType().equals((Object)Material.AIR)).filter(b -> b.getLocation().clone().subtract(1.0, 0.0, 1.0).getBlock().getType().equals((Object)Material.AIR)).collect(Collectors.toList());
    }
}
