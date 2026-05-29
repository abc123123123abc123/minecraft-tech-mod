package com.logan.techmod.integration.jei.recipe;

import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public record CrushingRecipe(ItemStack input, ItemStack output, Optional<ItemStack> secondary) {}
