package dev.imperium.registry;

import dev.imperium.Imperium;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    public static final Block VOX_BEACON = Registry.register(
            BuiltInRegistries.BLOCK,
            Imperium.id("vox_beacon"),
            new Block(BlockBehaviour.Properties.of()
                    .strength(3.5F, 6.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 9)
                    .requiresCorrectToolForDrops())
    );

    public static final Item VOX_BEACON_ITEM = Registry.register(
            BuiltInRegistries.ITEM,
            Imperium.id("vox_beacon"),
            new BlockItem(VOX_BEACON, new Item.Properties())
    );

    public static void initialize() {
    }

    private ModBlocks() {
    }
}
