package com.example.iteminspect.mixin;

import com.example.iteminspect.Inspect;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public class HandRendererMixin {
    @Inject(
            method = "submitArmWithItem",
            at = @At(value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V",
                    ordinal = 0,
                    shift = At.Shift.AFTER))
    private void iteminspect$animate(CallbackInfo ci,
                                     @Local(argsOnly = true) InteractionHand hand,
                                     @Local(argsOnly = true) PoseStack poseStack) {
        Minecraft mc = Minecraft.getInstance();
        if (hand == InteractionHand.MAIN_HAND && mc.player != null) {
            Inspect.apply(poseStack, mc.player.getMainArm());
        }
    }
}
