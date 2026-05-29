package com.logan.techmod.menu;

import com.logan.techmod.block.entity.MelterBlockEntity;
import com.logan.techmod.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.ItemStackHandler;

public class MelterMenu extends MachineMenu {
    public MelterMenu(int id, Inventory playerInventory, BlockPos pos) {
        super(ModMenus.MELTER.get(), id, playerInventory, pos, ModBlocks.MELTER.get(),
                1, 1, MachineLayout.MELTER, 4);
    }

    public MelterMenu(int id, Inventory playerInventory, MelterBlockEntity blockEntity) {
        super(ModMenus.MELTER.get(), id, playerInventory, blockEntity, ModBlocks.MELTER.get(),
                1, MachineLayout.MELTER, 4);
    }

    @Override
    protected void addMachineSlots(ItemStackHandler handler) {
        addSlot(handler, 0, 56, 35);
    }
}
