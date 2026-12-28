package com.aetherium.pack;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

/** Shared drawing primitives for AETHERIUM's custom, non-inventory interfaces. */
public final class AetheriumUiRenderer {
    private static final int GOLD = 0xFFE8C77A;
    private AetheriumUiRenderer() {}

    /** Opaque shared panel surface (95% alpha) with a consistent metallic frame. */
    public static void panel(GuiGraphicsExtractor context, int x, int y, int width, int height) {
        if (width <= 0 || height <= 0) return;
        context.fill(x, y, x + width, y + height, 0xF2151728);
        context.fill(x, y, x + width, y + 2, 0xFF9A8051);
        context.fill(x, y + height - 1, x + width, y + height, 0xFF51445D);
        context.fill(x, y, x + 1, y + height, 0xFF51445D);
        context.fill(x + width - 1, y, x + width, y + height, 0xFF51445D);
    }

    /** Backwards-compatible enabled button API used by existing IMAGENES builds. */
    public static boolean button(GuiGraphicsExtractor context, Font textRenderer,
                                int x, int y, int width, int height, Component label,
                                boolean selected, int mouseX, int mouseY) {
        return button(context, textRenderer, x, y, width, height, label,
                selected, true, mouseX, mouseY);
    }

    /** Draws a custom button with explicit enabled/disabled and hover/selected states. */
    public static boolean button(GuiGraphicsExtractor context, Font textRenderer,
                                int x, int y, int width, int height, Component label,
                                boolean selected, boolean enabled, int mouseX, int mouseY) {
        if (width <= 0 || height <= 0) return false;
        boolean hovered = enabled && mouseX >= x && mouseX <= x + width
                && mouseY >= y && mouseY <= y + height;
        int fill = !enabled ? 0xFF171827
                : selected ? 0xFF40334E : hovered ? 0xFF39334A : 0xFF202236;
        int edge = !enabled ? 0xFF383344
                : selected || hovered ? GOLD : 0xFF5B536B;
        int textColor = !enabled ? 0xFF777385
                : selected || hovered ? GOLD : 0xFFE2DEEA;
        context.fill(x, y, x + width, y + height, fill);
        context.fill(x, y, x + width, y + 2, edge);
        context.fill(x, y + height - 2, x + width, y + height, edge);
        context.fill(x, y, x + 2, y + height, edge);
        context.fill(x + width - 2, y, x + width, y + height, edge);
        int labelWidth = textRenderer.width(label);
        int labelX = labelWidth <= width - 24
                ? x + (width - labelWidth) / 2 : x + 12;
        context.text(textRenderer, label, labelX,
                y + height / 2 - 4, textColor);
        return hovered;
    }
}
