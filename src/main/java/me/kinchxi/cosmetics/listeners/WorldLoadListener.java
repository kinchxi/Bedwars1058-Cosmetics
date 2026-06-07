package me.kinchxi.cosmetics.listeners;

import me.kinchxi.cosmetics.cosmetics.CosmeticsManager;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldLoadEvent;

public class WorldLoadListener
implements Listener {
    @EventHandler
    public void onWorldLoad(WorldLoadEvent e) {
        if (Bukkit.getWorlds().size() != 1) {
            return;
        }
        CosmeticsManager.loadSprays();
        CosmeticsManager.loadSprays();
    }
}
