package com.itemscaler;

import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

/**
 * Vanilla hasar efekti OverlayTexture'ın üst 8 satırındaki renktir.
 * Bu satırları configteki renkle yeniden boyuyoruz.
 */
public final class HitColor {
    private static NativeImageBackedTexture overlay;

    private HitColor() {}

    public static void setTexture(NativeImageBackedTexture texture) {
        overlay = texture;
        apply();
    }

    public static void apply() {
        if (overlay == null) return;
        NativeImage image = overlay.getImage();
        if (image == null) return;
        int color = ModConfig.INSTANCE.hitColor;
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 16; x++) {
                image.setColorArgb(x, y, color);
            }
        }
        overlay.upload();
    }
}
