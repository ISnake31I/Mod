package dev.imperium.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.imperium.item.PowerArmor;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The integrated exoskeleton replaces the vanilla player silhouette while
 * equipped. Visibility is restored after all renderer layers (including the
 * armour and held-item layers) have been drawn.
 */
@Mixin(LivingEntityRenderer.class)
public abstract class PlayerPowerArmorRenderMixin<T extends LivingEntity, M extends net.minecraft.client.model.EntityModel<T>> {
    @Shadow protected M model;

    @Unique
    private boolean[] imperium$previousPartVisibility;

    @Inject(method = "scale", at = @At("HEAD"))
    private void imperium$scaleAstartes(T entity, PoseStack poseStack,
                                        float partialTick, CallbackInfo ci) {
        if (entity instanceof AbstractClientPlayer player && PowerArmor.isEquipped(player)) {
            // Astartes are slightly taller and broader than a human player,
            // not Iron-Golem sized.
            poseStack.scale(1.10F, 1.08F, 1.10F);
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void imperium$hideVanillaPlayerModel(T entity, float entityYaw, float partialTick,
                                                  PoseStack poseStack, MultiBufferSource buffer,
                                                  int packedLight, CallbackInfo ci) {
        if (!(entity instanceof AbstractClientPlayer player)
                || !PowerArmor.isEquipped(player)
                || !(this.model instanceof PlayerModel<?> playerModel)) {
            return;
        }

        ModelPart[] parts = imperium$getPlayerParts(playerModel);
        boolean[] previous = new boolean[parts.length];
        for (int i = 0; i < parts.length; i++) {
            previous[i] = parts[i].visible;
            parts[i].visible = false;
        }
        this.imperium$previousPartVisibility = previous;
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void imperium$restoreVanillaPlayerModel(T entity, float entityYaw, float partialTick,
                                                     PoseStack poseStack, MultiBufferSource buffer,
                                                     int packedLight, CallbackInfo ci) {
        boolean[] previous = this.imperium$previousPartVisibility;
        if (previous == null || !(this.model instanceof PlayerModel<?> playerModel)) {
            return;
        }

        ModelPart[] parts = imperium$getPlayerParts(playerModel);
        for (int i = 0; i < parts.length && i < previous.length; i++) {
            parts[i].visible = previous[i];
        }
        this.imperium$previousPartVisibility = null;
    }

    @Unique
    private static ModelPart[] imperium$getPlayerParts(PlayerModel<?> model) {
        return new ModelPart[] {
                model.head, model.hat,
                model.body, model.jacket,
                model.rightArm, model.leftArm,
                model.rightSleeve, model.leftSleeve,
                model.rightLeg, model.leftLeg,
                model.rightPants, model.leftPants
        };
    }
}
