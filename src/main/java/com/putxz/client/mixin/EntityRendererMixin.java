package com.putxz.client.mixin;

import com.putxz.client.EntityKinds;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void putxz$cull(Entity entity, Frustum frustum, double camX, double camY, double camZ,
                            CallbackInfoReturnable<Boolean> cir) {
        if (EntityKinds.shouldCull(entity, camX, camY, camZ)) cir.setReturnValue(false);
    }
}
