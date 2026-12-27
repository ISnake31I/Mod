package dev.imperium.client.render;

import dev.imperium.Imperium;
import dev.imperium.client.model.FactionWarriorModel;
import dev.imperium.entity.FactionWarrior;
import dev.imperium.registry.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public final class FactionWarriorRenderer extends MobRenderer<FactionWarrior, FactionWarriorModel> {
    private static final ResourceLocation GUARDSMAN = Imperium.id("textures/entity/guardsman.png");
    private static final ResourceLocation CHAOS = Imperium.id("textures/entity/chaos_marine.png");
    private static final ResourceLocation NECRON = Imperium.id("textures/entity/necron_warrior.png");
    private static final ResourceLocation TAU = Imperium.id("textures/entity/tau_fire_warrior.png");
    private static final ResourceLocation AELDARI = Imperium.id("textures/entity/aeldari_guardian.png");
    private static final ResourceLocation TYRANID = Imperium.id("textures/entity/tyranid_warrior.png");
    private static final ResourceLocation GENESTEALER = Imperium.id("textures/entity/genestealer.png");

    public FactionWarriorRenderer(EntityRendererProvider.Context context) {
        super(context, new FactionWarriorModel(context.bakeLayer(FactionWarriorModel.LAYER)), 0.45F);
    }

    @Override
    public ResourceLocation getTextureLocation(FactionWarrior entity) {
        if (entity.getType() == ModEntities.CHAOS_MARINE) return CHAOS;
        if (entity.getType() == ModEntities.NECRON_WARRIOR) return NECRON;
        if (entity.getType() == ModEntities.TAU_FIRE_WARRIOR) return TAU;
        if (entity.getType() == ModEntities.AELDARI_GUARDIAN) return AELDARI;
        if (entity.getType() == ModEntities.TYRANID_WARRIOR) return TYRANID;
        if (entity.getType() == ModEntities.GENESTEALER) return GENESTEALER;
        return GUARDSMAN;
    }
}
