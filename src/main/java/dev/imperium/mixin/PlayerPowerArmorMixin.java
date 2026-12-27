package dev.imperium.mixin;

import dev.imperium.item.PowerArmor;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class PlayerPowerArmorMixin {
    @Unique
    private boolean imperium$wasWearingPowerArmor = false;

    @Unique
    private static final ResourceLocation IMPERIUM_POWER_ARMOR_SPEED =
            ResourceLocation.fromNamespaceAndPath("imperium", "power_armor_mobility");

    @Inject(method = "getDimensions", at = @At("RETURN"), cancellable = true)
    private void imperium$scalePowerArmorHitbox(Pose pose,
            CallbackInfoReturnable<EntityDimensions> cir) {
        if ((Object) this instanceof Player player && PowerArmor.isComplete(player)) {
            // Standard player: 1.8 blocks. Full Mk X armour: 3.0 blocks.
            cir.setReturnValue(cir.getReturnValue().scale(1.45F, 1.6667F));
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void imperium$refreshPowerArmorDimensions(CallbackInfo ci) {
        if (!((Object) this instanceof Player player)) return;

        boolean wearing = PowerArmor.isComplete(player);
        if (wearing != this.imperium$wasWearingPowerArmor) {
            this.imperium$wasWearingPowerArmor = wearing;
            player.refreshDimensions();

            AttributeInstance movement = player.getAttribute(Attributes.MOVEMENT_SPEED);
            if (movement != null) {
                if (wearing) {
                    if (!movement.hasModifier(IMPERIUM_POWER_ARMOR_SPEED)) {
                        movement.addTransientModifier(new AttributeModifier(
                                IMPERIUM_POWER_ARMOR_SPEED, 0.025D, AttributeModifier.Operation.ADD_VALUE));
                    }
                } else {
                    movement.removeModifier(IMPERIUM_POWER_ARMOR_SPEED);
                }
            }
        }
    }
}
