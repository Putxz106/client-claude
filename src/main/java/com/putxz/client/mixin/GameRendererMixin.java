package com.putxz.client.mixin;

import com.putxz.client.ZoomHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void putxz$zoom(Camera camera, float partialTick, boolean useFovSetting, CallbackInfoReturnable<Float> cir) {
        double f = ZoomHandler.factor();
        if (f <= 1.0001) return;
        double fov = Math.toRadians(cir.getReturnValue());
        double zoomed = 2.0 * Math.atan(Math.tan(fov / 2.0) / f);
        cir.setReturnValue((float) Math.toDegrees(zoomed));
    }
}
