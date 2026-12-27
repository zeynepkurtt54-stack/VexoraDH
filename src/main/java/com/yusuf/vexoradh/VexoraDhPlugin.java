package com.yusuf.vexoradh;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class VexoraDhPlugin extends JavaPlugin {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("dh")) {
            return false;
        }
        if (!sender.hasPermission("vexora.dh")) {
            sender.sendMessage(Component.text("Yetkin yok.", NamedTextColor.RED));
            return true;
        }
        if (args.length == 0) {
            sender.sendMessage(Component.text("Kullanim: /dh <mesaj>", NamedTextColor.DARK_PURPLE));
            return true;
        }

        String text = String.join(" ", args);

        Component plainLine = Component.empty()
                .append(Component.text("Vexora", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD))
                .append(Component.text(" " + text, NamedTextColor.LIGHT_PURPLE)
                        .decoration(TextDecoration.BOLD, false));

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendActionBar(plainLine);
        }

        return true;
    }
}
