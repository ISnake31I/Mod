package ru.isnake.chaosrts.entities;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.isnake.chaosrts.ChaosRts;
import ru.isnake.chaosrts.entities.units.ChaosBabySkeletonUnit;
import ru.isnake.chaosrts.entities.units.ChaosBarrelZombieUnit;
import ru.isnake.chaosrts.entities.units.ChaosBloodyGadflyUnit;
import ru.isnake.chaosrts.entities.units.ChaosBoneImpUnit;
import ru.isnake.chaosrts.entities.units.ChaosBonescallerUnit;

/** Addon-owned RTS entity types. No Born in Chaos registry entries are changed. */
@Mod.EventBusSubscriber(modid = ChaosRts.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ChaosEntities {
    public static final DeferredRegister<EntityType<?>> REGISTER =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ChaosRts.MOD_ID);

    public static final RegistryObject<EntityType<ChaosBoneImpUnit>> BONE_IMP = REGISTER.register(
            "bone_imp_unit", () -> EntityType.Builder.<ChaosBoneImpUnit>of(ChaosBoneImpUnit::new, MobCategory.MONSTER)
                    .sized(0.55F, 1.05F).clientTrackingRange(10).updateInterval(3).build("bone_imp_unit"));

    public static final RegistryObject<EntityType<ChaosBabySkeletonUnit>> BABY_SKELETON = REGISTER.register(
            "baby_skeleton_unit", () -> EntityType.Builder.<ChaosBabySkeletonUnit>of(ChaosBabySkeletonUnit::new, MobCategory.MONSTER)
                    .sized(0.45F, 0.85F).clientTrackingRange(10).updateInterval(3).build("baby_skeleton_unit"));

    public static final RegistryObject<EntityType<ChaosBarrelZombieUnit>> BARREL_ZOMBIE = REGISTER.register(
            "barrel_zombie_unit", () -> EntityType.Builder.<ChaosBarrelZombieUnit>of(ChaosBarrelZombieUnit::new, MobCategory.MONSTER)
                    .sized(0.9F, 1.8F).clientTrackingRange(10).updateInterval(3).build("barrel_zombie_unit"));

    public static final RegistryObject<EntityType<ChaosBonescallerUnit>> BONESCALLER = REGISTER.register(
            "bonescaller_unit", () -> EntityType.Builder.<ChaosBonescallerUnit>of(ChaosBonescallerUnit::new, MobCategory.MONSTER)
                    .sized(0.65F, 1.65F).clientTrackingRange(10).updateInterval(3).build("bonescaller_unit"));

    public static final RegistryObject<EntityType<ChaosBloodyGadflyUnit>> BLOODY_GADFLY = REGISTER.register(
            "bloody_gadfly_unit", () -> EntityType.Builder.<ChaosBloodyGadflyUnit>of(ChaosBloodyGadflyUnit::new, MobCategory.MONSTER)
                    .sized(0.7F, 0.75F).clientTrackingRange(10).updateInterval(3).build("bloody_gadfly_unit"));

    private ChaosEntities() {}

    public static void register(IEventBus modBus) {
        REGISTER.register(modBus);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(BONE_IMP.get(), ChaosBoneImpUnit.createAttributes().build());
        event.put(BABY_SKELETON.get(), ChaosBabySkeletonUnit.createAttributes().build());
        event.put(BARREL_ZOMBIE.get(), ChaosBarrelZombieUnit.createAttributes().build());
        event.put(BONESCALLER.get(), ChaosBonescallerUnit.createAttributes().build());
        event.put(BLOODY_GADFLY.get(), ChaosBloodyGadflyUnit.createAttributes().build());
    }
}
