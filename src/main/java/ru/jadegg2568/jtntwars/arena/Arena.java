package ru.jadegg2568.jtntwars.arena;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import ru.jadegg2568.jtntwars.abstractions.PlayerScoreboard;
import ru.jadegg2568.jtntwars.config.ArenaConfig;
import ru.jadegg2568.jtntwars.player.GamePlayer;
import ru.jadegg2568.jtntwars.playing.PlayingScoreboard;
import ru.jadegg2568.jtntwars.waiting.WaitingScoreboard;
import ru.jadegg2568.jtntwars.playing.PlayingTask;
import ru.jadegg2568.jtntwars.waiting.WaitingTask;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Arena {

    private static final String SCOREBOARD_NAME = ChatColor.YELLOW + "J'TNT Wars";

    private final ArenaConfig config;
    private final List<GamePlayer> players = new ArrayList<>();
    private final WaitingTask waitingTask = new WaitingTask(this, 60 * 5);
    private final WaitingScoreboard waitingScoreboard = new WaitingScoreboard(SCOREBOARD_NAME, this);
    private final PlayingTask playingTask = new PlayingTask(this, 60 * 10);
    private final PlayingScoreboard playingScoreboard = new PlayingScoreboard(SCOREBOARD_NAME, this);
    private ArenaState state;

    public Arena(ArenaConfig config) {
        this.config = config;
    }

    public void nextState() {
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
        waitingTask.cancel();
        playingTask.cancel();
        players.clear();
        state = null;
    }

    public void startWaiting() {
        waitingTask.start();

        players.forEach(GamePlayer::resetPlayer);
        players.forEach(p -> p.setSpectator(false));
        Bukkit.broadcastMessage(ChatColor.YELLOW + "Арена ждёт людей!");
    }

    public void startGame() {
        waitingTask.cancel();

        players.forEach(GamePlayer::resetPlayer);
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

        nextState();
    }

    /**
     * Проверяет текущую ситуацию на арене и при необходимости переводит её в следующий этап.
     * - Если арена в состоянии WAITING и набрано minPlayers, стартует таймер обратного отсчёта.
     * - Если арена в состоянии WAITING было набрано minPlayers но кто-то вышел, таймер обратного отсчёта останавливается.
     * - Если арена в состоянии PLAYING и остался 1 игрок, заканчивается игра.
     */
    public void checkGame() {
        if (state == ArenaState.WAITING) {
            if (players.size() == config.getStartPlayers()) {
                waitingTask.dropTime(60);
            } else if (players.size() == config.getSize()) {
                waitingTask.dropTime(15);
            }
        } else if (state == ArenaState.PLAYING) {
            if (getAlivePlayers().size() == 1) {
                nextState();
            }
        }
    }

    public void joinPlayer(GamePlayer player) {
        players.add(player);
        if (state == ArenaState.PLAYING) {
            player.setSpectator(true);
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

    public void playSound(Sound sound) {
        for (GamePlayer player : players) {
            player.playSound(sound);
        }
    }

    public void kickAll(String reason) {
        for (GamePlayer player : players) {
            player.kick(reason);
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

    public WaitingTask getStartingTask() {
        return waitingTask;
    }

    public PlayingTask getPlayingTask() {
        return playingTask;
    }

    public List<GamePlayer> getPlayers() {
        return players;
    }
}
