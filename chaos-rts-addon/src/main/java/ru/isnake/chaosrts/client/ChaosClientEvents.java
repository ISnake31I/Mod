package ru.isnake.chaosrts.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.isnake.chaosrts.ChaosRts;
import ru.isnake.chaosrts.entities.ChaosEntities;
import ru.isnake.chaosrts.entities.units.ChaosBabySkeletonUnit;
import ru.isnake.chaosrts.entities.units.ChaosBarrelZombieUnit;
import ru.isnake.chaosrts.entities.units.ChaosBloodyGadflyUnit;
import ru.isnake.chaosrts.entities.units.ChaosBoneImpUnit;
import ru.isnake.chaosrts.entities.units.ChaosBonescallerUnit;

@Mod.EventBusSubscriber(modid = ChaosRts.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ChaosClientEvents {
    private ChaosClientEvents() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ChaosEntities.BONE_IMP.get(), ctx -> boneImp(ctx));
        event.registerEntityRenderer(ChaosEntities.BABY_SKELETON.get(), ctx -> babySkeleton(ctx));
        event.registerEntityRenderer(ChaosEntities.BARREL_ZOMBIE.get(), ctx -> barrelZombie(ctx));
        event.registerEntityRenderer(ChaosEntities.BONESCALLER.get(), ctx -> bonescaller(ctx));
        event.registerEntityRenderer(ChaosEntities.BLOODY_GADFLY.get(), ctx -> bloodyGadfly(ctx));
    }

    private static ChaosUnitRenderer<ChaosBoneImpUnit> boneImp(EntityRendererProvider.Context ctx) {
        return new ChaosUnitRenderer<>(ctx, new ChaosUnitModel<>(
                "geo/boneimp2.geo.json", "textures/entities/bone_imp.png",
                "animations/boneimp2.animation.json"));
    }

    private static ChaosUnitRenderer<ChaosBabySkeletonUnit> babySkeleton(EntityRendererProvider.Context ctx) {
        return new ChaosUnitRenderer<>(ctx, new ChaosUnitModel<>(
                "geo/babyskeleton2.geo.json", "textures/entities/baby_skeleton.png",
                "animations/babyskeleton2.animation.json"));
    }

    private static ChaosUnitRenderer<ChaosBarrelZombieUnit> barrelZombie(EntityRendererProvider.Context ctx) {
        return new ChaosUnitRenderer<>(ctx, new ChaosUnitModel<>(
                "geo/zombiesinabarrel.geo.json", "textures/entities/barrel_zombie.png",
                "animations/zombiesinabarrel.animation.json"));
    }

    private static ChaosUnitRenderer<ChaosBonescallerUnit> bonescaller(EntityRendererProvider.Context ctx) {
        return new ChaosUnitRenderer<>(ctx, new ChaosUnitModel<>(
                "geo/bonescaller.geo.json", "textures/entities/bonescaller.png",
                "animations/bonescaller.animation.json"));
    }

    private static ChaosUnitRenderer<ChaosBloodyGadflyUnit> bloodyGadfly(EntityRendererProvider.Context ctx) {
        return new ChaosUnitRenderer<>(ctx, new ChaosUnitModel<>(
                "geo/bloodygadfly.geo.json", "textures/entities/bloodygadfly.png",
                "animations/bloodygadfly.animation.json"));
    }
}
