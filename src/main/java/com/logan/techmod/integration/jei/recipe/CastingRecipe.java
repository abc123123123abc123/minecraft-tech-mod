package com.logan.techmod.integration.jei.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import java.util.Optional;

public record CastingRecipe(FluidStack inputFluid, Optional<ItemStack> mold, ItemStack output) {}
