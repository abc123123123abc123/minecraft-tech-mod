package com.logan.techmod.util;

import com.logan.techmod.component.Purity;
import com.logan.techmod.item.ProspectorPickItem;
import com.logan.techmod.registry.ModBlocks;
import com.logan.techmod.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public final class TinOreDrops {
    private TinOreDrops() {}

    public static boolean isTinOre(BlockState state) {
        return state.is(ModBlocks.TIN_ORE.get()) || state.is(ModBlocks.DEEPSLATE_TIN_ORE.get());
    }

    public static List<ItemStack> rollsFor(ServerLevel level, ItemStack tool) {
        int purity = purityForTool(tool);
        List<ItemStack> drops = new ArrayList<>();
        drops.add(Purity.copyWithPurity(new ItemStack(ModItems.CRUSHED_TIN.get()), 2, purity));
        if (purity < Purity.IRON_TOOL || level.random.nextFloat() < 0.55f) {
            int gangueCount = purity < Purity.BASIC_TOOL ? 2 + level.random.nextInt(2) : 1;
            drops.add(new ItemStack(ModItems.GANGUE.get(), gangueCount));
        }
        return drops;
    }

    public static int purityForTool(ItemStack tool) {
        if (tool.getItem() instanceof ProspectorPickItem) {
            return Purity.PROSPECTOR_TOOL;
        }
        if (tool.getItem() instanceof PickaxeItem pickaxe) {
            if (pickaxe.getTier() == Tiers.DIAMOND || pickaxe.getTier() == Tiers.NETHERITE) {
                return 620;
            }
            if (pickaxe.getTier() == Tiers.IRON) {
                return Purity.IRON_TOOL;
            }
            if (pickaxe.getTier() == Tiers.STONE) {
                return Purity.BASIC_TOOL;
            }
        }
        return Purity.IMPURE_TOOL;
    }
}
