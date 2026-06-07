package me.kinchxi.cosmetics.commands;

import me.kinchxi.cosmetics.support.vault.VaultSupport;
import me.kinchxi.cosmetics.util.TextUtil;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GoldCommand implements CommandExecutor {

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("cosmetics.gold")) {
            sender.sendMessage(TextUtil.colorize("&cYou don't have permission to use this command!"));
            return true;
        }
        if (args.length < 2) {
            sender.sendMessage(TextUtil.colorize("&cUsage: /gold <player> <amount>"));
            return true;
        }
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage(TextUtil.colorize("&cPlayer not found!"));
            return true;
        }
        double amount;
        try {
            amount = Double.parseDouble(args[1]);
        } catch (NumberFormatException e) {
            sender.sendMessage(TextUtil.colorize("&cInvalid amount!"));
            return true;
        }
        if (amount < 0) {
            sender.sendMessage(TextUtil.colorize("&cAmount must be positive!"));
            return true;
        }
        Economy econ = VaultSupport.getEconomy();
        if (econ == null) {
            sender.sendMessage(TextUtil.colorize("&cEconomy is not available!"));
            return true;
        }
        econ.withdrawPlayer(target, econ.getBalance(target));
        econ.depositPlayer(target, amount);
        sender.sendMessage(TextUtil.colorize("&6Set &e" + target.getName() + "'s &6gold to &e" + (int) amount + "&6."));
        target.sendMessage(TextUtil.colorize("&6Your gold has been set to &e" + (int) amount + "&6."));
        return true;
    }
}
