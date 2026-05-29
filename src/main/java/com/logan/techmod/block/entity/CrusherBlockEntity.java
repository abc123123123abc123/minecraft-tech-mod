package com.logan.techmod.block.entity;

import com.logan.techmod.component.Purity;
import com.logan.techmod.menu.CrusherMenu;
import com.logan.techmod.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;

public class CrusherBlockEntity extends ProcessingBlockEntity {
    private final ItemStackHandler inventory = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == 0;
        }
    };

    public CrusherBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CRUSHER.get(), pos, state);
        maxProgress = 80;
    }

    public static void serverTick(net.minecraft.world.level.Level level, BlockPos pos, BlockState state, CrusherBlockEntity entity) {
        entity.processTick();
    }

    @Override
    public ItemStackHandler getInventory() {
        return inventory;
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory playerInventory) {
        return new CrusherMenu(id, playerInventory, this);
    }

    @Override
    protected boolean canProcess() {
        ItemStack input = inventory.getStackInSlot(0);
        if (input.isEmpty() || !inventory.getStackInSlot(1).isEmpty()) {
            return false;
        }
        if (input.is(ModItems.RAW_TIN.get())) {
            return true;
        }
        if (input.is(ModItems.CRUSHED_TIN.get()) && Purity.get(input) < 850) {
            return true;
        }
        return input.is(ModItems.TIN_ORE_ITEM.get()) || input.is(ModItems.DEEPSLATE_TIN_ORE_ITEM.get());
    }

    @Override
    protected void onProcessFinished() {
        ItemStack input = inventory.getStackInSlot(0);
        if (input.is(ModItems.TIN_ORE_ITEM.get()) || input.is(ModItems.DEEPSLATE_TIN_ORE_ITEM.get())) {
            input.shrink(1);
            inventory.setStackInSlot(1, Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 2, 480));
            if (level != null && level.random.nextFloat() < 0.65f) {
                inventory.setStackInSlot(2, new ItemStack(ModItems.GANGUE.get(), 1 + level.random.nextInt(2)));
            }
            return;
        }
        if (input.is(ModItems.RAW_TIN.get())) {
            input.shrink(1);
            inventory.setStackInSlot(1, Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 2, 560));
            return;
        }
        if (input.is(ModItems.CRUSHED_TIN.get())) {
            int upgraded = Purity.clamp(Purity.get(input) + 140);
            input.shrink(1);
            inventory.setStackInSlot(1, Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, upgraded));
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        tag.put("Inventory", inventory.serializeNBT(registries));
        super.saveAdditional(tag, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        super.loadAdditional(tag, registries);
    }
}
