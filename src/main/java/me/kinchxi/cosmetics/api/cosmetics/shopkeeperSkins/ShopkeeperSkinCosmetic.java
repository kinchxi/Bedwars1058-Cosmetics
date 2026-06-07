package me.kinchxi.cosmetics.api.cosmetics.shopkeeperSkins;

import java.util.LinkedList;
import java.util.logging.Level;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.Cosmetic;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticType;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;

public abstract class ShopkeeperSkinCosmetic
extends Cosmetic {
    private static final LinkedList<ShopkeeperSkinCosmetic> shopkeeperSkins = new LinkedList();

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.SHOPKEEPER_SKIN;
    }

    public abstract void spawn(Location var1, Location var2);

    public abstract NPC getShop();

    public abstract NPC getUpgrades();

    public static void register(ShopkeeperSkinCosmetic skin) {
        shopkeeperSkins.add(skin);
        Cosmetics.getLog().log(Level.INFO, "Shopkeeper Skin: " + skin.getDisplayName() + " loaded.");
    }

    public static ShopkeeperSkinCosmetic getById(int id) {
        return shopkeeperSkins.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public static LinkedList<ShopkeeperSkinCosmetic> getShopkeeperSkins() {
        return shopkeeperSkins;
    }
}
