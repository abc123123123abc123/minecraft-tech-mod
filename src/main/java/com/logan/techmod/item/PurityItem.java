package com.logan.techmod.item;

import com.logan.techmod.component.Purity;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class PurityItem extends Item {
    public PurityItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Purity.appendTooltip(stack, tooltip);
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
