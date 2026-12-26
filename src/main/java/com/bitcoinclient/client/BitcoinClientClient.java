
package com.bitcoinclient.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.KeyBindingHelper.Category;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class BitcoinClientClient implements ClientModInitializer {

    private static KeyBinding openMenu;

    @Override
    public void onInitializeClient() {

        Category category = Category.create(
                Identifier.of("bitcoin-client", "main")
        );

        openMenu = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.bitcoin-client.menu",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_RIGHT_SHIFT,
                        category
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new BitcoinClientScreen());
                } else if (client.currentScreen instanceof BitcoinClientScreen) {
                    client.setScreen(null);
                }
            }
        });

        System.out.println("Bitcoin Client loaded!");
    }
}
