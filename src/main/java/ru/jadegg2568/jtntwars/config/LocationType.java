package ru.jadegg2568.jtntwars.config;

import ru.jadegg2568.jtntwars.abstractions.Spawn;

import java.util.Map;
import java.util.stream.Collectors;

public enum LocationType {
    // Общие
    SPAWN(false, true),
    SPECTATOR_SPAWN(false, true),
    SPAWN_POS_1(false, true),
    SPAWN_POS_2(false, true),

    // Команды RED
    RED_SPAWN(true, false),
    RED_SPAWNER(true, false),
    RED_BLOCK(true, false),
    RED_POS_1(true, false),
    RED_POS_2(true, false),

    // Команды BLUE
    BLUE_SPAWN(true, false),
    BLUE_SPAWNER(true, false),
    BLUE_BLOCK(true, false),
    BLUE_POS_1(true, false),
    BLUE_POS_2(true, false),

    // Команды GREEN
    GREEN_SPAWN(true, false),
    GREEN_SPAWNER(true, false),
    GREEN_BLOCK(true, false),
    GREEN_POS_1(true, false),
    GREEN_POS_2(true, false),

    // Команды YELLOW
    YELLOW_SPAWN(true, false),
    YELLOW_SPAWNER(true, false),
    YELLOW_BLOCK(true, false),
    YELLOW_POS_1(true, false),
    YELLOW_POS_2(true, false);

    private final boolean isForGame;  // true, если игровая точка команды
    private final boolean isForLobby; // true, если общая/лобби точка

    LocationType(boolean isForGame, boolean isForLobby) {
        this.isForGame = isForGame;
        this.isForLobby = isForLobby;
    }

    public boolean isForGame() {
        return isForGame;
    }

    public boolean isForLobby() {
        return isForLobby;
    }

    /**
     * Фильтрует карту по типу точек
     *
     * @param spawns    карта с точками
     * @param isForGame true - оставить игровые, false - оставить лобби
     * @return отфильтрованная карта
     */
    public static Map<LocationType, Spawn> filter(Map<LocationType, Spawn> spawns, boolean isForGame) {
        return spawns.entrySet()
                .stream()
                .filter(entry -> isForGame ? entry.getKey().isForGame() : entry.getKey().isForLobby())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}