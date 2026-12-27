package dev.imperium.registry;

import dev.imperium.Imperium;
import dev.imperium.item.ImperialGunItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
    public static final Item CHARGE_CELL = register("charge_cell", new Item(new Item.Properties()));
    public static final Item BOLT_ROUND = register("bolt_round", new Item(new Item.Properties()));
    public static final Item LASGUN = register("lasgun",
            new ImperialGunItem(CHARGE_CELL, 6.0F, 9, 36.0D, 1.65F));
    public static final Item BOLTGUN = register("boltgun",
            new ImperialGunItem(BOLT_ROUND, 10.0F, 18, 30.0D, 0.95F));
    public static final Item ORK_BOY_SPAWN_EGG = register("ork_boy_spawn_egg",
            new SpawnEggItem(ModEntities.ORK_BOY, 0x4D8A35, 0x8B2E24, new Item.Properties()));

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Imperium.id(name), item);
    }

    public static void initialize() {
    }

    private ModItems() {
    }
}
