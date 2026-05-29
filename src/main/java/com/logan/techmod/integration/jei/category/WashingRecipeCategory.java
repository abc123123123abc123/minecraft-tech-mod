package com.logan.techmod.integration.jei.category;

import com.logan.techmod.TechMod;
import com.logan.techmod.integration.jei.recipe.WashingRecipe;
import com.logan.techmod.registry.ModBlocks;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;

public class WashingRecipeCategory implements IRecipeCategory<WashingRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(TechMod.MODID, "washing");
    public static final RecipeType<WashingRecipe> TYPE = new RecipeType<>(UID, WashingRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final Component title;

    public WashingRecipeCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(118, 38);
        this.icon = helper.createDrawableItemStack(new ItemStack(ModBlocks.ORE_WASHER.get()));
        this.title = Component.translatable("jei.techmod.washing");
    }

    @Override
    public RecipeType<WashingRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, WashingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 4, 11).addItemStack(recipe.input());
        builder.addSlot(RecipeIngredientRole.INPUT, 28, 11)
                .addFluidStack(Fluids.WATER, recipe.waterMb())
                .setFluidRenderer(1000, true, 16, 16);
        builder.addSlot(RecipeIngredientRole.OUTPUT, 68, 11).addItemStack(recipe.output());
        recipe.secondary().ifPresent(stack ->
                builder.addSlot(RecipeIngredientRole.OUTPUT, 88, 11).addItemStack(stack));
    }
}
