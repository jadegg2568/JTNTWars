package ru.jadegg2568.jtntwars.arena;

import ru.jadegg2568.jtntwars.JTNT;
import ru.jadegg2568.jtntwars.config.ArenaConfig;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ArenaManager {

    private final JTNT main;
    private final Map<String, Arena> arenas = new HashMap<>();

    public ArenaManager(JTNT main) {
        this.main = main;
    }

    public Arena makeArena(ArenaConfig config) {
        return new Arena(config);
    }

    public void register(Arena arena) {
        arenas.put(arena.getConfig().getName(), arena);
    }

    public void unregister(String name) {
        arenas.remove(name);
    }

    public void turnOn(String name) {
        Arena arena = arenas.get(name);
        if (arena != null) {
            arena.turnOn();
        }
    }

    public void turnOff(String name) {
        Arena arena = arenas.get(name);
        if (arena != null) {
            arena.turnOff();
        }
    }

    public Collection<Arena> getArenas() {
        return arenas.values();
    }
}