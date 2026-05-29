package com.logan.techmod.block;

import com.logan.techmod.util.TinOreDrops;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** Custom crushed-tin drops; loot tables are intentionally empty. */
public class TinOreBlock extends Block {
    public TinOreBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void spawnAfterBreak(BlockState state, ServerLevel level, BlockPos pos, ItemStack tool, boolean dropExperience) {
        super.spawnAfterBreak(state, level, pos, tool, dropExperience);
        for (ItemStack drop : TinOreDrops.rollsFor(level, tool)) {
            popResource(level, pos, drop);
        }
    }
}
