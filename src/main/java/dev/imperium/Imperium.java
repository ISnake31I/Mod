package dev.imperium;

import dev.imperium.registry.ModBlocks;
import dev.imperium.registry.ModEntities;
import dev.imperium.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.CreativeModeTabs;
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
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.0D));

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.ORK_BOY, 9, 1, 3);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                ModEntities.HORMAGAUNT, 7, 2, 4);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(ModItems.LASGUN);
            entries.accept(ModItems.BOLTGUN);
            entries.accept(ModItems.BOLT_RIFLE);
            entries.accept(ModItems.CHAIN_SWORD);
            entries.accept(ModItems.CHARGE_CELL);
            entries.accept(ModItems.BOLT_ROUND);
            entries.accept(ModItems.ASTARTES_HELMET);
            entries.accept(ModItems.ASTARTES_CHESTPLATE);
            entries.accept(ModItems.ASTARTES_LEGGINGS);
            entries.accept(ModItems.ASTARTES_BOOTS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(ModItems.ORK_BOY_SPAWN_EGG);
            entries.accept(ModItems.HORMAGAUNT_SPAWN_EGG);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries ->
                entries.accept(ModBlocks.VOX_BEACON_ITEM));

        LOGGER.info("Imperium's Frontier: Astartes armour, Ork Boyz and Tyranid bioforms registered.");
    }
}
