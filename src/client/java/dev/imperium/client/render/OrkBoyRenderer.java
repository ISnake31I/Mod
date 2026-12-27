package dev.imperium.client.render;

import dev.imperium.Imperium;
import dev.imperium.client.model.OrkBoyModel;
import dev.imperium.entity.OrkBoy;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OrkBoyRenderer extends MobRenderer<OrkBoy, OrkBoyModel> {
    private static final ResourceLocation TEXTURE = Imperium.id("textures/entity/ork_boy.png");

    public OrkBoyRenderer(EntityRendererProvider.Context context) {
        super(context, new OrkBoyModel(context.bakeLayer(OrkBoyModel.LAYER)), 0.65F);
    }

    @Override
    public ResourceLocation getTextureLocation(OrkBoy entity) {
        return TEXTURE;
    }
}
