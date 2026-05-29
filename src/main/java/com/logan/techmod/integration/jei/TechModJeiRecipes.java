package com.logan.techmod.integration.jei;

import com.logan.techmod.component.Purity;
import com.logan.techmod.integration.jei.recipe.CastingRecipe;
import com.logan.techmod.integration.jei.recipe.CrushingRecipe;
import com.logan.techmod.integration.jei.recipe.MeltingRecipe;
import com.logan.techmod.integration.jei.recipe.WashingRecipe;
import com.logan.techmod.registry.ModBlocks;
import com.logan.techmod.registry.ModFluids;
import com.logan.techmod.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class TechModJeiRecipes {
    private TechModJeiRecipes() {}

    public static List<CrushingRecipe> crushingRecipes() {
        List<CrushingRecipe> list = new ArrayList<>();
        list.add(new CrushingRecipe(
                new ItemStack(ModItems.TIN_ORE_ITEM.get()),
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 2, 480),
                Optional.of(new ItemStack(ModItems.GANGUE.get(), 2))));
        list.add(new CrushingRecipe(
                new ItemStack(ModItems.DEEPSLATE_TIN_ORE_ITEM.get()),
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 2, 480),
                Optional.of(new ItemStack(ModItems.GANGUE.get(), 2))));
        list.add(new CrushingRecipe(
                new ItemStack(ModItems.RAW_TIN.get()),
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 2, 560),
                Optional.empty()));
        list.add(new CrushingRecipe(
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, 400),
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, 540),
                Optional.empty()));
        return list;
    }

    public static List<WashingRecipe> washingRecipes() {
        return List.of(new WashingRecipe(
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, 450),
                100,
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, 690),
                Optional.of(new ItemStack(ModItems.GANGUE.get()))));
    }

    public static List<MeltingRecipe> meltingRecipes() {
        List<MeltingRecipe> list = new ArrayList<>();
        list.add(new MeltingRecipe(
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, 300),
                new FluidStack(ModFluids.MOLTEN_TIN.get(), 43)));
        list.add(new MeltingRecipe(
                Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 1, 1000),
                new FluidStack(ModFluids.MOLTEN_TIN.get(), ModFluids.INGOT_MB)));
        return list;
    }

    public static List<CastingRecipe> castingRecipes() {
        return List.of(new CastingRecipe(
                new FluidStack(ModFluids.MOLTEN_TIN.get(), ModFluids.INGOT_MB),
                Optional.of(new ItemStack(ModItems.PLATE_MOLD.get())),
                new ItemStack(ModItems.TIN_INGOT.get())));
    }

    public static List<Component> crushedTinInfo() {
        return List.of(
                Component.translatable("jei.techmod.crushed_tin.1"),
                Component.translatable("jei.techmod.crushed_tin.2"));
    }

    public static List<Component> prospectorInfo() {
        return List.of(Component.translatable("jei.techmod.prospector_pick"));
    }

    public static ItemStack waterStack(int mb) {
        return new ItemStack(Items.WATER_BUCKET);
    }

    public static FluidStack waterFluid(int mb) {
        return new FluidStack(Fluids.WATER, mb);
    }
}
