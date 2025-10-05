package ru.jadegg2568.jtntwars.waiting;

import org.bukkit.Bukkit;
import ru.jadegg2568.jtntwars.abstractions.PlayerScoreboard;
import ru.jadegg2568.jtntwars.arena.Arena;

import static ru.jadegg2568.jtntwars.abstractions.util.Util.getCurrentDate;
import static ru.jadegg2568.jtntwars.abstractions.util.Util.toMMSS;

public class WaitingScoreboard extends PlayerScoreboard {

    private final Arena arena;
    private final WaitingTask waitingTask;

    public WaitingScoreboard(String displayName, Arena arena) {
        super(displayName);
        this.arena = arena;
        this.waitingTask = arena.getStartingTask();
    }

    @Override
    public void update() {
        int line = 7;
        setLine(line--, "§7" + getCurrentDate());
        setLine(line--, " ");
        setLine(line--, "§fИгроков: §a" + Bukkit.getOnlinePlayers().size());
        setLine(line--, " ");
        setLine(line--, "§fСтарт через: §a" + toMMSS(waitingTask.getTime()) + " §fсек");
        setLine(line--, " ");
        setLine(line, "§cjadegg2568.github.io");
        set(arena.getPlayers());
    }
}
