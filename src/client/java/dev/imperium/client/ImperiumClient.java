package dev.imperium.client;
import dev.imperium.client.model.*;import dev.imperium.client.render.*;import dev.imperium.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;import net.fabricmc.fabric.api.client.rendering.v1.*;import net.minecraft.client.renderer.entity.player.PlayerRenderer;
public class ImperiumClient implements ClientModInitializer{
 @Override public void onInitializeClient(){
  EntityModelLayerRegistry.registerModelLayer(OrkBoyModel.LAYER,OrkBoyModel::createBodyLayer);
  EntityModelLayerRegistry.registerModelLayer(HormagauntModel.LAYER,HormagauntModel::createBodyLayer);
  EntityModelLayerRegistry.registerModelLayer(AstartesExoskeletonModel.LAYER,AstartesExoskeletonModel::createBodyLayer);
  for(String v:FactionWarriorModel.VARIANTS)EntityModelLayerRegistry.registerModelLayer(FactionWarriorModel.layer(v),()->FactionWarriorModel.createBodyLayer(v));
  EntityRendererRegistry.register(ModEntities.ORK_BOY,OrkBoyRenderer::new);
  EntityRendererRegistry.register(ModEntities.HORMAGAUNT,HormagauntRenderer::new);
  EntityRendererRegistry.register(ModEntities.GUARDSMAN,c->new FactionWarriorRenderer(c,"guardsman"));
  EntityRendererRegistry.register(ModEntities.CHAOS_MARINE,c->new FactionWarriorRenderer(c,"chaos_marine"));
  EntityRendererRegistry.register(ModEntities.NECRON_WARRIOR,c->new FactionWarriorRenderer(c,"necron_warrior"));
  EntityRendererRegistry.register(ModEntities.TAU_FIRE_WARRIOR,c->new FactionWarriorRenderer(c,"tau_fire_warrior"));
  EntityRendererRegistry.register(ModEntities.AELDARI_GUARDIAN,c->new FactionWarriorRenderer(c,"aeldari_guardian"));
  EntityRendererRegistry.register(ModEntities.TYRANID_WARRIOR,c->new FactionWarriorRenderer(c,"tyranid_warrior"));
  EntityRendererRegistry.register(ModEntities.GENESTEALER,c->new FactionWarriorRenderer(c,"genestealer"));
  EntityRendererRegistry.register(ModEntities.ASTARTES_INTERCESSOR,c->new FactionWarriorRenderer(c,"astartes_intercessor"));
  EntityRendererRegistry.register(ModEntities.BATTLE_SISTER,c->new FactionWarriorRenderer(c,"battle_sister"));
  EntityRendererRegistry.register(ModEntities.CUSTODIAN_GUARD,c->new FactionWarriorRenderer(c,"custodian_guard"));
  EntityRendererRegistry.register(ModEntities.ORK_NOB,c->new FactionWarriorRenderer(c,"ork_nob"));
  EntityRendererRegistry.register(ModEntities.GRETCHIN,c->new FactionWarriorRenderer(c,"gretchin"));
  EntityRendererRegistry.register(ModEntities.TERMAGANT,c->new FactionWarriorRenderer(c,"termagant"));
  EntityRendererRegistry.register(ModEntities.NECRON_IMMORTAL,c->new FactionWarriorRenderer(c,"necron_immortal"));
  EntityRendererRegistry.register(ModEntities.TAU_CRISIS_SUIT,c->new FactionWarriorRenderer(c,"tau_crisis_suit"));
  EntityRendererRegistry.register(ModEntities.DRUKHARI_WARRIOR,c->new FactionWarriorRenderer(c,"drukhari_warrior"));
  EntityRendererRegistry.register(ModEntities.CHAOS_CULTIST,c->new FactionWarriorRenderer(c,"chaos_cultist"));
  EntityRendererRegistry.register(ModEntities.IMPERIAL_PROJECTILE,c->new net.minecraft.client.renderer.entity.ThrownItemRenderer<>(c,.30F,true));
  LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,ctx)->{if(renderer instanceof PlayerRenderer p)helper.register(new AstartesExoskeletonLayer(p,ctx));});
 }
}
