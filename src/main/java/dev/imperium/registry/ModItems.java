package dev.imperium.registry;

import dev.imperium.Imperium;
import dev.imperium.item.ImperialGunItem;
import dev.imperium.item.PowerArmor;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

public final class ModItems {
    public static final Item CHARGE_CELL = register("charge_cell", new Item(new Item.Properties()));
    public static final Item BOLT_ROUND = register("bolt_round", new Item(new Item.Properties()));

    public static final Item LASGUN = register("lasgun",
            new ImperialGunItem(CHARGE_CELL, 6.0F, 9, 36.0D, 1.65F));
    public static final Item BOLTGUN = register("boltgun",
            new ImperialGunItem(BOLT_ROUND, 10.0F, 18, 30.0D, 0.95F));
    public static final Item BOLT_RIFLE = register("bolt_rifle",
            new ImperialGunItem(BOLT_ROUND, 7.5F, 10, 48.0D, 1.2F));
    public static final Item CHAIN_SWORD = register("chainsword",
            new SwordItem(Tiers.NETHERITE,
                    new Item.Properties().attributes(SwordItem.createAttributes(Tiers.NETHERITE, 7, -2.1F))));

    public static final Item ASTARTES_HELMET = register("astartes_helmet",
            new ArmorItem(Holder.direct(PowerArmor.MATERIAL), ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(48))));
    public static final Item ASTARTES_CHESTPLATE = register("astartes_chestplate",
            new ArmorItem(Holder.direct(PowerArmor.MATERIAL), ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(48))));
    public static final Item ASTARTES_LEGGINGS = register("astartes_leggings",
            new ArmorItem(Holder.direct(PowerArmor.MATERIAL), ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(48))));
    public static final Item ASTARTES_BOOTS = register("astartes_boots",
            new ArmorItem(Holder.direct(PowerArmor.MATERIAL), ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(48))));

    public static final Item ORK_BOY_SPAWN_EGG = register("ork_boy_spawn_egg",
            new SpawnEggItem(ModEntities.ORK_BOY, 0x4D8A35, 0x8B2E24, new Item.Properties()));
    public static final Item HORMAGAUNT_SPAWN_EGG = register("hormagaunt_spawn_egg",
            new SpawnEggItem(ModEntities.HORMAGAUNT, 0x45223E, 0xB34C52, new Item.Properties()));

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Imperium.id(name), item);
    }

    public static void initialize() {
    }

    private ModItems() {
    }
}
