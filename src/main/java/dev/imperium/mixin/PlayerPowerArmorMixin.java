package dev.imperium.mixin;

import dev.imperium.item.PowerArmor;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class PlayerPowerArmorMixin {
    @Unique
    private boolean imperium$wasWearingExoskeleton = false;

    @Inject(method = "getDimensions", at = @At("RETURN"), cancellable = true)
    private void imperium$resizeAstartes(Pose pose,
            CallbackInfoReturnable<EntityDimensions> cir) {
        if ((Object) this instanceof Player player && PowerArmor.isEquipped(player)) {
            // Iron Golem class footprint: 1.4 blocks wide and 2.7 blocks high.
            cir.setReturnValue(cir.getReturnValue().scale(2.333333F, 1.5F));
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void imperium$refreshExoskeletonDimensions(CallbackInfo ci) {
        if (!((Object) this instanceof Player player)) return;

        boolean wearing = PowerArmor.isEquipped(player);
        if (wearing != this.imperium$wasWearingExoskeleton) {
            this.imperium$wasWearingExoskeleton = wearing;
            player.refreshDimensions();
        }
    }
}
