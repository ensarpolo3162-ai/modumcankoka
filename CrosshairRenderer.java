package com.itemscaler;

import net.minecraft.client.gui.DrawContext;

public final class CrosshairRenderer {
    private CrosshairRenderer() {}

    public static void draw(DrawContext ctx, int cx, int cy) {
        ModConfig c = ModConfig.INSTANCE;
        int t = Math.max(1, c.crosshairThickness);
        int l = Math.max(0, c.crosshairLength);
        int g = Math.max(0, c.crosshairGap);
        int color = c.crosshairColor;
        int s = cx - t / 2; // yatay başlangıç
        int v = cy - t / 2; // dikey başlangıç

        int[][] rects = new int[5][];
        int n = 0;
        if (l > 0) {
            rects[n++] = new int[]{s - g - l, v, s - g, v + t};         // sol
            rects[n++] = new int[]{s + t + g, v, s + t + g + l, v + t}; // sağ
            rects[n++] = new int[]{s, v - g - l, s + t, v - g};         // üst
            rects[n++] = new int[]{s, v + t + g, s + t, v + t + g + l}; // alt
        }
        if (c.crosshairDot) {
            rects[n++] = new int[]{s, v, s + t, v + t};
        }

        if (c.crosshairOutline) {
            int outline = (color & 0xFF000000);
            for (int i = 0; i < n; i++) {
                int[] r = rects[i];
                ctx.fill(r[0] - 1, r[1] - 1, r[2] + 1, r[3] + 1, outline);
            }
        }
        for (int i = 0; i < n; i++) {
            int[] r = rects[i];
            ctx.fill(r[0], r[1], r[2], r[3], color);
        }
    }
}
