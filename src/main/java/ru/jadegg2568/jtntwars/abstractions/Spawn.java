package ru.jadegg2568.jtntwars.abstractions;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import ru.jadegg2568.jtntwars.player.GamePlayer;

public class Spawn {

    private Location loc;

    public Spawn(Location loc) {
        this.loc = loc;
    }

    public void teleportPlayer(Player p) {
        if (loc != null && p != null) {
            p.teleport(loc);
        }
    }

    public void teleportGamePlayer(GamePlayer player) {
        if (loc != null && player != null) {
            player.teleport(loc);
        }
    }

    public void save(ConfigurationSection section) {
        if (loc == null || section == null) return;

        section.set("world", loc.getWorld().getName());
        section.set("x", loc.getX());
        section.set("y", loc.getY());
        section.set("z", loc.getZ());
        section.set("yaw", loc.getYaw());
        section.set("pitch", loc.getPitch());
    }

    public static Spawn load(ConfigurationSection section) {
        if (section == null) return null;

        String worldName = section.getString("world");
        double x = section.getDouble("x");
        double y = section.getDouble("y");
        double z = section.getDouble("z");
        Float yaw = null, pitch = null;
        if (section.contains("yaw") && section.contains("pitch")) {
            yaw = (float) section.getDouble("yaw");
            pitch = (float) section.getDouble("pitch");
        }

        World world = Bukkit.getWorld(worldName);
        if (world == null) return null;

        Location loc;
        if (yaw == null) {
            loc = new Location(world, x, y, z);
        } else {
            loc = new Location(world, x, y, z, yaw, pitch);
        }
        return new Spawn(loc);
    }

    public Location getLocation() {
        return loc;
    }

    public void setLocation(Location loc) {
        this.loc = loc;
    }
}
