package com.yourname.ragdollmod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(RagdollMod.MODID)
public class RagdollMod {
    public static final String MODID = "ragdollmod";
    public static final Logger LOGGER = LogManager.getLogger();

    public RagdollMod(IEventBus modEventBus) {
        modEventBus.addListener(this::setup);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("Initializing Sable Ragdoll Mod integration...");
    }
}