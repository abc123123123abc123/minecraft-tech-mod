package com.logan.techmod.util;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class FluidTankWrapper implements IFluidHandler {
    private FluidStack fluid = FluidStack.EMPTY;
    private final int capacity;

    public FluidTankWrapper(int capacityMb) {
        this.capacity = capacityMb;
    }

    public FluidStack getFluid() {
        return fluid;
    }

    public void setFluid(FluidStack stack) {
        this.fluid = stack.isEmpty() ? FluidStack.EMPTY : stack.copy();
    }

    @Override
    public int getTanks() {
        return 1;
    }

    @Override
    public FluidStack getFluidInTank(int tank) {
        return fluid;
    }

    @Override
    public int getTankCapacity(int tank) {
        return capacity;
    }

    @Override
    public boolean isFluidValid(int tank, FluidStack stack) {
        return true;
    }

    @Override
    public int fill(FluidStack resource, FluidAction action) {
        if (resource.isEmpty()) {
            return 0;
        }
        if (!fluid.isEmpty() && !fluid.getFluid().isSame(resource.getFluid())) {
            return 0;
        }
        int filled = Math.min(capacity - fluid.getAmount(), resource.getAmount());
        if (filled <= 0) {
            return 0;
        }
        if (action.execute()) {
            if (fluid.isEmpty()) {
                fluid = new FluidStack(resource.getFluid(), filled);
            } else {
                fluid.grow(filled);
            }
        }
        return filled;
    }

    @Override
    public FluidStack drain(int maxDrain, FluidAction action) {
        int drained = Math.min(maxDrain, fluid.getAmount());
        if (drained <= 0) {
            return FluidStack.EMPTY;
        }
        FluidStack result = new FluidStack(fluid.getFluid(), drained);
        if (action.execute()) {
            fluid.shrink(drained);
            if (fluid.isEmpty()) {
                fluid = FluidStack.EMPTY;
            }
        }
        return result;
    }

    @Override
    public FluidStack drain(FluidStack resource, FluidAction action) {
        if (resource.isEmpty() || !fluid.getFluid().isSame(resource.getFluid())) {
            return FluidStack.EMPTY;
        }
        return drain(resource.getAmount(), action);
    }
}
