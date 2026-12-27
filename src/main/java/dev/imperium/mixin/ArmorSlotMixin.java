package dev.imperium.mixin;

import dev.imperium.item.PowerArmor;
import dev.imperium.registry.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ArmorSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArmorSlot.class)
public abstract class ArmorSlotMixin {
    @Shadow @Final private LivingEntity owner;
    @Shadow @Final private EquipmentSlot slot;

    @Inject(method = "mayPlace", at = @At("HEAD"), cancellable = true)
    private void imperium$lockOtherArmourSlots(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!(this.owner instanceof Player player)) return;

        if (PowerArmor.isEquipped(player) && this.slot != EquipmentSlot.CHEST) {
            cir.setReturnValue(false);
            return;
        }

        if (stack.is(ModItems.ASTARTES_EXOSKELETON)
                && this.slot == EquipmentSlot.CHEST
                && !PowerArmor.otherArmorSlotsEmpty(player)) {
            cir.setReturnValue(false);
        }
    }
}
