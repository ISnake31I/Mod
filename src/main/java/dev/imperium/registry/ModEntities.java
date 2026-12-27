package dev.imperium.registry;

import dev.imperium.Imperium;
import dev.imperium.entity.OrkBoy;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    public static final EntityType<OrkBoy> ORK_BOY = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Imperium.id("ork_boy"),
            EntityType.Builder.of(OrkBoy::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build("ork_boy")
    );

    public static void initialize() {
    }

    private ModEntities() {
    }
}
