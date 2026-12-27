package dev.imperium.registry;
import dev.imperium.Imperium;import dev.imperium.entity.FactionWarrior;import dev.imperium.entity.Hormagaunt;import dev.imperium.entity.OrkBoy;import dev.imperium.item.ImperialProjectile;
import net.minecraft.core.Registry;import net.minecraft.core.registries.BuiltInRegistries;import net.minecraft.world.entity.EntityType;import net.minecraft.world.entity.MobCategory;
public final class ModEntities{
 public static final EntityType<OrkBoy> ORK_BOY=Registry.register(BuiltInRegistries.ENTITY_TYPE,Imperium.id("ork_boy"),EntityType.Builder.of(OrkBoy::new,MobCategory.MONSTER).sized(.92F,2.35F).clientTrackingRange(10).build("ork_boy"));
 public static final EntityType<Hormagaunt> HORMAGAUNT=Registry.register(BuiltInRegistries.ENTITY_TYPE,Imperium.id("hormagaunt"),EntityType.Builder.of(Hormagaunt::new,MobCategory.MONSTER).sized(.72F,1.35F).clientTrackingRange(10).build("hormagaunt"));
 public static final EntityType<FactionWarrior> GUARDSMAN=soldier("guardsman",.60F,1.95F);
 public static final EntityType<FactionWarrior> CHAOS_MARINE=soldier("chaos_marine",.78F,2.05F);
 public static final EntityType<FactionWarrior> NECRON_WARRIOR=soldier("necron_warrior",.66F,1.95F);
 public static final EntityType<FactionWarrior> TAU_FIRE_WARRIOR=soldier("tau_fire_warrior",.62F,1.92F);
 public static final EntityType<FactionWarrior> AELDARI_GUARDIAN=soldier("aeldari_guardian",.58F,1.98F);
 public static final EntityType<FactionWarrior> TYRANID_WARRIOR=soldier("tyranid_warrior",.92F,2.10F);
 public static final EntityType<FactionWarrior> GENESTEALER=soldier("genestealer",.68F,1.75F);
    public static final EntityType<FactionWarrior> ASTARTES_INTERCESSOR=soldier("astartes_intercessor",0.76F,2.08F);
    public static final EntityType<FactionWarrior> BATTLE_SISTER=soldier("battle_sister",0.62F,1.92F);
    public static final EntityType<FactionWarrior> CUSTODIAN_GUARD=soldier("custodian_guard",0.82F,2.18F);
    public static final EntityType<FactionWarrior> ORK_NOB=soldier("ork_nob",1.02F,2.42F);
    public static final EntityType<FactionWarrior> GRETCHIN=soldier("gretchin",0.42F,1.08F);
    public static final EntityType<FactionWarrior> TERMAGANT=soldier("termagant",0.62F,1.16F);
    public static final EntityType<FactionWarrior> NECRON_IMMORTAL=soldier("necron_immortal",0.68F,1.98F);
    public static final EntityType<FactionWarrior> TAU_CRISIS_SUIT=soldier("tau_crisis_suit",1.08F,2.32F);
    public static final EntityType<FactionWarrior> DRUKHARI_WARRIOR=soldier("drukhari_warrior",0.6F,1.88F);
    public static final EntityType<FactionWarrior> CHAOS_CULTIST=soldier("chaos_cultist",0.58F,1.82F);
 public static final EntityType<ImperialProjectile> IMPERIAL_PROJECTILE=Registry.register(BuiltInRegistries.ENTITY_TYPE,Imperium.id("imperial_projectile"),EntityType.Builder.<ImperialProjectile>of(ImperialProjectile::new,MobCategory.MISC).sized(.16F,.16F).clientTrackingRange(6).updateInterval(1).build("imperial_projectile"));
 private static EntityType<FactionWarrior> soldier(String n,float w,float h){return Registry.register(BuiltInRegistries.ENTITY_TYPE,Imperium.id(n),EntityType.Builder.<FactionWarrior>of(FactionWarrior::new,MobCategory.MONSTER).sized(w,h).clientTrackingRange(10).build(n));}
 public static void initialize(){} private ModEntities(){}
}