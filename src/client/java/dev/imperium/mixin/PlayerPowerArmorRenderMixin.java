package dev.imperium.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.imperium.item.PowerArmor;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerRenderer.class)
public abstract class PlayerPowerArmorRenderMixin {
    @Inject(method = "scale", at = @At("HEAD"))
    private void imperium$scaleAstartes(AbstractClientPlayer player, PoseStack poseStack,
                                        float partialTick, CallbackInfo ci) {
        if (PowerArmor.isEquipped(player)) {
            poseStack.scale(2.333333F, 1.5F, 2.333333F);
        }
    }
}
