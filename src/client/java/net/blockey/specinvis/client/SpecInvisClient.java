package net.blockey.specinvis.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class SpecInvisClient implements ClientModInitializer {
    public static boolean hideHeads = true;
    private static KeyMapping toggleKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("specinvis", "controls")
        );
        toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "Toggle Spec Visibility",
                GLFW.GLFW_KEY_H,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                hideHeads = !hideHeads;
                if (client.player != null) {
                    client.player.sendOverlayMessage(
                            Component.literal("Spectator heads: " + (hideHeads ? "hidden" : "visible"))
                    );
                }
            }
        });
    }
}
