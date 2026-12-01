package com.veqxhud.hud;

import com.veqxhud.config.HudConfig;
import net.minecraft.client.MinecraftClient;

public class FpsHud extends HudElement {
    private static int currentFps = 0;

    public static void tick(MinecraftClient client) {
        currentFps = client.getCurrentFps();
    }

    @Override public int getX() { return HudConfig.fpsX; }
    @Override public void setX(int x) { HudConfig.fpsX = x; }
    @Override public int getY() { return HudConfig.fpsY; }
    @Override public void setY(int y) { HudConfig.fpsY = y; }
    @Override public int getWidth() { return 64; }
    @Override public int getHeight() { return 14; }
    @Override public boolean isEnabled() { return HudConfig.fpsEnabled; }
    @Override public String getText() { return "FPS: " + currentFps; }
}
