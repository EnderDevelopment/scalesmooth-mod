package com.enderdevelopment.smoothguiscale;

import net.minecraft.client.OptionInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.Locale;

/**
 * A game option that lets the player pick fractional GUI scales
 * (1.0, 1.1, ... 4.0). Works in tenths so the value is exact, and
 * persists through the mod config.
 */
public final class SmoothGuiScaleOption {

    private static final int MIN_TENTHS = 10; // scale 1.0
    private static final int MAX_TENTHS = 40; // scale 4.0

    private SmoothGuiScaleOption() {}

    /**
     * Builds the OptionInstance for the fractional GUI scale, backed by the
     * mod config. The value is stored in options.txt like a vanilla option.
     */
    public static OptionInstance<Integer> create() {
        OptionInstance.CaptionBasedToString<Integer> toString =
            (caption, tenths) -> Component.translatable(
                "smoothguiscale.scale.label",
                String.format(Locale.ROOT, "%.1f", tenths / 10.0f));

        com.mojang.serialization.Codec<Integer> codec =
            com.mojang.serialization.Codec.intRange(MIN_TENTHS, MAX_TENTHS);

        return new OptionInstance<>(
            "smoothguiscale.scale",
            OptionInstance.noTooltip(),
            toString,
            new OptionInstance.IntRange(MIN_TENTHS, MAX_TENTHS),
            codec,
            SmoothGuiScaleConfig.get().scaleTenths,
            tenths -> {
                SmoothGuiScaleConfig config = SmoothGuiScaleConfig.get();
                config.scaleTenths = Mth.clamp(tenths, MIN_TENTHS, MAX_TENTHS);
                config.save();
            }
        );
    }
}
