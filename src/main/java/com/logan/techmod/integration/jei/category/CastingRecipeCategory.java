package com.logan.techmod.integration.jei.category;

import com.logan.techmod.TechMod;
import com.logan.techmod.integration.jei.recipe.CastingRecipe;
import com.logan.techmod.registry.ModBlocks;
import com.logan.techmod.registry.ModFluids;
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

public class CastingRecipeCategory implements IRecipeCategory<CastingRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(TechMod.MODID, "casting");
    public static final RecipeType<CastingRecipe> TYPE = new RecipeType<>(UID, CastingRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final Component title;

    public CastingRecipeCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(108, 38);
        this.icon = helper.createDrawableItemStack(new ItemStack(ModBlocks.CASTING_BASIN.get()));
        this.title = Component.translatable("jei.techmod.casting");
    }

    @Override
    public RecipeType<CastingRecipe> getRecipeType() {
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
    public void setRecipe(IRecipeLayoutBuilder builder, CastingRecipe recipe, IFocusGroup focuses) {
        var input = recipe.inputFluid();
        builder.addSlot(RecipeIngredientRole.INPUT, 4, 11)
                .addFluidStack(input.getFluid(), input.getAmount())
                .setFluidRenderer(ModFluids.INGOT_MB * 2, true, 16, 16);
        recipe.mold().ifPresent(mold ->
                builder.addSlot(RecipeIngredientRole.CATALYST, 28, 11).addItemStack(mold));
        builder.addSlot(RecipeIngredientRole.OUTPUT, 68, 11).addItemStack(recipe.output());
    }
}
