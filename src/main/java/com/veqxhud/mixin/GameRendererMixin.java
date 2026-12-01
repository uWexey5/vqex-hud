package com.veqxhud.mixin;

import com.veqxhud.config.HudConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Window;
import net.minecraft.util.math.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    @Inject(method = "getBasicProjectionMatrix", at = @At("RETURN"), cancellable = true)
    private void onGetBasicProjectionMatrix(double fov, CallbackInfoReturnable<Matrix4f> cir) {
        if (!HudConfig.aspectRatioEnabled) return;

        MinecraftClient client = MinecraftClient.getInstance();
        Window window = client.getWindow();
        int fbWidth = window.getFramebufferWidth();
        int fbHeight = window.getFramebufferHeight();
        if (fbWidth <= 0 || fbHeight <= 0) return;

        float currentRatio = (float) fbWidth / (float) fbHeight;
        float targetRatio = HudConfig.aspectRatio;
        if (targetRatio <= 0.05f) return;

        Matrix4f matrix = cir.getReturnValue().copy();
        if (currentRatio > targetRatio) {
            matrix.multiply(Matrix4f.scale(targetRatio / currentRatio, 1.0f, 1.0f));
        } else if (currentRatio < targetRatio) {
            matrix.multiply(Matrix4f.scale(1.0f, currentRatio / targetRatio, 1.0f));
        }
        cir.setReturnValue(matrix);
    }
}
