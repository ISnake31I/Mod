package dev.imperium.registry;

import dev.imperium.Imperium;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModItemGroups {
    public static final CreativeModeTab IMPERIUM_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Imperium.id("arsenal"),
            CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemGroup.imperium.arsenal"))
                    .icon(() -> new ItemStack(ModItems.ASTARTES_EXOSKELETON))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.ASTARTES_EXOSKELETON);
                        output.accept(ModItems.LASGUN);
                        output.accept(ModItems.BOLTGUN);
                        output.accept(ModItems.BOLT_RIFLE);
                        output.accept(ModItems.BOLT_PISTOL);
                        output.accept(ModItems.HEAVY_BOLTER);
                        output.accept(ModItems.PLASMA_GUN);
                        output.accept(ModItems.MELTA_GUN);
                        output.accept(ModItems.CHAIN_SWORD);
                        output.accept(ModItems.ORK_SHOOTA);
                        output.accept(ModItems.TYRANID_FLESHBORER);
                        output.accept(ModItems.NECRON_GAUSS_FLAYER);
                        output.accept(ModItems.TAU_PULSE_RIFLE);
                        output.accept(ModItems.AELDARI_SHURIKEN_CATAPULT);
                        output.accept(ModItems.CHAOS_BOLTER_GUN);
                        output.accept(ModItems.TYRANID_VENOM_CANNON);
                        output.accept(ModItems.CHARGE_CELL);
                        output.accept(ModItems.BOLT_ROUND);
                        output.accept(ModItems.LAS_BOLT);
                        output.accept(ModItems.PLASMA_CELL);
                        output.accept(ModItems.PROMETHIUM_CELL);
                        output.accept(ModItems.SCRAP_ROUND);
                        output.accept(ModItems.BIOMASS_SPIKE);
                        output.accept(ModItems.GAUSS_CELL);
                        output.accept(ModItems.PULSE_CELL);
                        output.accept(ModItems.SHURIKEN_DISC);
                        output.accept(ModItems.CHAOS_BOLT);
                        output.accept(ModItems.VENOM_SPIKE);
                        output.accept(ModBlocks.VOX_BEACON_ITEM);
                        output.accept(ModItems.ORK_BOY_SPAWN_EGG);
                        output.accept(ModItems.HORMAGAUNT_SPAWN_EGG);
                        output.accept(ModItems.GUARDSMAN_SPAWN_EGG);
                        output.accept(ModItems.CHAOS_MARINE_SPAWN_EGG);
                        output.accept(ModItems.NECRON_WARRIOR_SPAWN_EGG);
                        output.accept(ModItems.TAU_FIRE_WARRIOR_SPAWN_EGG);
                        output.accept(ModItems.AELDARI_GUARDIAN_SPAWN_EGG);
                        output.accept(ModItems.TYRANID_WARRIOR_SPAWN_EGG);
                        output.accept(ModItems.GENESTEALER_SPAWN_EGG);
                    })
                    .build()
    );

    public static void initialize() { }
    private ModItemGroups() { }
}
