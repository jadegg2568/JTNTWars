package ru.jadegg2568.jtntwars.arena;

public enum ArenaState {
    WAITING,
    PLAYING,
    END;

    /**
     * Возвращает следующий этап арены.
     * WAITING -> PLAYING -> END -> WAITING (цикл).
     */
    public ArenaState next() {
        switch (this) {
            case WAITING:
                return PLAYING;
            case PLAYING:
                return END;
            case END:
            default:
                return WAITING;
        }
    }
}