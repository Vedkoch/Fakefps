package com.fakefps;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;

public class FakeFpsScreen extends Screen {
    private final Screen parent;

    public FakeFpsScreen(Screen parent) {
        super(Component.translatable("screen.fakefps.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 40;

        for (FpsRange range : FpsRange.values()) {
            boolean selected = range == FakeFpsClient.getRange();
            String text = selected ? "> " + range.label() + " <" : range.label();

            this.addRenderableWidget(Button.builder(Component.literal(text), button -> {
                FakeFpsClient.setRange(range);
                FakeFpsConfig.save(range);
                this.rebuildWidgets();
            }).pos(x, y).width(200).build());
            y += 24;
        }

        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                .pos(x, y + 12).width(200).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.centeredText(this.font, this.title, this.width / 2, this.height / 2 - 72, CommonColors.WHITE);
        graphics.centeredText(this.font, Component.translatable("screen.fakefps.subtitle"),
                this.width / 2, this.height / 2 - 58, CommonColors.LIGHT_GRAY);
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}
