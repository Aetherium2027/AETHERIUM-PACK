package com.aetherium.pack;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Client entry point for shared AETHERIUM rendering primitives and future screen adapters. */
public final class AetheriumPackClient implements ClientModInitializer {
    public static final String MOD_ID = "aetherium_pack";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("AETHERIUM Pack 0.1.0 rendering primitives registered.");
    }
}
