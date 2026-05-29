package com.logan.techmod.integration.jei.category;

import com.logan.techmod.TechMod;
import com.logan.techmod.integration.jei.recipe.MeltingRecipe;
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

public class MeltingRecipeCategory implements IRecipeCategory<MeltingRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(TechMod.MODID, "melting");
    public static final RecipeType<MeltingRecipe> TYPE = new RecipeType<>(UID, MeltingRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final Component title;

    public MeltingRecipeCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(88, 38);
        this.icon = helper.createDrawableItemStack(new ItemStack(ModBlocks.MELTER.get()));
        this.title = Component.translatable("jei.techmod.melting");
    }

    @Override
    public RecipeType<MeltingRecipe> getRecipeType() {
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
    public void setRecipe(IRecipeLayoutBuilder builder, MeltingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 6, 11).addItemStack(recipe.input());
        var output = recipe.outputFluid();
        builder.addSlot(RecipeIngredientRole.OUTPUT, 52, 11)
                .addFluidStack(output.getFluid(), output.getAmount())
                .setFluidRenderer(ModFluids.INGOT_MB * 4, true, 16, 16);
    }
}
