package com.req32.redstonepower.client;

import java.util.Locale;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * A tiny standalone converter: type one hex digit (0-9 / A-F) and see the
 * decimal redstone strength it maps to (0-15), plus the full lookup table.
 */
public final class HexConverterScreen extends Screen {
    private static final int PREFERRED_W = 320;
    private static final int PREFERRED_H = 236;
    private static final int OUTER_MARGIN = 16;

    private static final int COLOR_TITLE = 0xFFFFE08A;
    private static final int COLOR_HINT = 0xFF9A9A9A;
    private static final int COLOR_RESULT = 0xFFFFC850;
    private static final int COLOR_WARN = 0xFFFF7070;
    private static final int COLOR_TABLE = 0xFFD2D2D2;
    private static final int COLOR_TABLE_FULL = 0xFFFF8C8C;

    private EditBox inputField;
    private String typed = "";
    private int decimal = -1;
    private boolean outOfRange;

    private int panelLeft;
    private int panelTop;
    private int panelWidth;
    private int panelHeight;

    public HexConverterScreen() {
        super(Component.literal("红石信号换算器"));
    }

    @Override
    protected void init() {
        this.panelWidth = Math.min(PREFERRED_W, this.width - OUTER_MARGIN);
        this.panelHeight = Math.min(PREFERRED_H, this.height - OUTER_MARGIN);
        this.panelLeft = (this.width - this.panelWidth) / 2;
        this.panelTop = (this.height - this.panelHeight) / 2;

        int inputWidth = 96;
        this.inputField = new EditBox(
                this.font,
                this.panelLeft + (this.panelWidth - inputWidth) / 2,
                this.panelTop + 56,
                inputWidth,
                20,
                Component.literal("0-9 A-F"));
        this.inputField.setMaxLength(2);
        this.inputField.setFilter(text -> text.matches("[0-9a-fA-F]{0,2}"));
        this.inputField.setCentered(true);
        this.inputField.setResponder(this::onTyped);
        this.addRenderableWidget(this.inputField);
        this.setInitialFocus(this.inputField);
    }

    private void onTyped(String text) {
        this.typed = text;
        this.outOfRange = false;
        if (text.isEmpty()) {
            this.decimal = -1;
            return;
        }
        try {
            int value = Integer.parseInt(text, 16);
            if (value > 15) {
                this.decimal = -1;
                this.outOfRange = true;
            } else {
                this.decimal = value;
            }
        } catch (NumberFormatException e) {
            this.decimal = -1;
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float a) {
        int left = this.panelLeft;
        int top = this.panelTop;
        int right = left + this.panelWidth;
        int bottom = top + this.panelHeight;
        int centerX = this.width / 2;

        // Dim the world behind the panel.
        g.fill(0, 0, this.width, this.height, 0xB0000000);

        // Panel body + a simple 1px frame.
        g.fill(left, top, right, bottom, 0xF0101010);
        g.fill(left, top, right, top + 1, 0xFF606060);
        g.fill(left, bottom - 1, right, bottom, 0xFF606060);
        g.fill(left, top, left + 1, bottom, 0xFF606060);
        g.fill(right - 1, top, right, bottom, 0xFF606060);

        g.centeredText(this.font, this.title, centerX, top + 12, COLOR_TITLE);
        g.centeredText(this.font, Component.literal("输入一位十六进制（0-9 / A-F），换算成十进制红石强度 0-15"),
                centerX, top + 34, COLOR_HINT);

        // The edit box itself is drawn by super() below; this label sits above it.
        g.centeredText(this.font, Component.literal("HEX"), centerX, top + 46, COLOR_HINT);

        g.centeredText(this.font, Component.literal(resultLine()), centerX, top + 88, resultColor());

        // Full lookup table, two columns of eight rows, compressed on small GUIs.
        int tableTop = top + 110;
        int rowHeight = Math.min(11, Math.max(8, (this.panelHeight - 136) / 8));
        int col0X = centerX - 100;
        int col1X = centerX + 20;
        for (int i = 0; i < 16; i++) {
            int col = i / 8;
            int row = i % 8;
            int x = col == 0 ? col0X : col1X;
            int y = tableTop + row * rowHeight;
            int color = i == 15 ? COLOR_TABLE_FULL : COLOR_TABLE;
            g.text(this.font, Component.literal(toHex(i) + "  →  " + i), x, y, color);
        }

        g.centeredText(this.font, Component.literal("F = 15 = 满信号   ·   ESC 关闭"),
                centerX, bottom - 18, COLOR_HINT);

        // Widgets (the edit box) last so they render on top.
        super.extractRenderState(g, mouseX, mouseY, a);
    }

    private String resultLine() {
        if (this.outOfRange) {
            return this.typed.toUpperCase(Locale.ROOT) + "  →  超出红石范围（最大 F = 15）";
        }
        if (this.decimal < 0) {
            return "HEX ?  →  ?";
        }
        return "HEX " + toHex(this.decimal) + "  →  十进制 " + this.decimal;
    }

    private int resultColor() {
        if (this.outOfRange) {
            return COLOR_WARN;
        }
        return this.decimal < 0 ? COLOR_HINT : COLOR_RESULT;
    }

    private static String toHex(int value) {
        return Integer.toHexString(Math.max(0, Math.min(15, value))).toUpperCase(Locale.ROOT);
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }
}
