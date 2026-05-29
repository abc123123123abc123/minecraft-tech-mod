package com.logan.techmod.integration.jei;

import com.logan.techmod.TechMod;
import com.logan.techmod.integration.jei.category.CastingRecipeCategory;
import com.logan.techmod.integration.jei.category.CrushingRecipeCategory;
import com.logan.techmod.integration.jei.category.MeltingRecipeCategory;
import com.logan.techmod.integration.jei.category.WashingRecipeCategory;
import com.logan.techmod.registry.ModBlocks;
import com.logan.techmod.registry.ModDataComponents;
import com.logan.techmod.registry.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@JeiPlugin
public class TechModJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(TechMod.MODID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        var helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new CrushingRecipeCategory(helper),
                new WashingRecipeCategory(helper),
                new MeltingRecipeCategory(helper),
                new CastingRecipeCategory(helper));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(CrushingRecipeCategory.TYPE, TechModJeiRecipes.crushingRecipes());
        registration.addRecipes(WashingRecipeCategory.TYPE, TechModJeiRecipes.washingRecipes());
        registration.addRecipes(MeltingRecipeCategory.TYPE, TechModJeiRecipes.meltingRecipes());
        registration.addRecipes(CastingRecipeCategory.TYPE, TechModJeiRecipes.castingRecipes());

        registration.addIngredientInfo(new ItemStack(ModItems.CRUSHED_TIN.get()), VanillaTypes.ITEM_STACK,
                TechModJeiRecipes.crushedTinInfo().toArray(Component[]::new));
        registration.addIngredientInfo(new ItemStack(ModItems.PROSPECTOR_PICK.get()), VanillaTypes.ITEM_STACK,
                TechModJeiRecipes.prospectorInfo().toArray(Component[]::new));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CRUSHER.get()), CrushingRecipeCategory.TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ORE_WASHER.get()), WashingRecipeCategory.TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.MELTER.get()), MeltingRecipeCategory.TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CASTING_BASIN.get()), CastingRecipeCategory.TYPE);
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.registerSubtypeInterpreter(ModItems.CRUSHED_TIN.get(), (stack, context) -> {
            if (!stack.has(ModDataComponents.PURITY.get())) {
                return IIngredientSubtypeInterpreter.NONE;
            }
            return "purity:" + stack.get(ModDataComponents.PURITY.get());
        });
    }
}
