package com.enderdevelopment.smoothguiscale;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SmoothGuiScaleMod implements ModInitializer {
    public static final String MOD_ID = "smoothguiscale";
    public static final Logger LOGGER = LoggerFactory.getLogger("SmoothGuiScale");

    @Override
    public void onInitialize() {
        SmoothGuiScaleConfig.load();
        LOGGER.info("Smooth GUI Scale loaded");
    }
}
