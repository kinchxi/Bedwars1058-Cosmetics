package me.kinchxi.cosmetics.menu.menus.cosmetics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticType;
import me.kinchxi.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import me.kinchxi.cosmetics.api.database.PlayerData;
import me.kinchxi.cosmetics.menu.CosmeticMenu;
import me.kinchxi.cosmetics.menu.menus.ConfirmPurchaseMenu;
import me.kinchxi.cosmetics.support.vault.VaultSupport;
import me.kinchxi.cosmetics.util.ItemBuilder;
import me.kinchxi.cosmetics.util.NBTItem;
import me.kinchxi.cosmetics.util.TextUtil;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ProjectileTrailsMenu
extends CosmeticMenu {
    private final PlayerData playerData;

    public ProjectileTrailsMenu(Player player) {
        super(player);
        this.playerData = Cosmetics.getPlayerData(player);
    }

    @Override
    public String getMenuName() {
        return "Projectile Trails";
    }

    @Override
    public int getSlots() {
        return 54;
    }

    @Override
    public void handleMenu(InventoryClickEvent e) {
        this.handlePaginate(e);
        ItemStack item = e.getCurrentItem();
        NBTItem nbtItem = new NBTItem(item);
        if (!nbtItem.hasKey("id")) {
            return;
        }
        int id = nbtItem.getInteger("id");
        ProjectileTrailCosmetic effect = ProjectileTrailCosmetic.getById(id);
        if (this.playerData.hasEffect(CosmeticType.PROJECTILE_TRAIL.getId(), id) || id == -1 || id == 0) {
            if (this.playerData.isSelected(CosmeticType.PROJECTILE_TRAIL.getId(), id)) {
                return;
            }
            this.playerData.setSelectedCosmetic(CosmeticType.PROJECTILE_TRAIL.getId(), id);
            String displayName = id == -1 || id == 0 ? item.getItemMeta().getDisplayName() : effect.getDisplayName();
            this.player.sendMessage(TextUtil.colorize("&6You Selected &a{cosmetic}&6!".replace("{cosmetic}", displayName)));
            this.player.playSound(this.player.getLocation(), Sound.NOTE_PLING, 1.0f, 2.0f);
            this.setMenuItems();
            return;
        }
        if (VaultSupport.getEconomy().getBalance((OfflinePlayer)this.player) < (double)effect.getPrice()) {
            this.player.sendMessage(TextUtil.colorize("&cYou don't have enough coins!"));
            this.player.playSound(this.player.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0f, 1.0f);
            return;
        }
        new ConfirmPurchaseMenu(this.player, effect, this.page).open();
    }

    @Override
    public List<ItemStack> getItems() {
        ArrayList<ItemStack> itemStacks = new ArrayList<ItemStack>(Arrays.asList(new ItemBuilder(Material.BARRIER).setDisplayName("&aNone").setLore(this.getLore(-1)).addTag("id", -1).build(), new ItemBuilder(Material.ENDER_CHEST).setDisplayName("&aRandom Projectile Trail").setLore(this.getLore(0)).addTag("id", 0).build()));
        ProjectileTrailCosmetic.getProjectileTrails().forEach(c -> itemStacks.add(this.getItem(c.getId())));
        return itemStacks;
    }

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.PROJECTILE_TRAIL;
    }

    @Override
    public void setMenuItems() {
        this.addMenuBorder();
        this.addItems();
    }

    public ItemStack getItem(int id) {
        ProjectileTrailCosmetic effect = ProjectileTrailCosmetic.getById(id);
        return new ItemBuilder(effect.getIcon()).setDisplayName(this.getDisplayName(effect.getId())).setLore(this.getLore(effect.getId())).addTag("id", effect.getId()).build();
    }

    public String getDisplayName(int id) {
        ProjectileTrailCosmetic effect = ProjectileTrailCosmetic.getById(id);
        String color = this.playerData.hasEffect(CosmeticType.PROJECTILE_TRAIL.getId(), id) || VaultSupport.getEconomy().getBalance((OfflinePlayer)this.player) >= (double)effect.getPrice() ? "&a" : "&c";
        return color + effect.getDisplayName();
    }

    public List<String> getLore(int id) {
        ProjectileTrailCosmetic effect = ProjectileTrailCosmetic.getById(id);
        ArrayList<String> lore = new ArrayList<String>();
        if (id != 0) {
            lore.add("&8Projectile Trail");
        }
        lore.add("");
        switch (id) {
            case -1: {
                lore.addAll(Arrays.asList("&7Selecting this option disables", "&7your Projectile Trail."));
                break;
            }
            case 0: {
                lore.add("&7Use a random Projectile Trail!");
                break;
            }
            default: {
                lore.addAll(effect.getDescription());
            }
        }
        lore.add("");
        if (id > 0) {
            lore.add("&7Rarity: " + effect.getCosmeticRarity().getDisplayName());
        }
        if (id == -1 || id == 0) {
            if (id == this.playerData.getSelectedCosmetic(CosmeticType.PROJECTILE_TRAIL.getId())) {
                lore.add("&aSELECTED!");
            } else {
                lore.add("&eClick to select!");
            }
        } else if (effect.getId() == this.playerData.getSelectedCosmetic(CosmeticType.PROJECTILE_TRAIL.getId())) {
            lore.addAll(Arrays.asList("", "&aSELECTED!"));
        } else if (this.playerData.hasEffect(CosmeticType.PROJECTILE_TRAIL.getId(), id)) {
            lore.addAll(Arrays.asList("", "&eClick to select!"));
        } else {
            lore.addAll(Arrays.asList(String.format("&7Cost: &6%s", effect.getFormattedPrice()), "", VaultSupport.getEconomy().getBalance((OfflinePlayer)this.player) >= (double)effect.getPrice() ? "&eClick to purchase!" : "&cYou don't have enough coins!"));
        }
        return lore;
    }
}
