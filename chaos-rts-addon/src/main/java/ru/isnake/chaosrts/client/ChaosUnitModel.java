package ru.isnake.chaosrts.client;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.core.animatable.GeoAnimatable;

/** Reads the original Born in Chaos model, texture and animation files. */
public final class ChaosUnitModel<T extends GeoAnimatable> extends GeoModel<T> {
    private final ResourceLocation model;
    private final ResourceLocation texture;
    private final ResourceLocation animations;

    public ChaosUnitModel(String model, String texture, String animations) {
        this.model = ResourceLocation.fromNamespaceAndPath("born_in_chaos_v1", model);
        this.texture = ResourceLocation.fromNamespaceAndPath("born_in_chaos_v1", texture);
        this.animations = ResourceLocation.fromNamespaceAndPath("born_in_chaos_v1", animations);
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return animations;
    }
}
