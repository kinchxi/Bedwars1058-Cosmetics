package me.kinchxi.cosmetics.support.vault;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class VaultSupport {
    private final JavaPlugin plugin;
    private static Economy economy = null;

    public VaultSupport(JavaPlugin plugin) {
        this.plugin = plugin;
        if (!this.setupEconomy()) {
            Bukkit.getPluginManager().disablePlugin((Plugin)plugin);
        }
    }

    private boolean setupEconomy() {
        if (this.plugin.getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider rsp = this.plugin.getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        economy = (Economy)rsp.getProvider();
        return economy != null;
    }

    public static Economy getEconomy() {
        return economy;
    }
}
