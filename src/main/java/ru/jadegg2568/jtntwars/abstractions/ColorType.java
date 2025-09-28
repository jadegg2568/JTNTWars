package ru.jadegg2568.jtntwars.abstractions;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.DyeColor;

public enum ColorType {
    RED(ChatColor.RED, DyeColor.RED),
    BLUE(ChatColor.BLUE, DyeColor.BLUE),
    GREEN(ChatColor.GREEN, DyeColor.GREEN),
    YELLOW(ChatColor.YELLOW, DyeColor.YELLOW);

    private final ChatColor chatColor;
    private final DyeColor dyeColor;

    ColorType(ChatColor chatColor, DyeColor dyeColor) {
        this.chatColor = chatColor;
        this.dyeColor = dyeColor;
    }

    public ChatColor getChatColor() {
        return chatColor;
    }

    public DyeColor getDyeColor() {
        return dyeColor;
    }
}
