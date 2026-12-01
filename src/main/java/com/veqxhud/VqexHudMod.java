package com.veqxhud;

import com.veqxhud.config.HudConfig;
import com.veqxhud.hud.CpsHud;
import com.veqxhud.hud.FpsHud;
import com.veqxhud.render.HudOverlayRenderer;
import com.veqxhud.screen.VqexMenuScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class VqexHudMod implements ClientModInitializer {
    public static final String MOD_ID = "vqexhud";
    public static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        HudConfig.load();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.vqexhud.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.vqexhud.main"
        ));

        HudRenderCallback.EVENT.register((matrices, tickDelta) ->
                HudOverlayRenderer.render(matrices));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            CpsHud.tick();
            FpsHud.tick(client);

            if (openMenuKey.wasPressed() && client.currentScreen == null) {
                client.setScreen(new VqexMenuScreen());
            }
        });
    }
}
