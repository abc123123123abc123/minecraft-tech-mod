package com.logan.techmod.block;

import com.logan.techmod.block.entity.ModBlockEntities;
import com.logan.techmod.block.entity.WasherBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class OreWasherBlock extends MachineBlock {
    public static final MapCodec<OreWasherBlock> CODEC = simpleCodec(OreWasherBlock::new);

    public OreWasherBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends OreWasherBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WasherBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return createTicker(type, ModBlockEntities.ORE_WASHER.get(), WasherBlockEntity::serverTick);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hitResult) {
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof WasherBlockEntity washer && stack.is(Items.WATER_BUCKET)) {
            if (!level.isClientSide && washer.tryFillFromBucket(stack)) {
                player.setItemInHand(hand, new ItemStack(Items.BUCKET));
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!state.is(newState.getBlock())) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof WasherBlockEntity washer) {
                dropInventory(level, pos, washer.getInventory());
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }
}
