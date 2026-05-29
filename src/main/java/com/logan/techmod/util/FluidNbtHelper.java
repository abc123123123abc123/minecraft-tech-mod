package com.logan.techmod.util;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;

public final class FluidNbtHelper {
    private FluidNbtHelper() {}

    public static void save(CompoundTag tag, String key, FluidStack fluid) {
        CompoundTag sub = new CompoundTag();
        if (!fluid.isEmpty()) {
            sub.putString("Id", ForgeRegistries.FLUIDS.getKey(fluid.getFluid()).toString());
            sub.putInt("Amount", fluid.getAmount());
        }
        tag.put(key, sub);
    }

    public static FluidStack load(CompoundTag tag, String key, HolderLookup.Provider registries) {
        CompoundTag sub = tag.getCompound(key);
        if (sub.isEmpty() || !sub.contains("Id")) {
            return FluidStack.EMPTY;
        }
        ResourceLocation id = ResourceLocation.tryParse(sub.getString("Id"));
        if (id == null) {
            return FluidStack.EMPTY;
        }
        Fluid fluid = ForgeRegistries.FLUIDS.getValue(id);
        if (fluid == null) {
            return FluidStack.EMPTY;
        }
        return new FluidStack(fluid, sub.getInt("Amount"));
    }
}
