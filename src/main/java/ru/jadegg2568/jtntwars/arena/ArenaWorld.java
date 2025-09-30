package ru.jadegg2568.jtntwars.arena;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import ru.jadegg2568.jtntwars.abstractions.SavedBlock;

import java.util.HashSet;
import java.util.Set;

public class ArenaWorld {

    private final Arena arena;
    private final World w;
    private final Set<SavedBlock> blocks = new HashSet<>();

    public ArenaWorld(Arena arena) {
        this.arena = arena;
        this.w = Bukkit.createWorld(new WorldCreator(arena.getConfig().getWorld()));
    }

    public void reset() {
        for (Entity entity : w.getEntities()) {
            if (!(entity instanceof Player)) {
                entity.remove();
            }
        }

        for (SavedBlock sb : blocks) {
            sb.rollback();
        }
    }

    public void saveBlock(SavedBlock block) {
        blocks.add(block);
    }
}
