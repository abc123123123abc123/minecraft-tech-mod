package com.logan.techmod.menu;

import com.logan.techmod.block.entity.WasherBlockEntity;
import com.logan.techmod.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.ItemStackHandler;

public class WasherMenu extends MachineMenu {
    public WasherMenu(int id, Inventory playerInventory, BlockPos pos) {
        super(ModMenus.ORE_WASHER.get(), id, playerInventory, pos, ModBlocks.ORE_WASHER.get(),
                3, 3, MachineLayout.WASHER, 4);
    }

    public WasherMenu(int id, Inventory playerInventory, WasherBlockEntity blockEntity) {
        super(ModMenus.ORE_WASHER.get(), id, playerInventory, blockEntity, ModBlocks.ORE_WASHER.get(),
                3, MachineLayout.WASHER, 4);
    }

    @Override
    protected void addMachineSlots(ItemStackHandler handler) {
        addSlot(handler, 0, 56, 17);
        addSlot(handler, 1, 116, 17);
        addSlot(handler, 2, 116, 35);
    }
}
