package me.kinchxi.cosmetics.menu.menus;

import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.Cosmetic;
import me.kinchxi.cosmetics.api.database.PlayerData;
import me.kinchxi.cosmetics.menu.CosmeticMenu;
import me.kinchxi.cosmetics.menu.Menu;
import me.kinchxi.cosmetics.support.vault.VaultSupport;
import me.kinchxi.cosmetics.util.ItemBuilder;
import me.kinchxi.cosmetics.util.TextUtil;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

public class ConfirmPurchaseMenu
extends Menu {
    private final Cosmetic type;
    private final int page;

    public ConfirmPurchaseMenu(Player player, Cosmetic type, int page) {
        super(player);
        this.type = type;
        this.page = page;
    }

    @Override
    public String getMenuName() {
        return "&8Confirm";
    }

    @Override
    public int getSlots() {
        return 27;
    }

    @Override
    public void handleMenu(InventoryClickEvent e) {
        if (e.getSlot() == 15) {
            CosmeticMenu.open(this.type.getCosmeticType(), this.player, new int[0]);
        } else if (e.getSlot() == 11) {
            VaultSupport.getEconomy().withdrawPlayer((OfflinePlayer)this.player, (double)this.type.getPrice());
            PlayerData pd = Cosmetics.getPlayerData(this.player);
            pd.addOwnedCosmetic(this.type.getCosmeticType().getId(), this.type.getId());
            pd.setSelectedCosmetic(this.type.getCosmeticType().getId(), this.type.getId());
            CosmeticMenu.open(this.type.getCosmeticType(), this.player, this.page);
            this.player.playSound(this.player.getLocation(), Sound.NOTE_PLING, 1.0f, 2.0f);
            this.player.sendMessage(TextUtil.colorize("&6You Purchased &a{cosmetic}&6!".replace("{cosmetic}", this.type.getDisplayName())));
        }
    }

    @Override
    public void setMenuItems() {
        this.inventory.setItem(11, new ItemBuilder(Material.STAINED_CLAY).setData(5).setDisplayName("&aAccept").setLore("&7Unlock: " + this.type.getCosmeticRarity().getColor() + this.type.getDisplayName(), "&7Cost: &6" + this.type.getFormattedPrice()).build());
        this.inventory.setItem(15, new ItemBuilder(Material.STAINED_CLAY).setData(14).setDisplayName("&cCancel").build());
    }
}
