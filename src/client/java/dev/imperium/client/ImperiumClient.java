package dev.imperium.client;

import dev.imperium.client.model.HormagauntModel;
import dev.imperium.client.model.OrkBoyModel;
import dev.imperium.client.render.HormagauntRenderer;
import dev.imperium.client.render.OrkBoyRenderer;
import dev.imperium.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public class ImperiumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(OrkBoyModel.LAYER, OrkBoyModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(HormagauntModel.LAYER, HormagauntModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ORK_BOY, OrkBoyRenderer::new);
        EntityRendererRegistry.register(ModEntities.HORMAGAUNT, HormagauntRenderer::new);
    }
}
