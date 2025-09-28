package ru.jadegg2568.jtntwars.abstractions;

import org.bukkit.block.Block;
import org.bukkit.block.BlockState;

public class SavedBlock {

    private final BlockState state;

    private SavedBlock(BlockState state) {
        this.state = state;
    }

    public static SavedBlock record(Block b) {
        return new SavedBlock(b.getState());
    }

    @SuppressWarnings("deprecation")
    public void rollback() {
        state.getBlock().setType(state.getType());
        state.getBlock().setData(state.getData().getData());
    }
}
