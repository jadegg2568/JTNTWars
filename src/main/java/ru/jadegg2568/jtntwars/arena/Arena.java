package ru.jadegg2568.jtntwars.arena;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;
import ru.jadegg2568.jtntwars.abstractions.PlayerScoreboard;
import ru.jadegg2568.jtntwars.abstractions.Task;
import ru.jadegg2568.jtntwars.abstractions.util.Util;
import ru.jadegg2568.jtntwars.config.ArenaConfig;
import ru.jadegg2568.jtntwars.player.GamePlayer;
import ru.jadegg2568.jtntwars.task.PlayingTask;
import ru.jadegg2568.jtntwars.task.StartingTask;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static ru.jadegg2568.jtntwars.abstractions.util.Util.getCurrentDate;

public class Arena {

    private static final String SCOREBOARD_NAME = ChatColor.YELLOW + "J'TNT Wars";

    private final ArenaConfig config;
    private final List<GamePlayer> players = new ArrayList<>();
    private final Task startingTask = new StartingTask(this, 60);
    private final Task playingTask = new PlayingTask(this, 300);
    private PlayerScoreboard waitingScoreboard, playingScoreboard;
    private ArenaState state;

    public Arena(ArenaConfig config) {
        this.config = config;
        registerStuff();
    }

    private void registerStuff() {
        waitingScoreboard = new PlayerScoreboard(SCOREBOARD_NAME, () -> {
            int line = 7;
            waitingScoreboard.setLine(line--, "§7" + getCurrentDate());
            waitingScoreboard.setLine(line--, " ");
            waitingScoreboard.setLine(line--, "§fИгроков: §a" + Bukkit.getOnlinePlayers().size());
            waitingScoreboard.setLine(line--, " ");
            waitingScoreboard.setLine(line--, "§fСтарт через: §a" + Util.toMMSS(startingTask.getTime()) + " §fсек");
            waitingScoreboard.setLine(line--, " ");
            waitingScoreboard.setLine(line, "§cjadegg2568.github.io");
        });

        playingScoreboard = new PlayerScoreboard(SCOREBOARD_NAME, () -> {
            int line = 7;
            playingScoreboard.setLine(line--, "§7" + getCurrentDate());
            playingScoreboard.setLine(line--, " ");
            playingScoreboard.setLine(line--, "§fВыжившие: §a" + getAlivePlayers().size());
            playingScoreboard.setLine(line--, " ");
            playingScoreboard.setLine(line--, "§fДо конца игры: §a" + Util.toMMSS(playingTask.getTime()) + " §fсек");
            playingScoreboard.setLine(line--, " ");
            playingScoreboard.setLine(line, "§cjadegg2568.github.io");
        });
    }

    public void turnNextState() {
        if (state == null) {
            state = ArenaState.WAITING;
        } else {
            state = state.next();
        }

        switch (state) {
            case WAITING:
                startWaiting();
                break;
            case PLAYING:
                startGame();
                break;
            case END:
                startEnd();
                break;
        }
    }


    public void turnOn() {
        startWaiting();
    }

    public void turnOff() {
        startingTask.cancel();
        playingTask.cancel();
        players.clear();
        state = null;
    }

    public void startWaiting() {
        players.forEach(GamePlayer::resetPlayer);
        players.forEach(p -> p.setSpectator(false));
        players.forEach(p -> waitingScoreboard.set(p.getPlayer()));
        Bukkit.broadcastMessage(ChatColor.YELLOW + "Арена ждёт людей!");

//        waitingTask = new WaitingTask(this, config.getWaitingTime());
//        waitingTask.start();
    }

    public void startGame() {
        startingTask.cancel();

        players.forEach(GamePlayer::resetPlayer);
        players.forEach(p -> playingScoreboard.set(p.getPlayer()));
        Bukkit.broadcastMessage(ChatColor.YELLOW + "Игра стартовала!");

        playingTask.start();
    }

    public void startEnd() {
        playingTask.cancel();

        if (!players.isEmpty()) {
            players.forEach(GamePlayer::resetPlayer);
            players.forEach(p -> p.setSpectator(true));
            Bukkit.broadcastMessage(ChatColor.YELLOW + "Игра окончена!");
        }

        turnNextState();
    }

    /**
     * Проверяет текущую ситуацию на арене и при необходимости переводит её в следующий этап.
     * - Если арена в состоянии WAITING и набрано minPlayers, стартует таймер обратного отсчёта.
     * - Если арена в состоянии WAITING было набрано minPlayers но кто-то вышел, таймер обратного отсчёта останавливается.
     * - Если арена в состоянии PLAYING и остался 1 игрок, заканчивается игра.
     */
    public void checkGame() {
        if (state == ArenaState.WAITING) {
            if (players.size() == config.getStartPlayers() && !startingTask.isRunning()) {
                sendMessage(ChatColor.YELLOW + "Достигнуто минимальное количество игроков. Игра стартует!");
                startingTask.start();
            } else if (players.size() == (config.getStartPlayers() - 1) && startingTask.isRunning()) {
                sendMessage(ChatColor.YELLOW + "Кто-то вышел. Требуется больше игроков для старта!");
                startingTask.cancel();
            }
        } else if (state == ArenaState.PLAYING) {
            if (getAlivePlayers().size() == 1) {
                sendMessage(ChatColor.YELLOW + "Остался один игрок. Игра заканчивается!");
                turnNextState();
            }
        }
    }

    public void joinPlayer(GamePlayer player) {
        players.add(player);
        if (state == ArenaState.WAITING) {
            waitingScoreboard.set(player.getPlayer());
        } else if (state == ArenaState.PLAYING) {
            player.setSpectator(true);
            playingScoreboard.set(player.getPlayer());
        }
        checkGame();
    }

    public void leavePlayer(GamePlayer player) {
        players.remove(player);
        checkGame();
    }

    public void sendMessage(String message) {
        for (GamePlayer player : players) {
            player.sendMessage(message);
        }
    }

    public ArenaConfig getConfig() {
        return config;
    }

    public PlayerScoreboard getWaitingScoreboard() {
        return waitingScoreboard;
    }

    public PlayerScoreboard getPlayingScoreboard() {
        return playingScoreboard;
    }

    public List<GamePlayer> getAlivePlayers() {
        return players.stream().filter(player -> !player.isSpectator()).collect(Collectors.toList());
    }
}
