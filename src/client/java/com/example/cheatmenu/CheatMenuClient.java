package com.example.cheatmenu;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class CheatMenuClient implements ClientModInitializer {

    public static KeyMapping openMenuKey;
    private static boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.cheatmenu.open",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                KeyMapping.Category.MISC
        ));

        EspRenderer.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean isPressed = openMenuKey.isDown();
            if (isPressed && !wasPressed) {
                if (client.player != null && client.screen == null) {
                    client.setScreen(new CheatMenuScreen());
                }
            }
            wasPressed = isPressed;

            // Flight ability tick
            if (client.player != null && CheatState.flightEnabled) {
                client.player.getAbilities().mayfly = true;
                client.player.getAbilities().flying = true;
                client.player.onUpdateAbilities();
            } else if (client.player != null && !CheatState.flightEnabled) {
                if (client.player.getAbilities().mayfly && !client.player.isCreative()) {
                    client.player.getAbilities().mayfly = false;
                    client.player.getAbilities().flying = false;
                    client.player.onUpdateAbilities();
                }
            }
        });
    }
}
