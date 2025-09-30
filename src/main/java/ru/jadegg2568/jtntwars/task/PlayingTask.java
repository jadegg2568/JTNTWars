package ru.jadegg2568.jtntwars.task;

import ru.jadegg2568.jtntwars.abstractions.Task;
import ru.jadegg2568.jtntwars.arena.Arena;

public class PlayingTask extends Task {

    private final Arena arena;
    private final int maxWaitTime;

    public PlayingTask(Arena arena, int maxWaitTime) {
        super(true, 20L);
        this.arena = arena;
        this.maxWaitTime = maxWaitTime;
    }

    @Override
    public void tick() {
        int elapsed = getTime();

        arena.getPlayingScoreboard().update();

        int remaining = maxWaitTime - elapsed;
        if (remaining == 0) {
            cancel();
            arena.turnNextState();
        }
    }
}