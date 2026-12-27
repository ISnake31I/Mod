package dev.imperium.item;

import dev.imperium.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

/** A single kit constructs an actual oriented multi-block battlefield building. */
public final class StructurePlacerItem extends Item {
    public enum Design { IMPERIAL_BASTION, MANUFACTORUM, ORK_FORT, CHAOS_ALTAR, NECRON_OBELISK, TAU_GENERATOR, AELDARI_WAYSTONE, TYRANID_NEST, VOX_RELAY }
    private record Part(int x, int y, int z, BlockState state) { }
    private final Design design;

    public StructurePlacerItem(Design design) {
        super(new Item.Properties().stacksTo(16));
        this.design = design;
    }

    @Override public InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;
        Player player = ctx.getPlayer();
        if (player == null) return InteractionResult.FAIL;
        BlockPos base = ctx.getClickedPos().above();
        Direction forward = ctx.getHorizontalDirection();
        Direction right = forward.getClockWise();
        List<Part> parts = plan(this.design);

        // Validate the entire footprint before touching the world; buildings never half-place.
        for (Part part : parts) {
            BlockPos pos = at(base, right, forward, part);
            if (level.isOutsideBuildHeight(pos) || !level.getWorldBorder().isWithinBounds(pos)
                    || !level.mayInteract(player, pos)) return InteractionResult.FAIL;
            BlockState current = level.getBlockState(pos);
            if (!current.isAir() && !current.canBeReplaced()) return InteractionResult.FAIL;
            if (part.y == 0 && level.getBlockState(pos.below()).isAir()) return InteractionResult.FAIL;
        }
        for (Part part : parts) level.setBlock(at(base, right, forward, part), part.state, Block.UPDATE_ALL);
        level.playSound(player, base, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 0.85F, 0.9F);
        if (!player.getAbilities().instabuild) ctx.getItemInHand().shrink(1);
        return InteractionResult.CONSUME;
    }

    private static BlockPos at(BlockPos base, Direction right, Direction forward, Part p) {
        return base.relative(right, p.x).relative(forward, p.z).above(p.y);
    }
    private static List<Part> plan(Design design) {
        List<Part> p = new ArrayList<>();
        switch (design) {
            case IMPERIAL_BASTION -> bastion(p);
            case MANUFACTORUM -> manufactorum(p);
            case ORK_FORT -> orkFort(p);
            case CHAOS_ALTAR -> chaos(p);
            case NECRON_OBELISK -> necron(p);
            case TAU_GENERATOR -> tau(p);
            case AELDARI_WAYSTONE -> aeldari(p);
            case TYRANID_NEST -> tyranid(p);
            case VOX_RELAY -> vox(p);
        }
        return p;
    }
    private static void put(List<Part> p,int x,int y,int z,Block b){p.add(new Part(x,y,z,b.defaultBlockState()));}
    private static void fill(List<Part> p,int x1,int x2,int y,int z1,int z2,Block b){
        for(int x=x1;x<=x2;x++)for(int z=z1;z<=z2;z++)put(p,x,y,z,b);
    }
    private static void col(List<Part> p,int x,int z,int y1,int y2,Block b){
        for(int y=y1;y<=y2;y++)put(p,x,y,z,b);
    }

    private static void bastion(List<Part> p) {
        fill(p,-4,4,0,-4,4,Blocks.POLISHED_ANDESITE);
        for(int y=1;y<=3;y++)for(int i=-4;i<=4;i++){
            if(i!=0||y==3)put(p,i,y,-4,i%2==0?Blocks.STONE_BRICKS:Blocks.POLISHED_ANDESITE);
            put(p,i,y,4,Blocks.STONE_BRICKS);put(p,-4,y,i,Blocks.STONE_BRICKS);put(p,4,y,i,Blocks.STONE_BRICKS);
        }
        for(int y=1;y<=2;y++){put(p,-1,y,-4,Blocks.IRON_BARS);put(p,1,y,-4,Blocks.IRON_BARS);}
        for(int i:new int[]{-2,2}){put(p,i,2,-4,Blocks.IRON_BARS);put(p,-4,2,i,Blocks.IRON_BARS);put(p,4,2,i,Blocks.IRON_BARS);}
        for(int x:new int[]{-4,4})for(int z:new int[]{-4,4}){
            col(p,x,z,1,5,Blocks.IRON_BLOCK);put(p,x,6,z,Blocks.STONE_BRICK_WALL);put(p,x,5,z,Blocks.LANTERN);
        }
        for(int i=-3;i<=3;i+=2){put(p,i,4,-4,Blocks.STONE_BRICK_WALL);put(p,i,4,4,Blocks.STONE_BRICK_WALL);put(p,-4,4,i,Blocks.STONE_BRICK_WALL);put(p,4,4,i,Blocks.STONE_BRICK_WALL);}
        put(p,0,1,0,ModBlocks.AQUILA_SHRINE);put(p,0,2,0,Blocks.GOLD_BLOCK);put(p,0,3,0,Blocks.SEA_LANTERN);
    }
    private static void manufactorum(List<Part> p) {
        fill(p,-4,4,0,-3,3,Blocks.SMOOTH_STONE);
        for(int y=1;y<=3;y++)for(int x=-4;x<=4;x++){
            put(p,x,y,-3,x==0&&y<=2?Blocks.AIR:Blocks.CUT_COPPER);put(p,x,y,3,Blocks.CUT_COPPER);
        }
        for(int y=1;y<=3;y++)for(int z=-2;z<=2;z++){put(p,-4,y,z,Blocks.POLISHED_ANDESITE);put(p,4,y,z,Blocks.POLISHED_ANDESITE);}
        fill(p,-4,4,4,-3,3,Blocks.COPPER_BLOCK);
        for(int x:new int[]{-3,3}){col(p,x,-2,1,6,Blocks.IRON_BLOCK);put(p,x,7,-2,Blocks.CAMPFIRE);}
        put(p,-2,1,-2,Blocks.BLAST_FURNACE);put(p,2,1,-2,Blocks.FURNACE);put(p,-2,1,2,Blocks.SMOKER);put(p,2,1,2,Blocks.BLAST_FURNACE);
        put(p,0,1,0,ModBlocks.MANUFACTORUM);put(p,0,2,0,Blocks.COPPER_BLOCK);put(p,0,3,0,Blocks.REDSTONE_LAMP);
    }
    private static void orkFort(List<Part> p) {
        fill(p,-4,4,0,-3,3,Blocks.COBBLESTONE);
        for(int y=1;y<=3;y++)for(int x=-4;x<=4;x++){
            if(x!=0||y==3)put(p,x,y,-3,x%2==0?Blocks.OAK_PLANKS:Blocks.COBBLESTONE);
            put(p,x,y,3,Blocks.COBBLESTONE);
        }
        for(int y=1;y<=3;y++)for(int z=-2;z<=2;z++){put(p,-4,y,z,Blocks.OAK_PLANKS);put(p,4,y,z,Blocks.COBBLESTONE);}
        for(int x:new int[]{-4,4}){col(p,x,-3,1,5,Blocks.DARK_OAK_LOG);col(p,x,3,1,5,Blocks.STRIPPED_DARK_OAK_LOG);}
        for(int x:new int[]{-3,-1,1,3}){put(p,x,4,-3,Blocks.IRON_BARS);put(p,x,4,3,Blocks.IRON_BARS);}
        put(p,0,1,0,ModBlocks.WAAAGH_BANNER);put(p,0,2,0,Blocks.GREEN_WOOL);put(p,0,3,0,Blocks.REDSTONE_LAMP);
        put(p,-2,1,2,Blocks.BARREL);put(p,2,1,2,Blocks.BARREL);
    }
    private static void chaos(List<Part> p) {
        fill(p,-3,3,0,-3,3,Blocks.POLISHED_BLACKSTONE_BRICKS);
        fill(p,-2,2,1,-2,2,Blocks.BLACKSTONE);fill(p,-1,1,2,-1,1,Blocks.CRYING_OBSIDIAN);
        put(p,0,3,0,ModBlocks.CHAOS_ALTAR);put(p,0,4,0,Blocks.REDSTONE_LAMP);
        for(int x:new int[]{-2,2})for(int z:new int[]{-2,2}){col(p,x,z,1,4,Blocks.NETHER_BRICK_FENCE);put(p,x,5,z,Blocks.SOUL_LANTERN);}
        for(int x:new int[]{-1,1}){put(p,x,2,-2,Blocks.CHAIN);put(p,x,2,2,Blocks.CHAIN);}
        for(int x:new int[]{-3,3})put(p,x,1,0,Blocks.MAGMA_BLOCK);
    }
    private static void necron(List<Part> p) {
        fill(p,-2,2,0,-2,2,Blocks.POLISHED_DEEPSLATE);fill(p,-1,1,1,-1,1,Blocks.DEEPSLATE_TILES);
        col(p,0,0,2,9,Blocks.POLISHED_BLACKSTONE);col(p,0,0,3,8,Blocks.LIME_STAINED_GLASS);
        for(int x:new int[]{-2,2})for(int z:new int[]{-2,2}){col(p,x,z,1,4,Blocks.POLISHED_BLACKSTONE_BRICKS);put(p,x,5,z,Blocks.SEA_LANTERN);}
        put(p,0,1,0,ModBlocks.NECRON_OBELISK);put(p,0,10,0,Blocks.END_ROD);
    }
    private static void tau(List<Part> p) {
        fill(p,-3,3,0,-3,3,Blocks.QUARTZ_BLOCK);
        for(int x:new int[]{-3,3})for(int z:new int[]{-3,3}){col(p,x,z,1,5,Blocks.LIGHT_BLUE_CONCRETE);put(p,x,6,z,Blocks.SEA_LANTERN);}
        for(int i=-2;i<=2;i++){put(p,i,3,-2,Blocks.LIGHT_BLUE_STAINED_GLASS);put(p,i,3,2,Blocks.LIGHT_BLUE_STAINED_GLASS);put(p,-2,3,i,Blocks.LIGHT_BLUE_STAINED_GLASS);put(p,2,3,i,Blocks.LIGHT_BLUE_STAINED_GLASS);}
        put(p,0,1,0,ModBlocks.TAU_SHIELD_PYLON);put(p,0,2,0,Blocks.SEA_LANTERN);put(p,0,3,0,Blocks.LIGHT_BLUE_STAINED_GLASS);
    }
    private static void aeldari(List<Part> p) {
        fill(p,-2,2,0,-2,2,Blocks.PURPUR_BLOCK);fill(p,-1,1,1,-1,1,Blocks.QUARTZ_BLOCK);
        col(p,0,0,2,6,Blocks.AMETHYST_BLOCK);col(p,0,0,3,5,Blocks.PURPUR_PILLAR);
        for(int x:new int[]{-2,2})for(int z:new int[]{-2,2}){col(p,x,z,1,4,Blocks.QUARTZ_PILLAR);put(p,x,5,z,Blocks.END_ROD);}
        put(p,0,1,0,ModBlocks.AELDARI_WAYSTONE);put(p,0,7,0,Blocks.AMETHYST_CLUSTER);
    }
    private static void tyranid(List<Part> p) {
        fill(p,-3,3,0,-3,3,Blocks.CRIMSON_NYLIUM);fill(p,-2,2,1,-2,2,Blocks.NETHER_WART_BLOCK);
        fill(p,-1,1,2,-1,1,Blocks.NETHER_WART_BLOCK);fill(p,-1,1,1,-1,1,Blocks.BONE_BLOCK);
        put(p,0,2,0,ModBlocks.TYRANID_BIOMASS_NODE);put(p,0,3,0,Blocks.SLIME_BLOCK);
        for(int x:new int[]{-2,2})for(int z:new int[]{-2,2}){col(p,x,z,1,3,Blocks.BONE_BLOCK);put(p,x,4,z,Blocks.POINTED_DRIPSTONE);}
        for(int x:new int[]{-1,1})put(p,x,1,-3,Blocks.MAGMA_BLOCK);
    }
    private static void vox(List<Part> p) {
        fill(p,-2,2,0,-2,2,Blocks.IRON_BLOCK);fill(p,-1,1,1,-1,1,Blocks.COPPER_BLOCK);
        put(p,0,1,0,ModBlocks.VOX_BEACON);col(p,0,0,2,7,Blocks.IRON_BARS);
        for(int x:new int[]{-1,1})for(int z:new int[]{-1,1}){col(p,x,z,1,4,Blocks.COPPER_BLOCK);put(p,x,5,z,Blocks.REDSTONE_LAMP);}
        put(p,0,8,0,Blocks.LIGHTNING_ROD);put(p,0,7,0,Blocks.SEA_LANTERN);
    }
    private StructurePlacerItem(){this(Design.VOX_RELAY);}
}
