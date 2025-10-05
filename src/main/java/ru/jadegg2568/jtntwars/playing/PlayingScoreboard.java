package ru.jadegg2568.jtntwars.playing;

import ru.jadegg2568.jtntwars.abstractions.PlayerScoreboard;
import ru.jadegg2568.jtntwars.arena.Arena;

import static ru.jadegg2568.jtntwars.abstractions.util.Util.getCurrentDate;
import static ru.jadegg2568.jtntwars.abstractions.util.Util.toMMSS;

public class PlayingScoreboard extends PlayerScoreboard {

    private final Arena arena;
    private final PlayingTask playingTask;

    public PlayingScoreboard(String displayName, Arena arena) {
        super(displayName);
        this.arena = arena;
        this.playingTask = arena.getPlayingTask();
    }

    @Override
    public void update() {
        int line = 7;
        setLine(line--, "§7" + getCurrentDate());
        setLine(line--, " ");
        setLine(line--, "§fВыжившие: §a" + arena.getAlivePlayers().size());
        setLine(line--, " ");
        setLine(line--, "§fДо конца игры: §a" + toMMSS(playingTask.getTime()) + " §fсек");
        setLine(line--, " ");
        setLine(line, "§cjadegg2568.github.io");
        set(arena.getPlayers());
    }
}
