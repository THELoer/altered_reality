package com.alteredreality.client;

import com.alteredreality.menu.LaboratoryMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class LaboratoryScreen extends AbstractContainerScreen<LaboratoryMenu> {
    public LaboratoryScreen(LaboratoryMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 208;
        this.imageHeight = 190;
        this.inventoryLabelY = 94;
    }

    @Override protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos, y = topPos;
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFF171B1E);
        graphics.fill(x + 4, y + 4, x + imageWidth - 4, y + 24, 0xFF30383D);
        graphics.fill(x + 7, y + 28, x + imageWidth - 7, y + 87, 0xFF22292D);
        graphics.fill(x + 8, y + 29, x + imageWidth - 8, y + 30, 0xFF68747A);
        graphics.fill(x + 8, y + 86, x + imageWidth - 8, y + 87, 0xFF68747A);
        graphics.fill(x + 12, y + 99, x + imageWidth - 12, y + 157, 0xFF252C30);
        graphics.fill(x + 8, y + 158, x + imageWidth - 8, y + 187, 0xFF30383D);
        // Recessed industrial slot wells.
        int[] slotX = {31, 67, 103, 157};
        for (int sx : slotX) {
            graphics.fill(x + sx, y + 34, x + sx + 26, y + 60, 0xFF111518);
            graphics.fill(x + sx + 1, y + 35, x + sx + 25, y + 59, 0xFF3A444A);
        }
        graphics.fill(x + 16, y + 69, x + 192, y + 77, 0xFF101416);
        int width = (int)(176.0F * Math.min(1.0F, menu.getProgress() / (float)menu.getMaxProgress()));
        if (width > 0) graphics.fill(x + 16, y + 69, x + 16 + width, y + 77, 0xFFB27A3E);
        graphics.fill(x + 145, y + 69, x + 148, y + 77, 0xFF6D777C);
    }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 10, 10, 0xFFE4E7E8, false);
        graphics.drawString(font, Component.translatable("screen.alteredreality.laboratory.inputs"), 12, 27, 0xFFB8C0C4, false);
        Component status = menu.getActiveRecipe() < 0
                ? Component.translatable("screen.alteredreality.laboratory.idle")
                : Component.translatable("screen.alteredreality.laboratory.processing");
        graphics.drawString(font, status, 12, 78, 0xFFD6A36A, false);
        graphics.drawString(font, Component.translatable("container.inventory"), 13, 93, 0xFFE0E3E4, false);
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
