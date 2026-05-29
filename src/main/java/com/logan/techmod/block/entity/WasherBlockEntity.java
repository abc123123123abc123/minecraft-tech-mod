package com.logan.techmod.block.entity;

import com.logan.techmod.component.Purity;
import com.logan.techmod.menu.WasherMenu;
import com.logan.techmod.block.entity.ModBlockEntities;
import com.logan.techmod.registry.ModItems;
import com.logan.techmod.util.FluidNbtHelper;
import com.logan.techmod.util.FluidTankWrapper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.items.ItemStackHandler;

public class WasherBlockEntity extends ProcessingBlockEntity {
    private static final int WATER_COST = 100;

    private final ItemStackHandler inventory = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == 0 && stack.is(ModItems.CRUSHED_TIN.get());
        }
    };
    private final FluidTankWrapper waterTank = new FluidTankWrapper(2000);

    public WasherBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ORE_WASHER.get(), pos, state);
        maxProgress = 100;
        syncData = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> progress;
                    case 1 -> maxProgress;
                    case 2 -> waterTank.getFluid().getAmount();
                    case 3 -> waterTank.getTankCapacity(0);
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
                return 4;
            }
        };
    }

    public static void serverTick(net.minecraft.world.level.Level level, BlockPos pos, BlockState state, WasherBlockEntity entity) {
        entity.processTick();
    }

    public FluidTankWrapper getWaterTank() {
        return waterTank;
    }

    @Override
    public ItemStackHandler getInventory() {
        return inventory;
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory playerInventory) {
        return new WasherMenu(id, playerInventory, this);
    }

    @Override
    protected boolean canProcess() {
        ItemStack input = inventory.getStackInSlot(0);
        if (input.isEmpty() || !input.is(ModItems.CRUSHED_TIN.get())) {
            return false;
        }
        if (Purity.get(input) >= 950) {
            return false;
        }
        if (!inventory.getStackInSlot(1).isEmpty()) {
            return false;
        }
        return waterTank.getFluid().getAmount() >= WATER_COST;
    }

    @Override
    protected void onProcessFinished() {
        ItemStack input = inventory.getStackInSlot(0);
        int upgraded = Purity.clamp(Purity.get(input) + 240);
        input.shrink(1);
        inventory.setStackInSlot(1, Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, upgraded));
        waterTank.drain(WATER_COST, net.minecraftforge.fluids.capability.IFluidHandler.FluidAction.EXECUTE);
        if (level != null && inventory.getStackInSlot(2).isEmpty()) {
            inventory.setStackInSlot(2, new ItemStack(ModItems.GANGUE.get(), 1 + level.random.nextInt(2)));
        }
        setChanged();
    }

    public boolean tryFillFromBucket(ItemStack bucket) {
        if (!bucket.is(net.minecraft.world.item.Items.WATER_BUCKET)) {
            return false;
        }
        FluidStack water = new FluidStack(Fluids.WATER, 1000);
        if (waterTank.fill(water, net.minecraftforge.fluids.capability.IFluidHandler.FluidAction.SIMULATE) < 1000) {
            return false;
        }
        waterTank.fill(water, net.minecraftforge.fluids.capability.IFluidHandler.FluidAction.EXECUTE);
        return true;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        tag.put("Inventory", inventory.serializeNBT(registries));
        FluidNbtHelper.save(tag, "Water", waterTank.getFluid());
        super.saveAdditional(tag, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        waterTank.setFluid(FluidNbtHelper.load(tag, "Water", registries));
        super.loadAdditional(tag, registries);
    }
}
