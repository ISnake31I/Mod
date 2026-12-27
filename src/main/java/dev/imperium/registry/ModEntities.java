package dev.imperium.registry;

import dev.imperium.Imperium;
import dev.imperium.entity.FactionWarrior;
import dev.imperium.entity.Hormagaunt;
import dev.imperium.entity.OrkBoy;
import dev.imperium.item.ImperialProjectile;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    public static final EntityType<OrkBoy> ORK_BOY = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Imperium.id("ork_boy"),
            EntityType.Builder.of(OrkBoy::new, MobCategory.MONSTER)
                    .sized(0.92F, 2.35F).clientTrackingRange(10).build("ork_boy"));

    public static final EntityType<Hormagaunt> HORMAGAUNT = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Imperium.id("hormagaunt"),
            EntityType.Builder.of(Hormagaunt::new, MobCategory.MONSTER)
                    .sized(0.72F, 1.35F).clientTrackingRange(10).build("hormagaunt"));

    public static final EntityType<FactionWarrior> GUARDSMAN = soldier("guardsman", 0.60F, 1.95F);
    public static final EntityType<FactionWarrior> CHAOS_MARINE = soldier("chaos_marine", 0.78F, 2.05F);
    public static final EntityType<FactionWarrior> NECRON_WARRIOR = soldier("necron_warrior", 0.66F, 1.95F);
    public static final EntityType<FactionWarrior> TAU_FIRE_WARRIOR = soldier("tau_fire_warrior", 0.62F, 1.92F);
    public static final EntityType<FactionWarrior> AELDARI_GUARDIAN = soldier("aeldari_guardian", 0.58F, 1.98F);
    public static final EntityType<FactionWarrior> TYRANID_WARRIOR = soldier("tyranid_warrior", 0.92F, 2.10F);
    public static final EntityType<FactionWarrior> GENESTEALER = soldier("genestealer", 0.68F, 1.75F);

    public static final EntityType<ImperialProjectile> IMPERIAL_PROJECTILE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Imperium.id("imperial_projectile"),
            EntityType.Builder.<ImperialProjectile>of(ImperialProjectile::new, MobCategory.MISC)
                    .sized(0.16F, 0.16F).clientTrackingRange(6).updateInterval(1)
                    .build("imperial_projectile"));

    private static EntityType<FactionWarrior> soldier(String name, float width, float height) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, Imperium.id(name),
                EntityType.Builder.<FactionWarrior>of(FactionWarrior::new, MobCategory.MONSTER)
                        .sized(width, height).clientTrackingRange(10).build(name));
    }

    public static void initialize() {
    }

    private ModEntities() {
    }
}
