package com.enderdevelopment.plugin;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public final class PolisCommand implements CommandExecutor {

    private final Main plugin;

    public PolisCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this.", NamedTextColor.RED));
            return true;
        }
        String sub = args.length > 0 ? args[0].toLowerCase() : "cagir";
        if (sub.equals("temizle")) {
            plugin.removePolice();
            player.sendMessage(Component.text("Polisler temizlendi.", NamedTextColor.GREEN));
        } else {
            plugin.spawnPolice(player.getLocation(), 3);
            player.sendMessage(Component.text("Etrafina 3 polis cagrildi, artik pesinde!", NamedTextColor.BLUE));
        }
        return true;
    }
}
