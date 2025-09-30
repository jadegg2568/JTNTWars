package ru.jadegg2568.jtntwars.config;

import ru.jadegg2568.jtntwars.abstractions.Spawn;

import java.util.Map;

import static ru.jadegg2568.jtntwars.config.LocationType.filter;

public class ArenaConfig {

    private String name;
    private String world;
    private int startPlayers;
    private int size;
    private Map<LocationType, Spawn> spawns;

    public ArenaConfig(String name, String world, int startPlayers, int size, Map<LocationType, Spawn> spawns) {
        this.name = name;
        this.world = world;
        this.startPlayers = startPlayers;
        this.size = size;
        this.spawns = filter(spawns, true);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWorld() {
        return world;
    }

    public void setWorld(String world) {
        this.world = world;
    }

    public int getStartPlayers() {
        return startPlayers;
    }

    public void setStartPlayers(int startPlayers) {
        this.startPlayers = startPlayers;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Map<LocationType, Spawn> getSpawns() {
        return spawns;
    }

    public void setSpawns(Map<LocationType, Spawn> spawns) {
        this.spawns = spawns;
    }
}
