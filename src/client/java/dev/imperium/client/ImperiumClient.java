package dev.imperium.client;

import dev.imperium.client.render.OrkBoyRenderer;
import dev.imperium.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class ImperiumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(ModEntities.ORK_BOY, OrkBoyRenderer::new);
    }
}
