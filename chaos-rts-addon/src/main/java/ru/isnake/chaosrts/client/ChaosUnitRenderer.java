package ru.isnake.chaosrts.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Mob;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public final class ChaosUnitRenderer<T extends Mob & GeoEntity> extends GeoEntityRenderer<T> {
    public ChaosUnitRenderer(EntityRendererProvider.Context context, ChaosUnitModel<T> model) {
        super(context, model);
        this.shadowRadius = 0.35F;
    }
}
