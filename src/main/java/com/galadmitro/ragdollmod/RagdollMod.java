package com.galadmitro.ragdoll;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(RagdollAgain.MOD_ID)
public class RagdollAgain {
    public static final String MOD_ID = "ragdoll_again";
    public static final Logger LOGGER = LogManager.getLogger();

    public RagdollAgain(IEventBus modEventBus) {
        modEventBus.addListener(this::setup);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("Ragdoll Again loaded successfully.");
    }
}