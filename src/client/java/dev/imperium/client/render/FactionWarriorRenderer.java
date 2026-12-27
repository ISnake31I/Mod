package dev.imperium.client.render;
import dev.imperium.Imperium;import dev.imperium.client.model.FactionWarriorModel;import dev.imperium.entity.FactionWarrior;import dev.imperium.registry.ModEntities;import net.minecraft.client.renderer.entity.EntityRendererProvider;import net.minecraft.client.renderer.entity.MobRenderer;import net.minecraft.resources.ResourceLocation;
public final class FactionWarriorRenderer extends MobRenderer<FactionWarrior,FactionWarriorModel>{
 private static final ResourceLocation GUARDSMAN=Imperium.id("textures/entity/guardsman.png"),CHAOS=Imperium.id("textures/entity/chaos_marine.png"),NECRON=Imperium.id("textures/entity/necron_warrior.png"),TAU=Imperium.id("textures/entity/tau_fire_warrior.png"),AELDARI=Imperium.id("textures/entity/aeldari_guardian.png"),TYRANID=Imperium.id("textures/entity/tyranid_warrior.png"),GENE=Imperium.id("textures/entity/genestealer.png");
 private static final ResourceLocation ASTARTES_INTERCESSOR_TEX=Imperium.id("textures/entity/astartes_intercessor.png");
 private static final ResourceLocation BATTLE_SISTER_TEX=Imperium.id("textures/entity/battle_sister.png");
 private static final ResourceLocation CUSTODIAN_GUARD_TEX=Imperium.id("textures/entity/custodian_guard.png");
 private static final ResourceLocation ORK_NOB_TEX=Imperium.id("textures/entity/ork_nob.png");
 private static final ResourceLocation GRETCHIN_TEX=Imperium.id("textures/entity/gretchin.png");
 private static final ResourceLocation TERMAGANT_TEX=Imperium.id("textures/entity/termagant.png");
 private static final ResourceLocation NECRON_IMMORTAL_TEX=Imperium.id("textures/entity/necron_immortal.png");
 private static final ResourceLocation TAU_CRISIS_SUIT_TEX=Imperium.id("textures/entity/tau_crisis_suit.png");
 private static final ResourceLocation DRUKHARI_WARRIOR_TEX=Imperium.id("textures/entity/drukhari_warrior.png");
 private static final ResourceLocation CHAOS_CULTIST_TEX=Imperium.id("textures/entity/chaos_cultist.png");
 public FactionWarriorRenderer(EntityRendererProvider.Context c){super(c,new FactionWarriorModel(c.bakeLayer(FactionWarriorModel.LAYER)),.45F);}
 @Override public ResourceLocation getTextureLocation(FactionWarrior e){
  if(e.getType()==ModEntities.CHAOS_MARINE)return CHAOS;if(e.getType()==ModEntities.NECRON_WARRIOR)return NECRON;if(e.getType()==ModEntities.TAU_FIRE_WARRIOR)return TAU;if(e.getType()==ModEntities.AELDARI_GUARDIAN)return AELDARI;if(e.getType()==ModEntities.TYRANID_WARRIOR)return TYRANID;if(e.getType()==ModEntities.GENESTEALER)return GENE;
  if(e.getType()==ModEntities.ASTARTES_INTERCESSOR)return ASTARTES_INTERCESSOR_TEX;
  if(e.getType()==ModEntities.BATTLE_SISTER)return BATTLE_SISTER_TEX;
  if(e.getType()==ModEntities.CUSTODIAN_GUARD)return CUSTODIAN_GUARD_TEX;
  if(e.getType()==ModEntities.ORK_NOB)return ORK_NOB_TEX;
  if(e.getType()==ModEntities.GRETCHIN)return GRETCHIN_TEX;
  if(e.getType()==ModEntities.TERMAGANT)return TERMAGANT_TEX;
  if(e.getType()==ModEntities.NECRON_IMMORTAL)return NECRON_IMMORTAL_TEX;
  if(e.getType()==ModEntities.TAU_CRISIS_SUIT)return TAU_CRISIS_SUIT_TEX;
  if(e.getType()==ModEntities.DRUKHARI_WARRIOR)return DRUKHARI_WARRIOR_TEX;
  if(e.getType()==ModEntities.CHAOS_CULTIST)return CHAOS_CULTIST_TEX;
  return GUARDSMAN;
 }
}