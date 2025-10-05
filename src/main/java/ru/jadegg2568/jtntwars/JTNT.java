package ru.jadegg2568.jtntwars;

import org.bukkit.plugin.java.JavaPlugin;
import ru.jadegg2568.jtntwars.arena.ArenaManager;

public final class JTNT extends JavaPlugin {

    private static JTNT instance;
    private ArenaManager arenaManager;

    @Override
    public void onEnable() {
        instance = this;
        arenaManager = new ArenaManager(this);
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    public static JTNT getInstance() {
        return instance;
    }

    public ArenaManager getArenaManager() {
        return arenaManager;
    }
}
