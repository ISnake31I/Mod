package dev.imperium.client;

import dev.imperium.client.render.OrkBoyRenderer;
import dev.imperium.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class ImperiumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.ORK_BOY, OrkBoyRenderer::new);
    }
}
