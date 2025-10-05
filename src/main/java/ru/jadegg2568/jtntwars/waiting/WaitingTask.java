package ru.jadegg2568.jtntwars.waiting;

import com.google.common.collect.Sets;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import ru.jadegg2568.jtntwars.abstractions.Task;
import ru.jadegg2568.jtntwars.arena.Arena;

import java.util.Set;

public class WaitingTask extends Task {

    private final Arena arena;
    private final int maxWaitTime;

    public WaitingTask(Arena arena, int maxWaitTime) {
        super(true, 20L);
        this.arena = arena;
        this.maxWaitTime = maxWaitTime;
    }

    @Override
    public void tick() {
        arena.getWaitingScoreboard().update();

        int elapsed = getTime();
        int remaining = maxWaitTime - elapsed;

        if (remaining < 0) {
            cancel();
            return;
        }

        if (arena.getPlayers().size() >= arena.getConfig().getStartPlayers()) {
            announceCountdown(remaining);
            if (remaining == 0) {
                arena.nextState();
            }
        } else {
            handleNotEnoughPlayers(remaining);
        }
    }

    private void announceCountdown(int remaining) {
        Set<Integer> triggers = Sets.newHashSet(15, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0);
        if (triggers.contains(remaining)) {
            arena.sendMessage(ChatColor.YELLOW + "Старт через " + ChatColor.GOLD + remaining + ChatColor.YELLOW + " сек.");
            arena.playSound(Sound.BLOCK_NOTE_HAT);
        }
    }

    private void handleNotEnoughPlayers(int remaining) {
        if (remaining == 0) {
            arena.kickAll(ChatColor.RED + "Недостаточно игроков для старта игры!");
            setTime(0);
        } else if (remaining % 60 == 0) {
            arena.kickAll(ChatColor.RED + "Не хватает игроков для игры, нужно больше!");
        }
    }
}