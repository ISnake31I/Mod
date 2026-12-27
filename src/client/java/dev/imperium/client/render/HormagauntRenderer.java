package dev.imperium.client.render;

import dev.imperium.Imperium;
import dev.imperium.client.model.HormagauntModel;
import dev.imperium.entity.Hormagaunt;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class HormagauntRenderer extends MobRenderer<Hormagaunt, HormagauntModel> {
    private static final ResourceLocation TEXTURE = Imperium.id("textures/entity/hormagaunt.png");

    public HormagauntRenderer(EntityRendererProvider.Context context) {
        super(context, new HormagauntModel(context.bakeLayer(HormagauntModel.LAYER)), 0.38F);
    }

    @Override
    public ResourceLocation getTextureLocation(Hormagaunt entity) {
        return TEXTURE;
    }
}
