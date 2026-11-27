package com.itemscaler.mixin;

import com.itemscaler.ModConfig;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {

    // Birinci şahıs elde tutulan item çizilmeden hemen önce boyutu uygula.
    // Çağıran metod (renderFirstPersonItem) matrisi push/pop ettiği için ölçek dışarı taşmaz.
    @Inject(method = "renderItem", at = @At("HEAD"))
    private void itemscaler$scaleItem(CallbackInfo ci, @Local(argsOnly = true) MatrixStack matrices) {
        ModConfig c = ModConfig.INSTANCE;
        if (c.itemScaleX != 1f || c.itemScaleY != 1f || c.itemScaleZ != 1f) {
            matrices.scale(c.itemScaleX, c.itemScaleY, c.itemScaleZ);
        }
    }
}
