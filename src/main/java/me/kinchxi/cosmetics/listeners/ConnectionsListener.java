package me.kinchxi.cosmetics.listeners;

import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.database.PlayerData;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;

public class ConnectionsListener
implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> {
            PlayerData playerData = Cosmetics.getDb().fetchData(player.getUniqueId());
            playerData.setName(player.getName());
            Cosmetics.addPlayerData(player, playerData);
        }, 30L);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        Cosmetics.getDb().saveData(Cosmetics.getPlayerData(player));
    }
}
