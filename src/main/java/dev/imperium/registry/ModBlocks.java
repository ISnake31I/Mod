package dev.imperium.registry;
import dev.imperium.Imperium;import dev.imperium.block.WarhammerStructureBlock;import net.minecraft.core.Registry;import net.minecraft.core.registries.BuiltInRegistries;import net.minecraft.world.item.BlockItem;import net.minecraft.world.item.Item;import net.minecraft.world.level.block.Block;import net.minecraft.world.level.block.SoundType;import net.minecraft.world.level.block.state.BlockBehaviour;
public final class ModBlocks{
 public static final Block VOX_BEACON=Registry.register(BuiltInRegistries.BLOCK,Imperium.id("vox_beacon"),new Block(BlockBehaviour.Properties.of().strength(3.5F,6F).sound(SoundType.METAL).lightLevel(s->9).requiresCorrectToolForDrops()));
 public static final Item VOX_BEACON_ITEM=Registry.register(BuiltInRegistries.ITEM,Imperium.id("vox_beacon"),new BlockItem(VOX_BEACON,new Item.Properties()));
 public static final Block PLASTEEL_PANEL=make("plasteel_panel",5F,12F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,0);
 public static final Block IMPERIAL_BASTION=make("imperial_bastion",8F,24F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,0);
 public static final Block AQUILA_SHRINE=make("aquila_shrine",4F,8F,SoundType.STONE,WarhammerStructureBlock.Aura.IMPERIAL,5);
 public static final Block MANUFACTORUM=make("manufactorum",6F,16F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,4);
 public static final Block ORK_SCRAP_WALL=make("ork_scrap_wall",3F,7F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,0);
 public static final Block WAAAGH_BANNER=make("waaagh_banner",2F,3F,SoundType.WOOD,WarhammerStructureBlock.Aura.ORKS,7);
 public static final Block CHAOS_ALTAR=make("chaos_altar",5F,10F,SoundType.STONE,WarhammerStructureBlock.Aura.CHAOS,8);
 public static final Block NECRON_OBELISK=make("necron_obelisk",7F,20F,SoundType.METAL,WarhammerStructureBlock.Aura.NECRONS,11);
 public static final Block TAU_SHIELD_PYLON=make("tau_shield_pylon",5F,12F,SoundType.METAL,WarhammerStructureBlock.Aura.TAU,9);
 public static final Block AELDARI_WAYSTONE=make("aeldari_waystone",4F,9F,SoundType.STONE,WarhammerStructureBlock.Aura.AELDARI,12);
 public static final Block TYRANID_BIOMASS_NODE=make("tyranid_biomass_node",3F,6F,SoundType.SLIME_BLOCK,WarhammerStructureBlock.Aura.TYRANIDS,3);
 public static final Block RHINO_HULL=make("rhino_hull",9F,30F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,0);
 public static final Block LEMAN_RUSS_HULL=make("leman_russ_hull",10F,35F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,0);
 public static final Block ORK_TRUKK_HULL=make("ork_trukk_hull",6F,18F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,0);
 public static final Block DREADNOUGHT_HULL=make("dreadnought_hull",10F,35F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,2);
 public static final Block TITAN_HULL=make("titan_hull",15F,60F,SoundType.METAL,WarhammerStructureBlock.Aura.NONE,2);
 private static Block make(String id,float h,float r,SoundType s,WarhammerStructureBlock.Aura a,int light){Block b=Registry.register(BuiltInRegistries.BLOCK,Imperium.id(id),new WarhammerStructureBlock(h,r,s,a,light));Registry.register(BuiltInRegistries.ITEM,Imperium.id(id),new BlockItem(b,new Item.Properties()));return b;}
 public static void initialize(){} private ModBlocks(){}
}