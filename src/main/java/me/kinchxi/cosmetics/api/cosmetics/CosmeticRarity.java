package me.kinchxi.cosmetics.api.cosmetics;

import org.bukkit.ChatColor;

public enum CosmeticRarity {
    COMMON(0, ChatColor.GREEN),
    RARE(1, ChatColor.AQUA),
    EPIC(2, ChatColor.DARK_PURPLE),
    LEGENDARY(3, ChatColor.GOLD);

    private final int id;
    private final ChatColor color;
    private final String displayName;

    private CosmeticRarity(int id, ChatColor color) {
        this.id = id;
        this.color = color;
        this.displayName = color + this.name();
    }

    public int getId() {
        return this.id;
    }

    public ChatColor getColor() {
        return this.color;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}
