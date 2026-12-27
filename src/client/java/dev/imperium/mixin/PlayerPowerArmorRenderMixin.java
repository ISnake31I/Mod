package dev.imperium.mixin;

import dev.imperium.item.PowerArmor;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class PlayerPowerArmorRenderMixin {
    @Inject(method = "scale", at = @At("HEAD"))
    private void imperium$scaleAstartes(LivingEntity entity, PoseStack poseStack,
                                        float partialTick, CallbackInfo ci) {
        if (entity instanceof Player player && PowerArmor.isEquipped(player)) {
            poseStack.scale(2.333333F, 1.5F, 2.333333F);
        }
    }
}
