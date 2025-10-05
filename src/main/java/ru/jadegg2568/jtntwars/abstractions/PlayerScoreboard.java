package ru.jadegg2568.jtntwars.abstractions;

import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;
import ru.jadegg2568.jtntwars.player.GamePlayer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class PlayerScoreboard {

    private final Scoreboard scoreboard;
    private final Objective obj;

    private final Map<Integer, String> fixedLines = new HashMap<>();

    public PlayerScoreboard(String displayName) {
        this.scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
        this.obj = scoreboard.registerNewObjective("gameObjective", "dummy");
        obj.setDisplayName(displayName);
        display(true);
    }

    public void display(boolean display) {
        obj.setDisplaySlot(display ? DisplaySlot.SIDEBAR : null);
    }

    public void setBukkit(List<Player> players) {
        for (Player p : players) {
            p.setScoreboard(scoreboard);
        }
    }

    public void set(List<GamePlayer> players) {
        for (GamePlayer player : players) {
            player.getPlayer().setScoreboard(scoreboard);
        }
    }

    public abstract void update();

    public void setLine(int score, String line) {
        Validate.notNull(obj, "Please create objective!");
        Validate.isTrue(1 <= score && score <= 16, "Score must be in 1-16");

        Team lineTeam = scoreboard.getTeam("line" + score);
        String entry = ChatColor.values()[score % ChatColor.values().length].toString();

        if (line != null) {
            List<String> parts = splitLine(line);
            String prefix = !parts.isEmpty() ? parts.get(0) : "";
            String suffix = parts.size() == 2 ? parts.get(1) : "";

            if (lineTeam == null)
                lineTeam = scoreboard.registerNewTeam("line" + score);

            if (!lineTeam.hasEntry(entry))
                lineTeam.addEntry(entry);

            lineTeam.setPrefix(prefix);
            lineTeam.setSuffix(suffix);

            obj.getScore(entry).setScore(score);

        } else if (lineTeam != null) {
            scoreboard.resetScores(entry);
            lineTeam.unregister();
        }
    }

    private List<String> splitLine(String input) {
        List<String> parts = new ArrayList<>();

        if (input.length() > 16) {
            String prefix = ChatColor.translateAlternateColorCodes('&', input.substring(0, 16));
            String suffix = "";

            if (prefix.endsWith("§")) {
                prefix = prefix.substring(0, 15);
                suffix += "§";
            }

            suffix = (ChatColor.getLastColors(prefix) + suffix + input.substring(16)).substring(0, 16);
            parts.add(prefix);
            parts.add(suffix);
        } else {
            parts.add(input);
        }

        return parts;
    }

    public void setFixedLine(int score, String text) {
        if (fixedLines.containsKey(score)) return;
        setLine(score, text);
        fixedLines.put(score, text);
    }

    public void setPrefixes(String name, String prefix, List<String> entries) {
        Team team = scoreboard.getTeam(name);
        if (team == null)
            team = scoreboard.registerNewTeam(name);

        team.setPrefix(ChatColor.translateAlternateColorCodes('&', prefix));

        for (String entry : team.getEntries()) {
            if (!entries.contains(entry))
                team.removeEntry(entry);
        }
        for (String entry : entries) {
            if (!team.hasEntry(entry)) {
                Team previousTeam = scoreboard.getEntryTeam(entry);
                if (previousTeam != null)
                    previousTeam.removeEntry(entry);
                team.addEntry(entry);
            }
        }
    }

    public void resetPrefixes() {
        for (Team team : scoreboard.getTeams()) {
            if (!team.getName().startsWith("line"))
                team.unregister();
        }
    }
}
