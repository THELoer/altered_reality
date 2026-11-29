package com.alteredreality.client;

import com.alteredreality.menu.LaboratoryMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class LaboratoryScreen extends AbstractContainerScreen<LaboratoryMenu> {
    private Button operationButton;

    public LaboratoryScreen(LaboratoryMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 244;
        this.imageHeight = 214;
        this.inventoryLabelY = 122;
    }

    @Override protected void init() {
        super.init();
        operationButton = addRenderableWidget(Button.builder(operationLabel(), button -> {
            if (minecraft != null && minecraft.gameMode != null) {
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0);
            }
        }).bounds(leftPos + 12, topPos + 88, 220, 20).build());
    }

    private Component operationLabel() {
        return Component.translatable("screen.alteredreality.laboratory.action." + menu.getStage());
    }

    @Override protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos, y = topPos;
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFF171B1E);
        graphics.fill(x + 4, y + 4, x + imageWidth - 4, y + 24, 0xFF30383D);
        graphics.fill(x + 7, y + 28, x + imageWidth - 7, y + 82, 0xFF22292D);
        graphics.fill(x + 8, y + 29, x + imageWidth - 8, y + 30, 0xFF68747A);
        graphics.fill(x + 8, y + 81, x + imageWidth - 8, y + 82, 0xFF68747A);
        graphics.fill(x + 12, y + 116, x + imageWidth - 12, y + 185, 0xFF252C30);
        graphics.fill(x + 8, y + 186, x + imageWidth - 8, y + 211, 0xFF30383D);
        int[] slotX = {12, 48, 84, 120, 156, 192};
        for (int sx : slotX) {
            graphics.fill(x + sx, y + 34, x + sx + 26, y + 60, 0xFF111518);
            graphics.fill(x + sx + 1, y + 35, x + sx + 25, y + 59, 0xFF3A444A);
        }
        graphics.fill(x + 12, y + 72, x + 232, y + 79, 0xFF101416);
        int qualityWidth = (int)(220.0F * Math.max(0, Math.min(100, menu.getQuality())) / 100.0F);
        if (qualityWidth > 0) graphics.fill(x + 12, y + 72, x + 12 + qualityWidth, y + 79, 0xFFB27A3E);
    }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 10, 10, 0xFFE4E7E8, false);
        graphics.drawString(font, Component.translatable("screen.alteredreality.laboratory.inputs"), 12, 27, 0xFFB8C0C4, false);
        graphics.drawString(font, Component.translatable("screen.alteredreality.laboratory.stage",
                Component.translatable("screen.alteredreality.laboratory.stage_name." + menu.getStage())),
                12, 62, 0xFFD6A36A, false);
        graphics.drawString(font, Component.translatable("screen.alteredreality.laboratory.quality",
                menu.getQuality()), 12, 102, 0xFFB8C0C4, false);
        graphics.drawString(font, Component.translatable("container.inventory"), 13, 121, 0xFFE0E3E4, false);
    }

    @Override public void containerTick() {
        super.containerTick();
        if (operationButton != null) operationButton.setMessage(operationLabel());
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
