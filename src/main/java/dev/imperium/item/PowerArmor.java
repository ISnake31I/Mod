package dev.imperium.item;

import dev.imperium.Imperium;
import dev.imperium.registry.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Map;

public final class PowerArmor {
    public static final ArmorMaterial MATERIAL = new ArmorMaterial(
            Map.of(ArmorItem.Type.CHESTPLATE, 18),
            42,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            () -> Ingredient.of(Items.NETHERITE_INGOT),
            List.of(new ArmorMaterial.Layer(Imperium.id("power_armor"))),
            7.0F,
            0.45F
    );

    public static boolean isEquipped(Player player) {
        return player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.ASTARTES_EXOSKELETON);
    }

    public static boolean otherArmorSlotsEmpty(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).isEmpty()
                && player.getItemBySlot(EquipmentSlot.LEGS).isEmpty()
                && player.getItemBySlot(EquipmentSlot.FEET).isEmpty();
    }

    private PowerArmor() {
    }
}
