package dev.imperium.registry;

import dev.imperium.Imperium;
import dev.imperium.item.ChainswordItem;
import dev.imperium.item.ImperialGunItem;
import dev.imperium.item.PowerArmor;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
    public static final Item CHARGE_CELL = register("charge_cell", new Item(new Item.Properties()));
    public static final Item BOLT_ROUND = register("bolt_round", new Item(new Item.Properties()));
    public static final Item LAS_BOLT = register("las_bolt", new Item(new Item.Properties()));

    public static final Item LASGUN = register("lasgun",
            new ImperialGunItem(CHARGE_CELL, LAS_BOLT, 7.0F, 7, 64.0D, 5.2D,
                    0.0D, 1.72F, true, true));
    public static final Item BOLTGUN = register("boltgun",
            new ImperialGunItem(BOLT_ROUND, BOLT_ROUND, 12.0F, 16, 48.0D, 3.8D,
                    0.002D, 0.92F, false, true));
    public static final Item BOLT_RIFLE = register("bolt_rifle",
            new ImperialGunItem(BOLT_ROUND, BOLT_ROUND, 10.0F, 11, 72.0D, 4.7D,
                    0.001D, 1.18F, false, true));
    public static final Item CHAIN_SWORD = register("chainsword", new ChainswordItem());

    public static final Item ASTARTES_EXOSKELETON = register("astartes_exoskeleton",
            new ArmorItem(Holder.direct(PowerArmor.MATERIAL), ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(3600)));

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
