package com.logan.techmod.integration.jei.recipe;

import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public record WashingRecipe(ItemStack input, int waterMb, ItemStack output, Optional<ItemStack> secondary) {}
