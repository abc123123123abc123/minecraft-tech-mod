package com.logan.techmod.client;

import com.logan.techmod.menu.MachineLayout;
import com.logan.techmod.menu.MachineMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;

public class MachineScreen extends AbstractContainerScreen<MachineMenu> {
    private static final ResourceLocation FURNACE_GUI =
            ResourceLocation.withDefaultNamespace("textures/gui/container/furnace.png");

    public MachineScreen(MachineMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        this.titleLabelX = 8;
        this.titleLabelY = 6;
        this.inventoryLabelX = 8;
        this.inventoryLabelY = 72;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        graphics.blit(FURNACE_GUI, x, y, 0, 0, this.imageWidth, this.imageHeight, 256, 256);

        int progress = this.menu.getData().get(0);
        int max = Math.max(1, this.menu.getData().get(1));
        int arrowWidth = Mth.clamp(progress * 24 / max, 0, 24);
        if (arrowWidth > 0) {
            graphics.blit(FURNACE_GUI, x + 79, y + 35, 176, 14, arrowWidth, 16, 256, 256);
        }

        if (this.menu.hasFluidBar()) {
            renderFluidBar(graphics, x, y);
        }
    }

    private void renderFluidBar(GuiGraphics graphics, int x, int y) {
        int amount = this.menu.getData().get(2);
        int capacity = Math.max(1, this.menu.getData().get(3));
        int barX = switch (this.menu.getLayout()) {
            case MELTER -> x + 98;
            default -> x + 74;
        };
        int barY = this.menu.getLayout() == MachineLayout.MELTER ? y + 18 : y + 17;
        int barW = 12;
        int barH = 34;

        graphics.fill(barX, barY, barX + barW, barY + barH, 0xFF8B8B8B);
        int fillH = Mth.clamp(amount * barH / capacity, 0, barH);
        if (fillH > 0) {
            int color = this.menu.getLayout() == MachineLayout.WASHER ? 0xFF3A7BD5 : 0xFFC9A227;
            graphics.fill(barX + 1, barY + barH - fillH, barX + barW - 1, barY + barH - 1, color);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        if (this.menu.hasFluidBar() && isHoveringFluidBar(mouseX, mouseY)) {
            graphics.renderTooltip(this.font,
                    Component.translatable("gui.techmod.fluid_amount",
                            this.menu.getData().get(2), this.menu.getData().get(3)),
                    mouseX, mouseY);
        }
    }

    private boolean isHoveringFluidBar(int mouseX, int mouseY) {
        int barX = this.menu.getLayout() == MachineLayout.MELTER ? this.leftPos + 98 : this.leftPos + 74;
        int barY = this.menu.getLayout() == MachineLayout.MELTER ? this.topPos + 18 : this.topPos + 17;
        return mouseX >= barX && mouseX < barX + 12 && mouseY >= barY && mouseY < barY + 34;
    }
}
