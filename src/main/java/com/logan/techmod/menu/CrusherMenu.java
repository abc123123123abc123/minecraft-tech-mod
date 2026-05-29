package com.logan.techmod.menu;

import com.logan.techmod.block.entity.CrusherBlockEntity;
import com.logan.techmod.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.ItemStackHandler;

public class CrusherMenu extends MachineMenu {
    public CrusherMenu(int id, Inventory playerInventory, BlockPos pos) {
        super(ModMenus.CRUSHER.get(), id, playerInventory, pos, ModBlocks.CRUSHER.get(),
                3, 3, MachineLayout.CRUSHER, 2);
    }

    public CrusherMenu(int id, Inventory playerInventory, CrusherBlockEntity blockEntity) {
        super(ModMenus.CRUSHER.get(), id, playerInventory, blockEntity, ModBlocks.CRUSHER.get(),
                3, MachineLayout.CRUSHER, 2);
    }

    @Override
    protected void addMachineSlots(ItemStackHandler handler) {
        addSlot(handler, 0, 56, 17);
        addSlot(handler, 1, 116, 17);
        addSlot(handler, 2, 116, 35);
    }
}
