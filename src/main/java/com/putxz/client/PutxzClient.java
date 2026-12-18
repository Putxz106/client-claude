package com.putxz.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class PutxzClient implements ClientModInitializer {
    public static final String MOD_ID = "putxzclient";
    public static KeyMapping PANEL_KEY;
    public static KeyMapping ZOOM_KEY;

    @Override
    public void onInitializeClient() {
        PutxzConfig.get();

        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));
        PANEL_KEY = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.putxzclient.panel", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
        ZOOM_KEY = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.putxzclient.zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C, category));

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(MOD_ID, "hud"), new PutxzHud());

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (PANEL_KEY.consumeClick()) {
                if (mc.screen == null) mc.setScreen(new PanelScreen());
            }
            ZoomHandler.tick();
            MinecartScanner.tick(mc);
        });
    }
}
