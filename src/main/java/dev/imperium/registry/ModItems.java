package dev.imperium.registry;
import dev.imperium.Imperium;import dev.imperium.item.AstartesExoskeletonItem;import dev.imperium.item.ChainswordItem;import dev.imperium.item.ImperialGunItem;
import dev.imperium.item.StructurePlacerItem;
import net.minecraft.core.Registry;import net.minecraft.core.registries.BuiltInRegistries;import net.minecraft.world.item.Item;import net.minecraft.world.item.SpawnEggItem;
public final class ModItems{
 public static final Item CHARGE_CELL=reg("charge_cell"),BOLT_ROUND=reg("bolt_round"),LAS_BOLT=reg("las_bolt"),PLASMA_CELL=reg("plasma_cell"),PROMETHIUM_CELL=reg("promethium_cell"),SCRAP_ROUND=reg("scrap_round"),BIOMASS_SPIKE=reg("biomass_spike"),GAUSS_CELL=reg("gauss_cell"),PULSE_CELL=reg("pulse_cell"),SHURIKEN_DISC=reg("shuriken_disc"),CHAOS_BOLT=reg("chaos_bolt"),VENOM_SPIKE=reg("venom_spike");
 public static final Item LASGUN=register("lasgun",new ImperialGunItem(CHARGE_CELL,LAS_BOLT,7,7,64,5.2,0,1.72F,true,true));
 public static final Item BOLTGUN=register("boltgun",new ImperialGunItem(BOLT_ROUND,BOLT_ROUND,12,16,48,3.8,.002, .92F,false,true));
 public static final Item BOLT_RIFLE=register("bolt_rifle",new ImperialGunItem(BOLT_ROUND,BOLT_ROUND,10,11,72,4.7,.001,1.18F,false,true));
 public static final Item PLASMA_GUN=register("plasma_gun",new ImperialGunItem(PLASMA_CELL,PLASMA_CELL,18,18,48,3.2,.001,.75F,false,false));
 public static final Item MELTA_GUN=register("melta_gun",new ImperialGunItem(PROMETHIUM_CELL,PROMETHIUM_CELL,24,28,24,2.8,0,1.25F,false,false));
 public static final Item HEAVY_BOLTER=register("heavy_bolter",new ImperialGunItem(BOLT_ROUND,BOLT_ROUND,16,9,64,4.2,.002,.82F,false,true));
 public static final Item BOLT_PISTOL=register("bolt_pistol",new ImperialGunItem(BOLT_ROUND,BOLT_ROUND,9,10,40,4.5,.001,1.1F,false,false));
 public static final Item ORK_SHOOTA=register("ork_shoota",new ImperialGunItem(SCRAP_ROUND,SCRAP_ROUND,8,8,40,3.6,.006,.9F,false,true));
 public static final Item TYRANID_FLESHBORER=register("tyranid_fleshborer",new ImperialGunItem(BIOMASS_SPIKE,BIOMASS_SPIKE,7,6,32,3.1,.012,1F,false,true));
 public static final Item NECRON_GAUSS_FLAYER=register("gauss_flayer",new ImperialGunItem(GAUSS_CELL,GAUSS_CELL,11,12,72,4.5,0,1.55F,true,false));
 public static final Item TAU_PULSE_RIFLE=register("tau_pulse_rifle",new ImperialGunItem(PULSE_CELL,PULSE_CELL,10,10,70,4.6,0,1.35F,true,false));
 public static final Item AELDARI_SHURIKEN_CATAPULT=register("shuriken_catapult",new ImperialGunItem(SHURIKEN_DISC,SHURIKEN_DISC,9,6,48,5,.001,1.6F,false,true));
 public static final Item CHAOS_BOLTER_GUN=register("chaos_bolter",new ImperialGunItem(CHAOS_BOLT,CHAOS_BOLT,13,15,52,3.9,.002,.8F,false,true));
 public static final Item TYRANID_VENOM_CANNON=register("venom_cannon",new ImperialGunItem(VENOM_SPIKE,VENOM_SPIKE,19,22,38,2.8,.009,.9F,false,false));

 public static final Item IMPERIAL_BASTION_KIT=register("imperial_bastion_kit",new StructurePlacerItem(StructurePlacerItem.Design.IMPERIAL_BASTION));
 public static final Item MANUFACTORUM_KIT=register("manufactorum_kit",new StructurePlacerItem(StructurePlacerItem.Design.MANUFACTORUM));
 public static final Item ORK_FORT_KIT=register("ork_fort_kit",new StructurePlacerItem(StructurePlacerItem.Design.ORK_FORT));
 public static final Item CHAOS_ALTAR_KIT=register("chaos_altar_kit",new StructurePlacerItem(StructurePlacerItem.Design.CHAOS_ALTAR));
 public static final Item NECRON_OBELISK_KIT=register("necron_obelisk_kit",new StructurePlacerItem(StructurePlacerItem.Design.NECRON_OBELISK));
 public static final Item TAU_SHIELD_GENERATOR_KIT=register("tau_shield_generator_kit",new StructurePlacerItem(StructurePlacerItem.Design.TAU_GENERATOR));
 public static final Item AELDARI_WAYSTONE_KIT=register("aeldari_waystone_kit",new StructurePlacerItem(StructurePlacerItem.Design.AELDARI_WAYSTONE));
 public static final Item TYRANID_BIOMASS_NEST_KIT=register("tyranid_biomass_nest_kit",new StructurePlacerItem(StructurePlacerItem.Design.TYRANID_NEST));
 public static final Item VOX_RELAY_KIT=register("vox_relay_kit",new StructurePlacerItem(StructurePlacerItem.Design.VOX_RELAY));

 public static final Item CHAIN_SWORD=register("chainsword",new ChainswordItem());
 public static final Item ASTARTES_EXOSKELETON=register("astartes_exoskeleton",new AstartesExoskeletonItem());
 public static final Item ORK_BOY_SPAWN_EGG=register("ork_boy_spawn_egg",new SpawnEggItem(ModEntities.ORK_BOY,0x4D8A35,0x8B2E24,new Item.Properties()));
 public static final Item HORMAGAUNT_SPAWN_EGG=register("hormagaunt_spawn_egg",new SpawnEggItem(ModEntities.HORMAGAUNT,0x45223E,0xB34C52,new Item.Properties()));
 public static final Item GUARDSMAN_SPAWN_EGG=register("guardsman_spawn_egg",new SpawnEggItem(ModEntities.GUARDSMAN,0x57644C,0xA48E69,new Item.Properties()));
 public static final Item CHAOS_MARINE_SPAWN_EGG=register("chaos_marine_spawn_egg",new SpawnEggItem(ModEntities.CHAOS_MARINE,0x4B1E26,0xC59A58,new Item.Properties()));
 public static final Item NECRON_WARRIOR_SPAWN_EGG=register("necron_warrior_spawn_egg",new SpawnEggItem(ModEntities.NECRON_WARRIOR,0x263F3B,0x62C6A0,new Item.Properties()));
 public static final Item TAU_FIRE_WARRIOR_SPAWN_EGG=register("tau_fire_warrior_spawn_egg",new SpawnEggItem(ModEntities.TAU_FIRE_WARRIOR,0x315A91,0xD17B35,new Item.Properties()));
 public static final Item AELDARI_GUARDIAN_SPAWN_EGG=register("aeldari_guardian_spawn_egg",new SpawnEggItem(ModEntities.AELDARI_GUARDIAN,0x3D5363,0x4DC2B9,new Item.Properties()));
 public static final Item TYRANID_WARRIOR_SPAWN_EGG=register("tyranid_warrior_spawn_egg",new SpawnEggItem(ModEntities.TYRANID_WARRIOR,0x572E64,0xA0C35B,new Item.Properties()));
 public static final Item GENESTEALER_SPAWN_EGG=register("genestealer_spawn_egg",new SpawnEggItem(ModEntities.GENESTEALER,0x432657,0xB05B8D,new Item.Properties()));
    public static final Item ASTARTES_INTERCESSOR_SPAWN_EGG=register("astartes_intercessor_spawn_egg",new SpawnEggItem(ModEntities.ASTARTES_INTERCESSOR,0x273B49,0xC6A86B,new Item.Properties()));
    public static final Item BATTLE_SISTER_SPAWN_EGG=register("battle_sister_spawn_egg",new SpawnEggItem(ModEntities.BATTLE_SISTER,0x762B36,0xD5C9B0,new Item.Properties()));
    public static final Item CUSTODIAN_GUARD_SPAWN_EGG=register("custodian_guard_spawn_egg",new SpawnEggItem(ModEntities.CUSTODIAN_GUARD,0xB58D45,0x292B31,new Item.Properties()));
    public static final Item ORK_NOB_SPAWN_EGG=register("ork_nob_spawn_egg",new SpawnEggItem(ModEntities.ORK_NOB,0x4D8A35,0x9E4931,new Item.Properties()));
    public static final Item GRETCHIN_SPAWN_EGG=register("gretchin_spawn_egg",new SpawnEggItem(ModEntities.GRETCHIN,0x6B9750,0x6B4735,new Item.Properties()));
    public static final Item TERMAGANT_SPAWN_EGG=register("termagant_spawn_egg",new SpawnEggItem(ModEntities.TERMAGANT,0x53335F,0xB65A76,new Item.Properties()));
    public static final Item NECRON_IMMORTAL_SPAWN_EGG=register("necron_immortal_spawn_egg",new SpawnEggItem(ModEntities.NECRON_IMMORTAL,0x314B42,0x61E5A0,new Item.Properties()));
    public static final Item TAU_CRISIS_SUIT_SPAWN_EGG=register("tau_crisis_suit_spawn_egg",new SpawnEggItem(ModEntities.TAU_CRISIS_SUIT,0x3B6391,0xE08A3E,new Item.Properties()));
    public static final Item DRUKHARI_WARRIOR_SPAWN_EGG=register("drukhari_warrior_spawn_egg",new SpawnEggItem(ModEntities.DRUKHARI_WARRIOR,0x382746,0x73B8B8,new Item.Properties()));
    public static final Item CHAOS_CULTIST_SPAWN_EGG=register("chaos_cultist_spawn_egg",new SpawnEggItem(ModEntities.CHAOS_CULTIST,0x49232B,0xB64A42,new Item.Properties()));
 private static Item reg(String n){return register(n,new Item(new Item.Properties()));}
 private static Item register(String n,Item i){return Registry.register(BuiltInRegistries.ITEM,Imperium.id(n),i);}
 public static void initialize(){} private ModItems(){}
}