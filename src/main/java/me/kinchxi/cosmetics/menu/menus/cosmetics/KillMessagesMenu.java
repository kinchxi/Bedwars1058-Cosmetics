package me.kinchxi.cosmetics.menu.menus.cosmetics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticType;
import me.kinchxi.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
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
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class KillMessagesMenu
extends CosmeticMenu {
    private final PlayerData playerData;

    public KillMessagesMenu(Player player) {
        super(player);
        this.playerData = Cosmetics.getPlayerData(player);
    }

    @Override
    public String getMenuName() {
        return "Kill Messages";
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
        KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
        if (e.getClick().equals((Object)ClickType.RIGHT) && id != 0 && id != -1) {
            effect.runPreview(this.player);
            return;
        }
        if (this.playerData.hasEffect(CosmeticType.KILL_MESSAGE.getId(), id) || id == -1 || id == 0) {
            if (this.playerData.isSelected(CosmeticType.KILL_MESSAGE.getId(), id)) {
                return;
            }
            this.playerData.setSelectedCosmetic(CosmeticType.KILL_MESSAGE.getId(), id);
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
        ArrayList<ItemStack> itemStacks = new ArrayList<ItemStack>();
        itemStacks.add(new ItemBuilder(Material.BARRIER).setDisplayName("&aNONE").setLore(this.getLore(-1)).addTag("id", -1).build());
        itemStacks.add(new ItemBuilder(Material.ENDER_CHEST).setDisplayName("&aRandom Kill Message").setLore(this.getLore(0)).addTag("id", 0).build());
        for (int i = 1; i <= 24; ++i) {
            if (KillMessageCosmetic.getById(i) == null) continue;
            itemStacks.add(this.getItem(i));
        }
        return itemStacks;
    }

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.KILL_MESSAGE;
    }

    @Override
    public void setMenuItems() {
        this.addMenuBorder();
        this.addItems();
    }

    public ItemStack getItem(int id) {
        KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
        return new ItemBuilder(effect.getIcon()).setDisplayName(this.getDisplayName(effect.getId())).setLore(this.getLore(effect.getId())).addTag("id", effect.getId()).build();
    }

    public String getDisplayName(int id) {
        KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
        String color = this.playerData.hasEffect(CosmeticType.KILL_MESSAGE.getId(), id) || VaultSupport.getEconomy().getBalance((OfflinePlayer)this.player) >= (double)effect.getPrice() ? "&a" : "&c";
        return color + effect.getDisplayName();
    }

    public List<String> getLore(int id) {
        KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
        ArrayList<String> lore = new ArrayList<String>();
        if (id != 0) {
            lore.add("&8Kill Message");
        }
        lore.add("");
        switch (id) {
            case -1: {
                lore.addAll(Arrays.asList("&7Plays the Default Kill Message", "&7when you kill a player."));
                break;
            }
            case 0: {
                lore.add("&7Use a random Kill Message!");
                break;
            }
            default: {
                lore.addAll(effect.getDescription());
            }
        }
        lore.add("");
        if (id != -1 && id != 0) {
            lore.addAll(Arrays.asList("&eRight-Click to preview!", "", "&7Rarity: " + effect.getCosmeticRarity().getDisplayName()));
        }
        if (id == -1 || id == 0) {
            if (id == this.playerData.getSelectedCosmetic(CosmeticType.KILL_MESSAGE.getId())) {
                lore.add("&aSELECTED!");
            } else {
                lore.add("&eClick to select!");
            }
        } else if (effect.getId() == this.playerData.getSelectedCosmetic(CosmeticType.KILL_MESSAGE.getId())) {
            lore.addAll(Arrays.asList("", "&aSELECTED!"));
        } else if (this.playerData.hasEffect(CosmeticType.KILL_MESSAGE.getId(), id)) {
            lore.addAll(Arrays.asList("", "&eClick to select!"));
        } else {
            lore.addAll(Arrays.asList(String.format("&7Cost: &6%s", effect.getFormattedPrice()), "", VaultSupport.getEconomy().getBalance((OfflinePlayer)this.player) >= (double)effect.getPrice() ? "&eClick to purchase!" : "&cYou don't have enough coins!"));
        }
        return lore;
    }
}
