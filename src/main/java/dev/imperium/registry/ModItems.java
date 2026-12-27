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
    public static final Item GAUSS_CELL = register("gauss_cell", new Item(new Item.Properties()));
    public static final Item PULSE_CELL = register("pulse_cell", new Item(new Item.Properties()));
    public static final Item SHURIKEN_DISC = register("shuriken_disc", new Item(new Item.Properties()));
    public static final Item CHAOS_BOLT = register("chaos_bolt", new Item(new Item.Properties()));
    public static final Item VENOM_SPIKE = register("venom_spike", new Item(new Item.Properties()));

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
    public static final Item NECRON_GAUSS_FLAYER = register("gauss_flayer",
            new ImperialGunItem(GAUSS_CELL, GAUSS_CELL, 11.0F, 12, 72.0D, 4.5D,
                    0.0D, 1.55F, true, false));
    public static final Item TAU_PULSE_RIFLE = register("tau_pulse_rifle",
            new ImperialGunItem(PULSE_CELL, PULSE_CELL, 10.0F, 10, 70.0D, 4.6D,
                    0.0D, 1.35F, true, false));
    public static final Item AELDARI_SHURIKEN_CATAPULT = register("shuriken_catapult",
            new ImperialGunItem(SHURIKEN_DISC, SHURIKEN_DISC, 9.0F, 6, 48.0D, 5.0D,
                    0.001D, 1.6F, false, true));
    public static final Item CHAOS_BOLTER_GUN = register("chaos_bolter",
            new ImperialGunItem(CHAOS_BOLT, CHAOS_BOLT, 13.0F, 15, 52.0D, 3.9D,
                    0.002D, 0.8F, false, true));
    public static final Item TYRANID_VENOM_CANNON = register("venom_cannon",
            new ImperialGunItem(VENOM_SPIKE, VENOM_SPIKE, 19.0F, 22, 38.0D, 2.8D,
                    0.009D, 0.9F, false, false));

    public static final Item CHAIN_SWORD = register("chainsword", new ChainswordItem());
    public static final Item ASTARTES_EXOSKELETON = register("astartes_exoskeleton",
            new AstartesExoskeletonItem());

    public static final Item ORK_BOY_SPAWN_EGG = register("ork_boy_spawn_egg",
            new SpawnEggItem(ModEntities.ORK_BOY, 0x4D8A35, 0x8B2E24, new Item.Properties()));
    public static final Item HORMAGAUNT_SPAWN_EGG = register("hormagaunt_spawn_egg",
            new SpawnEggItem(ModEntities.HORMAGAUNT, 0x45223E, 0xB34C52, new Item.Properties()));
    public static final Item GUARDSMAN_SPAWN_EGG = register("guardsman_spawn_egg",
            new SpawnEggItem(ModEntities.GUARDSMAN, 0x57644C, 0xA48E69, new Item.Properties()));
    public static final Item CHAOS_MARINE_SPAWN_EGG = register("chaos_marine_spawn_egg",
            new SpawnEggItem(ModEntities.CHAOS_MARINE, 0x4B1E26, 0xC59A58, new Item.Properties()));
    public static final Item NECRON_WARRIOR_SPAWN_EGG = register("necron_warrior_spawn_egg",
            new SpawnEggItem(ModEntities.NECRON_WARRIOR, 0x263F3B, 0x62C6A0, new Item.Properties()));
    public static final Item TAU_FIRE_WARRIOR_SPAWN_EGG = register("tau_fire_warrior_spawn_egg",
            new SpawnEggItem(ModEntities.TAU_FIRE_WARRIOR, 0x315A91, 0xD17B35, new Item.Properties()));
    public static final Item AELDARI_GUARDIAN_SPAWN_EGG = register("aeldari_guardian_spawn_egg",
            new SpawnEggItem(ModEntities.AELDARI_GUARDIAN, 0x3D5363, 0x4DC2B9, new Item.Properties()));
    public static final Item TYRANID_WARRIOR_SPAWN_EGG = register("tyranid_warrior_spawn_egg",
            new SpawnEggItem(ModEntities.TYRANID_WARRIOR, 0x572E64, 0xA0C35B, new Item.Properties()));
    public static final Item GENESTEALER_SPAWN_EGG = register("genestealer_spawn_egg",
            new SpawnEggItem(ModEntities.GENESTEALER, 0x432657, 0xB05B8D, new Item.Properties()));

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Imperium.id(name), item);
    }

    public static void initialize() {
    }

    private ModItems() {
    }
}
