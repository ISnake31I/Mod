package dev.imperium;

import dev.imperium.registry.ModBlocks;
import dev.imperium.registry.ModEntities;
import dev.imperium.registry.ModItemGroups;
import dev.imperium.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Imperium implements ModInitializer {
    public static final String MOD_ID = "imperium";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModBlocks.initialize();
        ModEntities.initialize();
        ModItemGroups.initialize();

        FabricDefaultAttributeRegistry.register(ModEntities.ORK_BOY, Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D)
                .add(Attributes.ARMOR, 2.0D)
                .add(Attributes.FOLLOW_RANGE, 28.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.22D));
        FabricDefaultAttributeRegistry.register(ModEntities.HORMAGAUNT, Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.42D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D)
                .add(Attributes.ARMOR, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D));

        registerWarrior(ModEntities.GUARDSMAN, 16.0D, 0.25D, 3.0D, 0.0D, 24.0D);
        registerWarrior(ModEntities.CHAOS_MARINE, 32.0D, 0.25D, 6.0D, 8.0D, 28.0D);
        registerWarrior(ModEntities.NECRON_WARRIOR, 28.0D, 0.23D, 5.0D, 8.0D, 26.0D);
        registerWarrior(ModEntities.TAU_FIRE_WARRIOR, 18.0D, 0.27D, 4.0D, 2.0D, 28.0D);
        registerWarrior(ModEntities.AELDARI_GUARDIAN, 18.0D, 0.34D, 5.0D, 2.0D, 30.0D);
        registerWarrior(ModEntities.TYRANID_WARRIOR, 34.0D, 0.30D, 7.0D, 7.0D, 32.0D);
        registerWarrior(ModEntities.GENESTEALER, 22.0D, 0.38D, 7.0D, 3.0D, 28.0D);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.ORK_BOY, 9, 1, 3);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.HORMAGAUNT, 7, 2, 4);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.GUARDSMAN, 3, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.CHAOS_MARINE, 2, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.NECRON_WARRIOR, 2, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.TAU_FIRE_WARRIOR, 2, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.AELDARI_GUARDIAN, 2, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.TYRANID_WARRIOR, 3, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.GENESTEALER, 3, 1, 2);

        LOGGER.info("Imperium's Frontier faction roster registered.");
    }

    private static void registerWarrior(EntityType<dev.imperium.entity.FactionWarrior> type,
                                        double health, double speed, double damage,
                                        double armor, double followRange) {
        FabricDefaultAttributeRegistry.register(type, Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, speed)
                .add(Attributes.ATTACK_DAMAGE, damage)
                .add(Attributes.ARMOR, armor)
                .add(Attributes.FOLLOW_RANGE, followRange));
    }
}
