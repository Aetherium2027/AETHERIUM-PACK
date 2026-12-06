package com.aetherium.pack;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/** Shared drawing primitives for AETHERIUM's custom, non-inventory interfaces. */
public final class AetheriumUiRenderer {
    private static final int GOLD = 0xFFE8C77A;
    private AetheriumUiRenderer() {}

    public static void panel(DrawContext context, int x, int y, int width, int height) {
        context.fill(x, y, x + width, y + height, 0xE9151728);
        context.fill(x, y, x + width, y + 2, 0xFF9A8051);
        context.fill(x, y + height - 1, x + width, y + height, 0xFF51445D);
    }

    /** Draws a fully custom button surface and reports whether the pointer is over it. */
    public static boolean button(DrawContext context, TextRenderer textRenderer,
                                int x, int y, int width, int height, Text label,
                                boolean selected, int mouseX, int mouseY) {
        boolean hovered = mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
        int fill = selected ? 0xFF40334E : hovered ? 0xFF39334A : 0xFF202236;
        int edge = selected || hovered ? GOLD : 0xFF5B536B;
        context.fill(x, y, x + width, y + height, fill);
        context.fill(x, y, x + width, y + 2, edge);
        context.fill(x, y + height - 2, x + width, y + height, edge);
        context.fill(x, y, x + 2, y + height, edge);
        context.fill(x + width - 2, y, x + width, y + height, edge);
        context.drawTextWithShadow(textRenderer, label, x + 12, y + height / 2 - 4,
                selected || hovered ? GOLD : 0xFFE2DEEA);
        return hovered;
    }
}
