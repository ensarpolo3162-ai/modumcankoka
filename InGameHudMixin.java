package com.itemscaler.mixin;

import com.itemscaler.CrosshairRenderer;
import com.itemscaler.ModConfig;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void itemscaler$customCrosshair(CallbackInfo ci, @Local(argsOnly = true) DrawContext context) {
        if (!ModConfig.INSTANCE.customCrosshair) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getDebugHud().shouldShowDebugHud()) return; // F3 eksenleri vanilla kalsın

        ci.cancel();
        if (!client.options.getPerspective().isFirstPerson()) return;

        int cx = context.getScaledWindowWidth() / 2;
        int cy = context.getScaledWindowHeight() / 2;
        CrosshairRenderer.draw(context, cx, cy);
    }
}
