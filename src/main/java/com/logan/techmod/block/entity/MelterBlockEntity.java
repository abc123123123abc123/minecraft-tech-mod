package com.logan.techmod.block.entity;

import com.logan.techmod.component.Purity;
import com.logan.techmod.menu.MelterMenu;
import com.logan.techmod.registry.ModFluids;
import com.logan.techmod.registry.ModItems;
import com.logan.techmod.util.FluidMachineHelper;
import com.logan.techmod.util.FluidNbtHelper;
import com.logan.techmod.util.FluidTankWrapper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MelterBlockEntity extends ProcessingBlockEntity {
    private final ItemStackHandler inventory = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return stack.is(ModItems.CRUSHED_TIN.get()) && Purity.get(stack) >= 300;
        }
    };
    private final FluidTankWrapper metalTank = new FluidTankWrapper(ModFluids.INGOT_MB * 4);
    private final LazyOptional<IFluidHandler> fluidHandler = LazyOptional.of(() -> metalTank);

    public MelterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MELTER.get(), pos, state);
        maxProgress = 120;
        syncData = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> progress;
                    case 1 -> maxProgress;
                    case 2 -> metalTank.getFluid().getAmount();
                    case 3 -> metalTank.getTankCapacity(0);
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

    public static void serverTick(net.minecraft.world.level.Level level, BlockPos pos, BlockState state, MelterBlockEntity entity) {
        entity.processTick();
        FluidMachineHelper.transferFromMelter(entity);
    }

    public FluidTankWrapper getMetalTank() {
        return metalTank;
    }

    public int getStoredMetalMb() {
        return metalTank.getFluid().getAmount();
    }

    @Override
    public ItemStackHandler getInventory() {
        return inventory;
    }

    @Override
    public Component getDisplayName() {
        Component base = super.getDisplayName();
        if (metalTank.getFluid().isEmpty()) {
            return base;
        }
        return base.copy().append(Component.literal(" (" + metalTank.getFluid().getAmount() + " mB)"));
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory playerInventory) {
        return new MelterMenu(id, playerInventory, this);
    }

    @Override
    protected boolean canProcess() {
        ItemStack input = inventory.getStackInSlot(0);
        if (input.isEmpty() || !input.is(ModItems.CRUSHED_TIN.get())) {
            return false;
        }
        int mb = Purity.meltMillibuckets(Purity.get(input), ModFluids.INGOT_MB);
        FluidStack molten = new FluidStack(ModFluids.MOLTEN_TIN.get(), mb);
        return metalTank.fill(molten, IFluidHandler.FluidAction.SIMULATE) == mb;
    }

    @Override
    protected void onProcessFinished() {
        ItemStack input = inventory.getStackInSlot(0);
        int purity = Purity.get(input);
        int mb = Purity.meltMillibuckets(purity, ModFluids.INGOT_MB);
        input.shrink(1);
        metalTank.fill(new FluidStack(ModFluids.MOLTEN_TIN.get(), mb), IFluidHandler.FluidAction.EXECUTE);
        setChanged();
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        fluidHandler.invalidate();
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.FLUID_HANDLER) {
            return fluidHandler.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        tag.put("Inventory", inventory.serializeNBT(registries));
        FluidNbtHelper.save(tag, "Metal", metalTank.getFluid());
        super.saveAdditional(tag, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        metalTank.setFluid(FluidNbtHelper.load(tag, "Metal", registries));
        super.loadAdditional(tag, registries);
    }
}
