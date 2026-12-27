package dev.imperium.item;

import dev.imperium.Imperium;
import dev.imperium.registry.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;

import java.util.List;
import java.util.Map;

public final class PowerArmor {
    public static final ArmorMaterial MATERIAL = new ArmorMaterial(
            Map.of(
                    ArmorItem.Type.HELMET, 4,
                    ArmorItem.Type.CHESTPLATE, 8,
                    ArmorItem.Type.LEGGINGS, 6,
                    ArmorItem.Type.BOOTS, 4
            ),
            18,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            () -> Ingredient.of(Items.NETHERITE_INGOT),
            List.of(new ArmorMaterial.Layer(Imperium.id("power_armor"))),
            5.0F,
            0.35F
    );

    public static boolean isComplete(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.ASTARTES_HELMET)
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.ASTARTES_CHESTPLATE)
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.ASTARTES_LEGGINGS)
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.ASTARTES_BOOTS);
    }

    private PowerArmor() {
    }
}
