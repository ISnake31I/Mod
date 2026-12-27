package dev.imperium.registry;

import dev.imperium.Imperium;
import dev.imperium.item.AstartesExoskeletonItem;
import dev.imperium.item.ChainswordItem;
import dev.imperium.item.ImperialGunItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
    public static final Item CHARGE_CELL = register("charge_cell", new Item(new Item.Properties()));
    public static final Item BOLT_ROUND = register("bolt_round", new Item(new Item.Properties()));
    public static final Item LAS_BOLT = register("las_bolt", new Item(new Item.Properties()));
    public static final Item PLASMA_CELL = register("plasma_cell", new Item(new Item.Properties()));
    public static final Item PROMETHIUM_CELL = register("promethium_cell", new Item(new Item.Properties()));
    public static final Item SCRAP_ROUND = register("scrap_round", new Item(new Item.Properties()));
    public static final Item BIOMASS_SPIKE = register("biomass_spike", new Item(new Item.Properties()));

    public static final Item LASGUN = register("lasgun",
            new ImperialGunItem(CHARGE_CELL, LAS_BOLT, 7.0F, 7, 64.0D, 5.2D,
                    0.0D, 1.72F, true, true));
    public static final Item BOLTGUN = register("boltgun",
            new ImperialGunItem(BOLT_ROUND, BOLT_ROUND, 12.0F, 16, 48.0D, 3.8D,
                    0.002D, 0.92F, false, true));
    public static final Item BOLT_RIFLE = register("bolt_rifle",
            new ImperialGunItem(BOLT_ROUND, BOLT_ROUND, 10.0F, 11, 72.0D, 4.7D,
                    0.001D, 1.18F, false, true));
    public static final Item PLASMA_GUN = register("plasma_gun",
            new ImperialGunItem(PLASMA_CELL, PLASMA_CELL, 18.0F, 18, 48.0D, 3.2D,
                    0.001D, 0.75F, false, false));
    public static final Item MELTA_GUN = register("melta_gun",
            new ImperialGunItem(PROMETHIUM_CELL, PROMETHIUM_CELL, 24.0F, 28, 24.0D, 2.8D,
                    0.0D, 1.25F, false, false));
    public static final Item HEAVY_BOLTER = register("heavy_bolter",
            new ImperialGunItem(BOLT_ROUND, BOLT_ROUND, 16.0F, 9, 64.0D, 4.2D,
                    0.002D, 0.82F, false, true));
    public static final Item BOLT_PISTOL = register("bolt_pistol",
            new ImperialGunItem(BOLT_ROUND, BOLT_ROUND, 9.0F, 10, 40.0D, 4.5D,
                    0.001D, 1.1F, false, false));
    public static final Item ORK_SHOOTA = register("ork_shoota",
            new ImperialGunItem(SCRAP_ROUND, SCRAP_ROUND, 8.0F, 8, 40.0D, 3.6D,
                    0.006D, 0.9F, false, true));
    public static final Item TYRANID_FLESHBORER = register("tyranid_fleshborer",
            new ImperialGunItem(BIOMASS_SPIKE, BIOMASS_SPIKE, 7.0F, 6, 32.0D, 3.1D,
                    0.012D, 1.0F, false, true));

    public static final Item CHAIN_SWORD = register("chainsword", new ChainswordItem());
    public static final Item ASTARTES_EXOSKELETON = register("astartes_exoskeleton",
            new AstartesExoskeletonItem());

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
