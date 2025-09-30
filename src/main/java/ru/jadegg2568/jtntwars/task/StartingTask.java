package ru.jadegg2568.jtntwars.task;

import ru.jadegg2568.jtntwars.abstractions.Task;
import ru.jadegg2568.jtntwars.arena.Arena;

public class StartingTask extends Task {

    private final Arena arena;
    private final int maxWaitTime;

    public StartingTask(Arena arena, int maxWaitTime) {
        super(true, 20L);
        this.arena = arena;
        this.maxWaitTime = maxWaitTime;
    }

    @Override
    public void tick() {
        int elapsed = getTime();

        arena.getWaitingScoreboard().update();

        int remaining = maxWaitTime - elapsed;
        if (remaining == 0) {
            cancel();
            arena.turnNextState();
        }
    }
}