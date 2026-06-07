package me.kinchxi.cosmetics.api.cosmetics.spray;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import javax.imageio.ImageIO;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.Cosmetic;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticRarity;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticType;
import com.github.johnnyjayjay.spigotmaps.MapBuilder;
import com.github.johnnyjayjay.spigotmaps.RenderedMap;
import com.github.johnnyjayjay.spigotmaps.rendering.ImageRenderer;
import com.github.johnnyjayjay.spigotmaps.util.ImageTools;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;

public class SprayCosmetic
extends Cosmetic {
    private static final LinkedList<SprayCosmetic> sprayCosmetics = new LinkedList();
    private final int id;
    private final String displayName;
    private final List<String> description;
    private final ItemStack icon;
    private final int price;
    private final CosmeticRarity cosmeticRarity;
    private BufferedImage image;
    private ItemStack map;

    public SprayCosmetic(int id, String displayName, List<String> description, ItemStack icon, int price, CosmeticRarity cosmeticRarity, String image) {
        this.id = id;
        this.displayName = displayName;
        this.description = description;
        this.icon = icon;
        this.price = price;
        this.cosmeticRarity = cosmeticRarity;
        try {
            this.image = ImageTools.resizeToMapSize(ImageIO.read(Cosmetics.getInstance().getResource(image)));
            ImageRenderer imageRender = ImageRenderer.builder().image(this.image).build();
            RenderedMap map = MapBuilder.create().addRenderers(imageRender).world((World)Bukkit.getWorlds().get(0)).build();
            this.map = map.createItemStack();
        }
        catch (IOException e) {
            Cosmetics.getLog().warning("Cannot load spray image with name: " + displayName);
        }
    }

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.SPRAY;
    }

    public static void register(SprayCosmetic sprayCosmetic) {
        sprayCosmetics.add(sprayCosmetic);
        Cosmetics.getLog().log(Level.INFO, "Spray cosmetic: " + sprayCosmetic.getDisplayName() + " loaded.");
    }

    public static SprayCosmetic getById(int id) {
        return sprayCosmetics.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public static LinkedList<SprayCosmetic> getSprayCosmetics() {
        return sprayCosmetics;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public String getDisplayName() {
        return this.displayName;
    }

    @Override
    public List<String> getDescription() {
        return this.description;
    }

    @Override
    public ItemStack getIcon() {
        return this.icon;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return this.cosmeticRarity;
    }

    public BufferedImage getImage() {
        return this.image;
    }

    public ItemStack getMap() {
        return this.map;
    }
}
