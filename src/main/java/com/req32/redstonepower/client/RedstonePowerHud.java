package com.req32.redstonepower.client;

import java.util.Locale;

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
 * under the crosshair using vanilla's own colour ramp, on the decimal line and
 * again as a single hex digit (0-9, A-F, where F == 15 == full signal).
 */
public final class RedstonePowerHud implements GuiLayer {
    private static final Identifier LAYER_ID =
            Identifier.fromNamespaceAndPath(RedstonePowerMeter.MODID, "redstone_power");

    private static final int LINE_HEIGHT = 10;
    private static final int HEX_TEXT_COLOR = 0xFFD0D0D0;
    private static final int HELP_TEXT_COLOR = 0xFF8A8A8A;
    private static final int PANEL_COLOR = 0x99101010;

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

        int color = power <= 0
                ? 0xFF7F7F7F
                : RedStoneWireBlock.getColorForPower(power);

        Component decimalLine = Component.literal("红石强度 " + power + " / 15");
        Component hexLine = Component.literal("HEX " + toHex(power) + " / F");
        Component helpLine = Component.literal("按 H 打开换算器");

        int centerX = g.guiWidth() / 2;
        int y = g.guiHeight() / 2 + 20;
        int panelWidth = Math.max(
                Math.max(mc.font.width(decimalLine), mc.font.width(hexLine)),
                mc.font.width(helpLine));

        g.fill(
                centerX - panelWidth / 2 - 4,
                y - 2,
                centerX + panelWidth / 2 + 4,
                y + LINE_HEIGHT * 3 + 1,
                PANEL_COLOR);
        g.centeredText(mc.font, decimalLine, centerX, y, color);
        g.centeredText(mc.font, hexLine, centerX, y + LINE_HEIGHT, HEX_TEXT_COLOR);
        g.centeredText(mc.font, helpLine, centerX, y + LINE_HEIGHT * 2, HELP_TEXT_COLOR);
    }

    /** 0-9 stay digits, 10-15 become A-F, so 15 (full signal) prints as F. */
    private static String toHex(int power) {
        return Integer.toHexString(Math.max(0, Math.min(15, power))).toUpperCase(Locale.ROOT);
    }
}
