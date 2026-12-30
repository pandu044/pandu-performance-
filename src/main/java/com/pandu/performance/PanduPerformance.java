
package com.pandu.performance;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PanduPerformance implements ClientModInitializer {

    public static final String MOD_ID = "panduperformance";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {

        LOGGER.info("================================");
        LOGGER.info("PANDU PERFORMANCE LOADED");
        LOGGER.info("Minecraft 1.21.11");
        LOGGER.info("FPS Optimization System Ready");
        LOGGER.info("================================");

    }
}
