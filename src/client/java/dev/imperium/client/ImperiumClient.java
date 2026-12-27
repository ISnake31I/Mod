package dev.imperium.client;

import dev.imperium.client.model.AstartesExoskeletonModel;
import dev.imperium.client.model.FactionWarriorModel;
import dev.imperium.client.model.HormagauntModel;
import dev.imperium.client.model.OrkBoyModel;
import dev.imperium.client.render.AstartesExoskeletonLayer;
import dev.imperium.client.render.FactionWarriorRenderer;
import dev.imperium.client.render.HormagauntRenderer;
import dev.imperium.client.render.OrkBoyRenderer;
import dev.imperium.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;

public class ImperiumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(OrkBoyModel.LAYER, OrkBoyModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(HormagauntModel.LAYER, HormagauntModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(FactionWarriorModel.LAYER, FactionWarriorModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(
                AstartesExoskeletonModel.LAYER, AstartesExoskeletonModel::createBodyLayer);

        EntityRendererRegistry.register(ModEntities.ORK_BOY, OrkBoyRenderer::new);
        EntityRendererRegistry.register(ModEntities.HORMAGAUNT, HormagauntRenderer::new);
        EntityRendererRegistry.register(ModEntities.GUARDSMAN, FactionWarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities.CHAOS_MARINE, FactionWarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities.NECRON_WARRIOR, FactionWarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities.TAU_FIRE_WARRIOR, FactionWarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities.AELDARI_GUARDIAN, FactionWarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities.TYRANID_WARRIOR, FactionWarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities.GENESTEALER, FactionWarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities.IMPERIAL_PROJECTILE,
                context -> new net.minecraft.client.renderer.entity.ThrownItemRenderer<>(context, 0.30F, true));

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, registrationHelper, context) -> {
                    if (entityRenderer instanceof PlayerRenderer playerRenderer) {
                        registrationHelper.register(new AstartesExoskeletonLayer(playerRenderer, context));
                    }
                });
    }
}
