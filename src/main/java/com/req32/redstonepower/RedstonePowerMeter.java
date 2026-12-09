package com.req32.redstonepower;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

import com.req32.redstonepower.client.ClientSetup;

@Mod(RedstonePowerMeter.MODID)
public class RedstonePowerMeter {
    public static final String MODID = "redstonepower";

    public RedstonePowerMeter(IEventBus modBus) {
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ClientSetup.register(modBus);
        }
    }
}
