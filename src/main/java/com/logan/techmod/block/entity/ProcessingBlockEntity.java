package com.logan.techmod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public abstract class ProcessingBlockEntity extends BlockEntity implements MenuProvider {
    protected int progress;
    protected int maxProgress = 100;
    protected ContainerData syncData;

    protected ProcessingBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        syncData = createSyncData(2);
    }

    public abstract ItemStackHandler getInventory();

    protected abstract AbstractContainerMenu createMenu(int id, Inventory playerInventory);

    protected abstract boolean canProcess();

    protected abstract void onProcessFinished();

    protected ContainerData createSyncData(int size) {
        return new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> progress;
                    case 1 -> maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> progress = value;
                    case 1 -> maxProgress = value;
                    default -> {
                    }
                }
            }

            @Override
            public int getCount() {
                return size;
            }
        };
    }

    public ContainerData getSyncData() {
        return syncData;
    }

    protected void processTick() {
        if (level == null || level.isClientSide) {
            return;
        }
        if (canProcess()) {
            progress++;
            if (progress >= maxProgress) {
                progress = 0;
                onProcessFinished();
            }
        } else {
            progress = 0;
        }
        setChanged();
    }

    public int getProgress() {
        return progress;
    }

    public int getMaxProgress() {
        return maxProgress;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable(getBlockState().getBlock().getDescriptionId());
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return createMenu(containerId, playerInventory);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
        super.saveAdditional(tag, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        progress = tag.getInt("Progress");
        maxProgress = tag.getInt("MaxProgress");
        super.loadAdditional(tag, registries);
    }
}
