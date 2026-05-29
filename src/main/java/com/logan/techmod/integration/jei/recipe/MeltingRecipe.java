package com.logan.techmod.integration.jei.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

public record MeltingRecipe(ItemStack input, FluidStack outputFluid) {}
