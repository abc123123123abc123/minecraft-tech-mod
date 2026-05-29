package com.logan.techmod.menu;

import com.logan.techmod.block.entity.CastingBasinBlockEntity;
import com.logan.techmod.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.ItemStackHandler;

public class CastingBasinMenu extends MachineMenu {
    public CastingBasinMenu(int id, Inventory playerInventory, BlockPos pos) {
        super(ModMenus.CASTING_BASIN.get(), id, playerInventory, pos, ModBlocks.CASTING_BASIN.get(),
                2, 2, MachineLayout.CASTING, 4);
    }

    public CastingBasinMenu(int id, Inventory playerInventory, CastingBasinBlockEntity blockEntity) {
        super(ModMenus.CASTING_BASIN.get(), id, playerInventory, blockEntity, ModBlocks.CASTING_BASIN.get(),
                2, MachineLayout.CASTING, 4);
    }

    @Override
    protected void addMachineSlots(ItemStackHandler handler) {
        addSlot(handler, 0, 56, 17);
        addSlot(handler, 1, 116, 17);
    }
}
