package com.vqexhud.render;

import com.vqexhud.hud.CpsHud;
import com.vqexhud.hud.FpsHud;
import com.vqexhud.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import java.util.List;

public class HudOverlayRenderer {
    public static final FpsHud FPS_HUD = new FpsHud();
    public static final CpsHud CPS_HUD = new CpsHud();
    public static final List<HudElement> ELEMENTS = List.of(FPS_HUD, CPS_HUD);

    public static void render(MatrixStack matrices) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        boolean editMode = client.currentScreen != null;
        double mouseX = client.mouse.getX() * client.getWindow().getScaledWidth() / Math.max(1, client.getWindow().getWidth());
        double mouseY = client.mouse.getY() * client.getWindow().getScaledHeight() / Math.max(1, client.getWindow().getHeight());

        for (HudElement element : ELEMENTS) {
            element.render(matrices, editMode, (int) mouseX, (int) mouseY);
        }
    }
}
