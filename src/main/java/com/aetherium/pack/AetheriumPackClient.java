package com.aetherium.pack;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/** Client entry point for the rendering engine and vanilla screen adapters. */
public final class AetheriumPackClient implements ClientModInitializer {
 public static final String MOD_ID="aetherium_pack";
 public static final Logger LOGGER=LoggerFactory.getLogger(MOD_ID);
 @Override public void onInitializeClient(){ LOGGER.info("AETHERIUM Pack engine foundation initialized."); }
}
