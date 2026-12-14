package com.enderdevelopment.smoothguiscale.mixin;

import com.enderdevelopment.smoothguiscale.SmoothGuiScaleConfig;
import com.mojang.blaze3d.platform.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Overrides the GUI scale calculation so fractional scales (2.1, 2.2, ...)
 * produce a usable integer scale factor. A fractional scale of X.y maps to
 * integer scale X with an enlarged virtual resolution, so every element
 * still lands on a whole pixel and stays crisp.
 */
@Mixin(Window.class)
public abstract class WindowMixin {

    @Unique
    private static final int smoothguiscale$MIN_GUI_WIDTH = 320;
    @Unique
    private static final int smoothguiscale$MIN_GUI_HEIGHT = 240;

    @Inject(method = "calculateScale", at = @At("HEAD"), cancellable = true)
    private void smoothguiscale$calculateScale(int requestedScale, boolean forceEven,
                                               CallbackInfoReturnable<Integer> cir) {
        SmoothGuiScaleConfig config = SmoothGuiScaleConfig.get();
        if (!config.enabled) {
            return;
        }

        Window self = (Window) (Object) this;
        int screenWidth = self.getWidth();
        int screenHeight = self.getHeight();
        if (screenWidth <= 0 || screenHeight <= 0) {
            return;
        }

        int wantedTenths = config.scaleTenths;
        if (wantedTenths < 10) {
            return; // Below 1.0 is not meaningful; fall back to vanilla.
        }

        // Largest integer scale that still fits the window, for the "auto" case.
        int maxFitting = 1;
        while (maxFitting < 10
                && screenWidth / (maxFitting + 1) >= smoothguiscale$MIN_GUI_WIDTH
                && screenHeight / (maxFitting + 1) >= smoothguiscale$MIN_GUI_HEIGHT) {
            maxFitting++;
        }

        int effectiveTenths;
        if (requestedScale <= 0) {
            // "Auto": use the fractional scale if it fits, otherwise the largest integer scale.
            effectiveTenths = (wantedTenths / 10 <= maxFitting) ? wantedTenths : maxFitting * 10;
        } else {
            effectiveTenths = requestedScale * 10;
        }

        int wholePixels = Math.max(1, (effectiveTenths + 5) / 10);

        // Whole-number scale equal to the vanilla answer: leave vanilla untouched.
        if (effectiveTenths % 10 == 0 && requestedScale > 0 && requestedScale == wholePixels) {
            return;
        }

        cir.setReturnValue(wholePixels);
    }
}
