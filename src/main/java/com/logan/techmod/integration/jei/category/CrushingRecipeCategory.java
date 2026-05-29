package com.logan.techmod.integration.jei.category;

import com.logan.techmod.TechMod;
import com.logan.techmod.integration.jei.recipe.CrushingRecipe;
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

public class CrushingRecipeCategory implements IRecipeCategory<CrushingRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(TechMod.MODID, "crushing");
    public static final RecipeType<CrushingRecipe> TYPE = new RecipeType<>(UID, CrushingRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final Component title;

    public CrushingRecipeCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(98, 38);
        this.icon = helper.createDrawableItemStack(new ItemStack(ModBlocks.CRUSHER.get()));
        this.title = Component.translatable("jei.techmod.crushing");
    }

    @Override
    public RecipeType<CrushingRecipe> getRecipeType() {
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
    public void setRecipe(IRecipeLayoutBuilder builder, CrushingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 6, 11).addItemStack(recipe.input());
        builder.addSlot(RecipeIngredientRole.OUTPUT, 58, 11).addItemStack(recipe.output());
        recipe.secondary().ifPresent(stack ->
                builder.addSlot(RecipeIngredientRole.OUTPUT, 78, 11).addItemStack(stack));
    }

}
