package com.req32.redstonepower.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/**
 * Client-only bootstrap. Never loaded on a dedicated server.
 */
public final class ClientSetup {
    private ClientSetup() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener(RegisterGuiLayersEvent.class, RedstonePowerHud::onRegisterGuiLayers);
    }
}
