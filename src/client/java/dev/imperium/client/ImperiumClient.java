package dev.imperium.client;
import dev.imperium.client.model.*;import dev.imperium.client.render.*;import dev.imperium.registry.ModEntities;import net.fabricmc.api.ClientModInitializer;import net.fabricmc.fabric.api.client.rendering.v1.*;import net.minecraft.client.renderer.entity.player.PlayerRenderer;
public class ImperiumClient implements ClientModInitializer{
 @Override public void onInitializeClient(){
  EntityModelLayerRegistry.registerModelLayer(OrkBoyModel.LAYER,OrkBoyModel::createBodyLayer);EntityModelLayerRegistry.registerModelLayer(HormagauntModel.LAYER,HormagauntModel::createBodyLayer);EntityModelLayerRegistry.registerModelLayer(FactionWarriorModel.LAYER,FactionWarriorModel::createBodyLayer);EntityModelLayerRegistry.registerModelLayer(AstartesExoskeletonModel.LAYER,AstartesExoskeletonModel::createBodyLayer);
  EntityRendererRegistry.register(ModEntities.ORK_BOY,OrkBoyRenderer::new);EntityRendererRegistry.register(ModEntities.HORMAGAUNT,HormagauntRenderer::new);EntityRendererRegistry.register(ModEntities.GUARDSMAN,FactionWarriorRenderer::new);EntityRendererRegistry.register(ModEntities.CHAOS_MARINE,FactionWarriorRenderer::new);EntityRendererRegistry.register(ModEntities.NECRON_WARRIOR,FactionWarriorRenderer::new);EntityRendererRegistry.register(ModEntities.TAU_FIRE_WARRIOR,FactionWarriorRenderer::new);EntityRendererRegistry.register(ModEntities.AELDARI_GUARDIAN,FactionWarriorRenderer::new);EntityRendererRegistry.register(ModEntities.TYRANID_WARRIOR,FactionWarriorRenderer::new);EntityRendererRegistry.register(ModEntities.GENESTEALER,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.ASTARTES_INTERCESSOR,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.BATTLE_SISTER,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.CUSTODIAN_GUARD,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.ORK_NOB,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.GRETCHIN,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.TERMAGANT,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.NECRON_IMMORTAL,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.TAU_CRISIS_SUIT,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.DRUKHARI_WARRIOR,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.CHAOS_CULTIST,FactionWarriorRenderer::new);
  EntityRendererRegistry.register(ModEntities.IMPERIAL_PROJECTILE,c->new net.minecraft.client.renderer.entity.ThrownItemRenderer<>(c,.30F,true));
  LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,ctx)->{if(renderer instanceof PlayerRenderer p)helper.register(new AstartesExoskeletonLayer(p,ctx));});
 }
}