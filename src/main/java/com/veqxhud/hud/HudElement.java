package com.vqexhud.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;

public abstract class HudElement {
    private boolean dragging = false;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    public abstract int getX();
    public abstract void setX(int x);
    public abstract int getY();
    public abstract void setY(int y);
    public abstract int getWidth();
    public abstract int getHeight();
    public abstract boolean isEnabled();
    public abstract String getText();

    public void render(MatrixStack matrices, boolean editMode, int mouseX, int mouseY) {
        if (!isEnabled()) return;

        if (dragging && editMode) {
            setX(mouseX - dragOffsetX);
            setY(mouseY - dragOffsetY);
        }

        MinecraftClient client = MinecraftClient.getInstance();
        int x = getX();
        int y = getY();
        int w = getWidth();
        int h = getHeight();

        // Arka plan kutusu
        DrawableHelper.fill(matrices, x, y, x + w, y + h, 0x90121218);

        // Menüdeyken sürüklenebilir çerçeve
        if (editMode) {
            int borderColor = 0xFF00D4FF;
            DrawableHelper.fill(matrices, x, y, x + w, y + 1, borderColor);
            DrawableHelper.fill(matrices, x, y + h - 1, x + w, y + h, borderColor);
            DrawableHelper.fill(matrices, x, y, x + 1, y + h, borderColor);
            DrawableHelper.fill(matrices, x + w - 1, y, x + w, y + h, borderColor);
        }

        client.textRenderer.drawWithShadow(matrices, getText(), x + 4, y + 3, 0xFFFFFF);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button, boolean editMode) {
        if (!editMode || !isEnabled() || button != 0) return false;
        if (mouseX >= getX() && mouseX <= getX() + getWidth() && mouseY >= getY() && mouseY <= getY() + getHeight()) {
            dragging = true;
            dragOffsetX = (int) mouseX - getX();
            dragOffsetY = (int) mouseY - getY();
            return true;
        }
        return false;
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && dragging) {
            dragging = false;
            return true;
        }
        return false;
    }
}
