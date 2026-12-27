package dev.imperium.client.render;

import dev.imperium.Imperium;
import dev.imperium.entity.OrkBoy;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OrkBoyRenderer extends MobRenderer<OrkBoy, ZombieModel<OrkBoy>> {
    private static final ResourceLocation TEXTURE = Imperium.id("textures/entity/ork_boy.png");

    public OrkBoyRenderer(EntityRendererProvider.Context context) {
        super(context, new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(OrkBoy entity) {
        return TEXTURE;
    }
}
