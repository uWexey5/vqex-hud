package com.vqexhud.screen;

import com.vqexhud.config.HudConfig;
import com.vqexhud.hud.HudElement;
import com.vqexhud.render.HudOverlayRenderer;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class VqexMenuScreen extends Screen {
    private static final String[] PRESET_LABELS = {"16:9", "4:3", "21:9", "1:1"};
    private static final float[] PRESET_RATIOS = {
            16.0f / 9.0f,
            4.0f / 3.0f,
            21.0f / 9.0f,
            1.0f
    };
    private int presetIndex = 0;

    public VqexMenuScreen() {
        super(new LiteralText("VqexHUD Menu"));
    }

    @Override
    protected void init() {
        int left = 18;
        int top = 42;
        int btnW = 156;
        int h = 20;

        addDrawableChild(new ButtonWidget(left, top, btnW, h,
                new LiteralText(statusText("FPS HUD", HudConfig.fpsEnabled)), b -> {
            HudConfig.fpsEnabled = !HudConfig.fpsEnabled;
            b.setMessage(new LiteralText(statusText("FPS HUD", HudConfig.fpsEnabled)));
        }));

        addDrawableChild(new ButtonWidget(left, top + 24, btnW, h,
                new LiteralText(statusText("CPS HUD", HudConfig.cpsEnabled)), b -> {
            HudConfig.cpsEnabled = !HudConfig.cpsEnabled;
            b.setMessage(new LiteralText(statusText("CPS HUD", HudConfig.cpsEnabled)));
        }));

        addDrawableChild(new ButtonWidget(left, top + 48, btnW, h,
                new LiteralText(statusText("ViewModel", HudConfig.viewModelEnabled)), b -> {
            HudConfig.viewModelEnabled = !HudConfig.viewModelEnabled;
            b.setMessage(new LiteralText(statusText("ViewModel", HudConfig.viewModelEnabled)));
        }));

        addDrawableChild(new ButtonWidget(left, top + 72, 76, h,
                new LiteralText(statusText("AR", HudConfig.aspectRatioEnabled)), b -> {
            HudConfig.aspectRatioEnabled = !HudConfig.aspectRatioEnabled;
            b.setMessage(new LiteralText(statusText("AR", HudConfig.aspectRatioEnabled)));
        }));

        addDrawableChild(new ButtonWidget(left + 80, top + 72, 76, h,
                new LiteralText("§b" + HudConfig.aspectLabel), b -> {
            presetIndex = (presetIndex + 1) % PRESET_LABELS.length;
            HudConfig.aspectLabel = PRESET_LABELS[presetIndex];
            HudConfig.aspectRatio = PRESET_RATIOS[presetIndex];
            b.setMessage(new LiteralText("§b" + HudConfig.aspectLabel));
        }));

        addDrawableChild(new ButtonWidget(left, top + 98, 76, h, new LiteralText("§cHand -"), b -> {
            HudConfig.handScale = Math.max(0.2f, round1(HudConfig.handScale - 0.1f));
            HudConfig.save();
        }));
        addDrawableChild(new ButtonWidget(left + 80, top + 98, 76, h, new LiteralText("§aHand +"), b -> {
            HudConfig.handScale = Math.min(2.5f, round1(HudConfig.handScale + 0.1f));
            HudConfig.save();
        }));

        addDrawableChild(new ButtonWidget(left, top + 122, 76, h, new LiteralText("§cItem -"), b -> {
            HudConfig.itemScale = Math.max(0.2f, round1(HudConfig.itemScale - 0.1f));
            HudConfig.save();
        }));
        addDrawableChild(new ButtonWidget(left + 80, top + 122, 76, h, new LiteralText("§aItem +"), b -> {
            HudConfig.itemScale = Math.min(2.5f, round1(HudConfig.itemScale + 0.1f));
            HudConfig.save();
        }));

        addDrawableChild(new ButtonWidget(left, top + 146, btnW, h, new LiteralText("§eReset All"), b -> {
            HudConfig.handScale = 1.0f;
            HudConfig.itemScale = 1.0f;
            HudConfig.posX = 0.0f;
            HudConfig.posY = 0.0f;
            HudConfig.posZ = 0.0f;
            HudConfig.aspectRatio = 16.0f / 9.0f;
            HudConfig.aspectLabel = "16:9";
            HudConfig.save();
        }));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        int x1 = 12;
        int y1 = 14;
        int x2 = 180;
        int y2 = 232;

        // Koyu cam panel + neon çerçeve
        DrawableHelper.fill(matrices, x1, y1, x2, y2, 0xCC0B0D14);
        DrawableHelper.fill(matrices, x1, y1, x2, y1 + 2, 0xFF00D4FF);
        DrawableHelper.fill(matrices, x1, y2 - 1, x2, y2, 0xFF00D4FF);
        DrawableHelper.fill(matrices, x1, y1, x1 + 1, y2, 0xFF00D4FF);
        DrawableHelper.fill(matrices, x2 - 1, y1, x2, y2, 0xFF00D4FF);

        drawCenteredText(matrices, textRenderer, "§bVqex§fHUD", (x1 + x2) / 2, 20, 0xFFFFFF);
        drawCenteredText(matrices, textRenderer, "§7Drag HUD boxes on screen", (x1 + x2) / 2, 30, 0x9CA3AF);

        textRenderer.drawWithShadow(matrices, "§7Hand: §f" + HudConfig.handScale + "x", 18, 212, 0xE5E7EB);
        textRenderer.drawWithShadow(matrices, "§7Item: §f" + HudConfig.itemScale + "x", 104, 212, 0xE5E7EB);

        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (HudElement element : HudOverlayRenderer.ELEMENTS) {
            if (element.mouseClicked(mouseX, mouseY, button, true)) {
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (HudElement element : HudOverlayRenderer.ELEMENTS) {
            if (element.mouseReleased(mouseX, mouseY, button)) {
                return true;
            }
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static String statusText(String label, boolean enabled) {
        return label + ": " + (enabled ? "§aON" : "§cOFF");
    }

    private static float round1(float val) {
        return Math.round(val * 10.0f) / 10.0f;
    }
}
