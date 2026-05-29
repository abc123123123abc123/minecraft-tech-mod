package com.logan.techmod.menu;

import com.logan.techmod.block.entity.ProcessingBlockEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.Nullable;

public abstract class MachineMenu extends AbstractContainerMenu {
    protected final ContainerLevelAccess access;
    protected final ContainerData data;
    private final Block machineBlock;
    private final int machineSlotCount;
    private final MachineLayout layout;
    private final int syncDataSize;

    /** Client-side factory constructor (Forge menu docs). */
    protected MachineMenu(@Nullable MenuType<?> type, int id, Inventory playerInventory, BlockPos blockPos,
            Block machineBlock, int machineSlotCount, int inventorySlots, MachineLayout layout, int syncDataSize) {
        super(type, id);
        this.machineBlock = machineBlock;
        this.machineSlotCount = machineSlotCount;
        this.layout = layout;
        this.syncDataSize = syncDataSize;
        this.access = ContainerLevelAccess.NULL;
        ItemStackHandler handler = new ItemStackHandler(inventorySlots);
        this.data = new SimpleContainerData(syncDataSize);
        initSlots(playerInventory, handler);
    }

    /** Server-side constructor. */
    protected MachineMenu(@Nullable MenuType<?> type, int id, Inventory playerInventory,
            ProcessingBlockEntity blockEntity, Block machineBlock, int machineSlotCount, MachineLayout layout,
            int syncDataSize) {
        super(type, id);
        this.machineBlock = machineBlock;
        this.machineSlotCount = machineSlotCount;
        this.layout = layout;
        this.syncDataSize = syncDataSize;
        this.access = ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos());
        this.data = blockEntity.getSyncData();
        initSlots(playerInventory, blockEntity.getInventory());
    }

    private void initSlots(Inventory playerInventory, ItemStackHandler machineInventory) {
        checkContainerDataCount(data, syncDataSize);
        addDataSlots(data);
        addMachineSlots(machineInventory);
        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
    }

    protected abstract void addMachineSlots(ItemStackHandler handler);

    protected void addSlot(IItemHandler handler, int index, int x, int y) {
        addSlot(new SlotItemHandler(handler, index, x, y));
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    public ContainerData getData() {
        return data;
    }

    public MachineLayout getLayout() {
        return layout;
    }

    public boolean hasFluidBar() {
        return syncDataSize >= 4;
    }

    public int getMachineSlotCount() {
        return machineSlotCount;
    }

    protected int getShiftClickInputSlotCount() {
        return 1;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, machineBlock);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack original = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = slot.getItem();
        original = stack.copy();
        int playerStart = machineSlotCount;

        if (index < machineSlotCount) {
            if (!moveItemStackTo(stack, playerStart, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(stack, 0, getShiftClickInputSlotCount(), false)) {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        if (stack.getCount() == original.getCount()) {
            return ItemStack.EMPTY;
        }

        slot.onTake(player, stack);
        return original;
    }
}
