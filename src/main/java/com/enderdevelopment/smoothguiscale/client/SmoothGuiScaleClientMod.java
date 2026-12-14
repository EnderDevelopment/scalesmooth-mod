package com.enderdevelopment.smoothguiscale.client;

import com.enderdevelopment.smoothguiscale.SmoothGuiScaleConfig;
import net.fabricmc.api.ClientModInitializer;

public class SmoothGuiScaleClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SmoothGuiScaleConfig.load();
    }
}
