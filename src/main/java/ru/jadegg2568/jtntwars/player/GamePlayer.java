package ru.jadegg2568.jtntwars.player;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

public class GamePlayer {

    private final Player p;
    private boolean isSpectator;

    public GamePlayer(Player p) {
        this.p = p;
        this.isSpectator = false;
    }

    public GamePlayer(Player p, boolean isSpectator) {
        this.p = p;
        this.isSpectator = isSpectator;
    }

    public void sendMessage(String message) {
        p.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
    }

    public void playSound(Sound sound, float volume, float pitch) {
        p.playSound(p.getLocation(), sound, volume, pitch);
    }

    public void playSound(Sound sound) {
        playSound(sound, 1.0f, 1.0f);
    }

    public void kick(String reason) {
        p.kickPlayer(reason);
    }

    public void giveItem(ItemStack item) {
        p.getInventory().addItem(item);
    }

    public void clearInventory() {
        p.getInventory().clear();
    }

    public void teleport(Location loc) {
        p.teleport(loc);
    }

    public void addPotionEffect(PotionEffect effect) {
        p.addPotionEffect(effect);
    }

    public void clearPotionEffects() {
        for (PotionEffect effect : p.getActivePotionEffects()) {
            p.removePotionEffect(effect.getType());
        }
    }

    public Player getPlayer() {
        return p;
    }

    public boolean isOnline() {
        return p.isOnline();
    }

    public void setHealth(double health) {
        p.setHealth(Math.min(health, p.getMaxHealth()));
    }

    public void setFoodLevel(int food) {
        p.setFoodLevel(Math.min(food, 20));
    }

    public void resetPlayer() {
        p.closeInventory();
        clearInventory();
        clearPotionEffects();
        setHealth(p.getMaxHealth());
        setFoodLevel(20);
    }

    public boolean isSpectator() {
        return isSpectator;
    }

    public void setSpectator(boolean spectator) {
        isSpectator = spectator;
    }
}
