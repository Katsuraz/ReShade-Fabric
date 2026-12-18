package dev.katsuraz.reshade.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ReShadeFabricClient implements ClientModInitializer {
    public static final String MOD_ID = "reshade_fabric";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("ReShade-Fabric initialized. Performance instrumentation is the next milestone.");
    }
}
