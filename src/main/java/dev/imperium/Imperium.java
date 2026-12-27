package dev.imperium;
import dev.imperium.registry.*;import net.fabricmc.api.ModInitializer;import net.fabricmc.fabric.api.biome.v1.BiomeModifications;import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;import net.minecraft.resources.ResourceLocation;import net.minecraft.world.entity.EntityType;import net.minecraft.world.entity.MobCategory;import net.minecraft.world.entity.ai.attributes.Attributes;import net.minecraft.world.entity.monster.Monster;import org.slf4j.Logger;import org.slf4j.LoggerFactory;
public class Imperium implements ModInitializer{
 public static final String MOD_ID="imperium";public static final Logger LOGGER=LoggerFactory.getLogger(MOD_ID);public static ResourceLocation id(String p){return ResourceLocation.fromNamespaceAndPath(MOD_ID,p);}
 @Override public void onInitialize(){
  ModItems.initialize();ModBlocks.initialize();ModEntities.initialize();ModItemGroups.initialize();
  FabricDefaultAttributeRegistry.register(ModEntities.ORK_BOY,Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,30).add(Attributes.MOVEMENT_SPEED,.28).add(Attributes.ATTACK_DAMAGE,6).add(Attributes.ARMOR,2).add(Attributes.FOLLOW_RANGE,28).add(Attributes.KNOCKBACK_RESISTANCE,.22));
  FabricDefaultAttributeRegistry.register(ModEntities.HORMAGAUNT,Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,10).add(Attributes.MOVEMENT_SPEED,.42).add(Attributes.ATTACK_DAMAGE,3).add(Attributes.ARMOR,1).add(Attributes.FOLLOW_RANGE,32));
  registerWarrior(ModEntities.GUARDSMAN,16,.25,3,0,24);registerWarrior(ModEntities.CHAOS_MARINE,32,.25,6,8,28);registerWarrior(ModEntities.NECRON_WARRIOR,28,.23,5,8,26);registerWarrior(ModEntities.TAU_FIRE_WARRIOR,18,.27,4,2,28);registerWarrior(ModEntities.AELDARI_GUARDIAN,18,.34,5,2,30);registerWarrior(ModEntities.TYRANID_WARRIOR,34,.30,7,7,32);registerWarrior(ModEntities.GENESTEALER,22,.38,7,3,28);
        registerWarrior(ModEntities.ASTARTES_INTERCESSOR,36.0D,0.27D,8.0D,12.0D,32.0D);
        registerWarrior(ModEntities.BATTLE_SISTER,22.0D,0.28D,5.0D,5.0D,28.0D);
        registerWarrior(ModEntities.CUSTODIAN_GUARD,52.0D,0.3D,11.0D,18.0D,36.0D);
        registerWarrior(ModEntities.ORK_NOB,44.0D,0.27D,9.0D,8.0D,30.0D);
        registerWarrior(ModEntities.GRETCHIN,8.0D,0.31D,1.0D,0.0D,16.0D);
        registerWarrior(ModEntities.TERMAGANT,12.0D,0.36D,3.0D,1.0D,28.0D);
        registerWarrior(ModEntities.NECRON_IMMORTAL,36.0D,0.22D,6.0D,11.0D,30.0D);
        registerWarrior(ModEntities.TAU_CRISIS_SUIT,48.0D,0.28D,8.0D,14.0D,34.0D);
        registerWarrior(ModEntities.DRUKHARI_WARRIOR,21.0D,0.4D,7.0D,3.0D,32.0D);
        registerWarrior(ModEntities.CHAOS_CULTIST,13.0D,0.27D,3.0D,1.0D,22.0D);
  spawn(ModEntities.ORK_BOY,9,1,3);spawn(ModEntities.HORMAGAUNT,7,2,4);spawn(ModEntities.GUARDSMAN,3,1,2);spawn(ModEntities.CHAOS_MARINE,2,1,1);spawn(ModEntities.NECRON_WARRIOR,2,1,2);spawn(ModEntities.TAU_FIRE_WARRIOR,2,1,2);spawn(ModEntities.AELDARI_GUARDIAN,2,1,2);spawn(ModEntities.TYRANID_WARRIOR,3,1,2);spawn(ModEntities.GENESTEALER,3,1,2);
        spawn(ModEntities.ASTARTES_INTERCESSOR,1,1,1);
        spawn(ModEntities.BATTLE_SISTER,1,1,1);
        spawn(ModEntities.CUSTODIAN_GUARD,1,1,1);
        spawn(ModEntities.ORK_NOB,2,1,1);
        spawn(ModEntities.GRETCHIN,4,2,4);
        spawn(ModEntities.TERMAGANT,4,2,4);
        spawn(ModEntities.NECRON_IMMORTAL,1,1,2);
        spawn(ModEntities.TAU_CRISIS_SUIT,1,1,1);
        spawn(ModEntities.DRUKHARI_WARRIOR,1,1,2);
        spawn(ModEntities.CHAOS_CULTIST,2,1,3);
  LOGGER.info("Imperium's Frontier faction roster registered.");
 }
 private static void spawn(EntityType<?> t,int w,int min,int max){BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),MobCategory.MONSTER,t,w,min,max);}
 private static void registerWarrior(EntityType<dev.imperium.entity.FactionWarrior> t,double h,double s,double d,double a,double r){FabricDefaultAttributeRegistry.register(t,Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,h).add(Attributes.MOVEMENT_SPEED,s).add(Attributes.ATTACK_DAMAGE,d).add(Attributes.ARMOR,a).add(Attributes.FOLLOW_RANGE,r));}
}