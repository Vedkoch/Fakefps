package com.fakefps;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public class FakeFpsClient implements ClientModInitializer {
    public static final String MOD_ID = "fakefps";

    /** How often the number changes. 20 ticks = 1 second. */
    private static final int UPDATE_TICKS = 10;
    private static final int TEXT_COLOR = 0xE6EEEEEE;

    private static FpsRange range;
    private static int fakeFps;
    private static int ticks;

    @Override
    public void onInitializeClient() {
        setRange(FakeFpsConfig.load());

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "main"));

        // UNKNOWN = not bound. The player picks a key in Options > Controls.
        KeyMapping menuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.fakefps.menu",
                InputConstants.Type.KEYBOARD,
                InputConstants.UNKNOWN.getValue(),
                category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.consumeClick()) {
                client.gui.setScreen(new FakeFpsScreen(null));
            }
            if (++ticks >= UPDATE_TICKS) {
                reroll();
            }
        });

        // Attached to a vanilla element so that F1 hides it too
        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath(MOD_ID, "counter"),
                FakeFpsClient::drawCounter);
    }

    private static void drawCounter(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        Minecraft client = Minecraft.getInstance();
        // Hidden while F3 is open; F3 itself keeps showing the real FPS
        if (client.debugEntries.isOverlayVisible()) {
            return;
        }
        graphics.text(client.font, fakeFps + " FPS", 2, 2, TEXT_COLOR, false);
    }

    private static void reroll() {
        ticks = 0;
        fakeFps = range.randomFps();
    }

    public static FpsRange getRange() {
        return range;
    }

    public static void setRange(FpsRange newRange) {
        range = newRange;
        reroll();
    }
}
