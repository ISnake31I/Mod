package dev.imperium.registry;

import dev.imperium.Imperium;
import dev.imperium.entity.Hormagaunt;
import dev.imperium.entity.OrkBoy;
import dev.imperium.item.ImperialProjectile;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    public static final EntityType<OrkBoy> ORK_BOY = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Imperium.id("ork_boy"),
            EntityType.Builder.of(OrkBoy::new, MobCategory.MONSTER)
                    .sized(0.92F, 2.35F)
                    .clientTrackingRange(10)
                    .build("ork_boy")
    );

    public static final EntityType<Hormagaunt> HORMAGAUNT = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Imperium.id("hormagaunt"),
            EntityType.Builder.of(Hormagaunt::new, MobCategory.MONSTER)
                    .sized(0.72F, 1.35F)
                    .clientTrackingRange(10)
                    .build("hormagaunt")
    );

    public static final EntityType<ImperialProjectile> IMPERIAL_PROJECTILE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Imperium.id("imperial_projectile"),
            EntityType.Builder.<ImperialProjectile>of(ImperialProjectile::new, MobCategory.MISC)
                    .sized(0.16F, 0.16F)
                    .clientTrackingRange(6)
                    .updateInterval(1)
                    .build("imperial_projectile")
    );

    public static void initialize() {
    }

    private ModEntities() {
    }
}
