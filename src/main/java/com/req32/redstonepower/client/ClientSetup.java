package com.req32.redstonepower.client;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Client-only bootstrap. Never loaded on a dedicated server.
 */
public final class ClientSetup {
    /** Default key: H (hex). Rebinding works through the normal Controls screen. */
    public static final KeyMapping OPEN_CONVERTER = new KeyMapping(
            "key.redstonepower.converter",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_H,
            KeyMapping.Category.MISC);

    private ClientSetup() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener(RegisterGuiLayersEvent.class, RedstonePowerHud::onRegisterGuiLayers);
        modBus.addListener(RegisterKeyMappingsEvent.class, ClientSetup::onRegisterKeyMappings);
        NeoForge.EVENT_BUS.addListener(ClientSetup::onClientTick);
    }

    private static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_CONVERTER);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        while (OPEN_CONVERTER.consumeClick()) {
            if (mc.screen == null && mc.level != null) {
                mc.setScreen(new HexConverterScreen());
            }
        }
    }
}
