package com.req32.redstonepower.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.GuiLayer;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

import com.req32.redstonepower.RedstonePowerMeter;

/**
 * HUD layer: when the crosshair is aimed at redstone dust, print its power level
 * under the crosshair using vanilla's own colour ramp.
 */
public final class RedstonePowerHud implements GuiLayer {
    private static final Identifier LAYER_ID =
            Identifier.fromNamespaceAndPath(RedstonePowerMeter.MODID, "redstone_power");

    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.CROSSHAIR, LAYER_ID, new RedstonePowerHud());
    }

    @Override
    public void render(GuiGraphicsExtractor g, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.hitResult == null) {
            return;
        }
        if (mc.hitResult.getType() != HitResult.Type.BLOCK) {
            return;
        }
        if (!(mc.hitResult instanceof BlockHitResult blockHit)) {
            return;
        }
        if (mc.options.hideGui) {
            return;
        }

        BlockState state = mc.level.getBlockState(blockHit.getBlockPos());
        if (!state.is(Blocks.REDSTONE_WIRE)) {
            return;
        }

        int power = state.getValue(RedStoneWireBlock.POWER);
        Component label = Component.literal("红石强度 " + power + " / 15");

        int color = power <= 0
                ? 0xFF7F7F7F
                : (0xFF000000 | RedStoneWireBlock.getColorForPower(power));

        int centerX = g.guiWidth() / 2;
        int y = g.guiHeight() / 2 + 20;
        int textWidth = mc.font.width(label);

        g.fill(centerX - textWidth / 2 - 4, y - 2, centerX + textWidth / 2 + 4, y + 10, 0x99101010);
        g.centeredText(mc.font, label, centerX, y, color);
    }
}
