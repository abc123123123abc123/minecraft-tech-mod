package com.logan.techmod.component;

import com.logan.techmod.registry.ModDataComponents;
import com.logan.techmod.registry.ModFluids;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/** Ore purity in permille (0–1000). Higher purity → better melt yield. */
public final class Purity {
    public static final int MAX = 1000;
    public static final int IMPURE_TOOL = 280;
    public static final int BASIC_TOOL = 420;
    public static final int IRON_TOOL = 520;
    public static final int PROSPECTOR_TOOL = 760;

    private Purity() {}

    public static int clamp(int value) {
        return Math.max(0, Math.min(MAX, value));
    }

    public static int get(ItemStack stack) {
        Integer value = stack.get(ModDataComponents.PURITY.get());
        return value == null ? 0 : clamp(value);
    }

    public static ItemStack withPurity(ItemStack stack, int purity) {
        stack.set(ModDataComponents.PURITY.get(), clamp(purity));
        return stack;
    }

    public static ItemStack copyWithPurity(ItemStack template, int count, int purity) {
        ItemStack stack = template.copyWithCount(count);
        return withPurity(stack, purity);
    }

    public static float yieldFactor(int purity) {
        return clamp(purity) / (float) MAX;
    }

    public static int meltMillibuckets(int purity, int baseMb) {
        return Math.max(1, Math.round(baseMb * yieldFactor(purity)));
    }

    public static void appendTooltip(ItemStack stack, List<Component> tooltip) {
        if (!stack.has(ModDataComponents.PURITY.get())) {
            return;
        }
        int purity = get(stack);
        tooltip.add(Component.translatable("tooltip.techmod.purity", purity / 10.0f));
        tooltip.add(Component.translatable("tooltip.techmod.melt_yield",
                meltMillibuckets(purity, ModFluids.INGOT_MB) / (float) ModFluids.INGOT_MB * 100f));
    }
}
