package dev.imperium.block;
import dev.imperium.registry.ModEntities;import net.minecraft.core.BlockPos;import net.minecraft.server.level.ServerLevel;import net.minecraft.util.RandomSource;import net.minecraft.world.entity.LivingEntity;import net.minecraft.world.entity.player.Player;import net.minecraft.world.level.Level;import net.minecraft.world.level.block.Block;import net.minecraft.world.level.block.SoundType;import net.minecraft.world.level.block.state.BlockBehaviour;import net.minecraft.world.level.block.state.BlockState;import net.minecraft.world.phys.AABB;
public final class WarhammerStructureBlock extends Block{
 public enum Aura{NONE,IMPERIAL,ORKS,CHAOS,NECRONS,TAU,AELDARI,TYRANIDS} private final Aura aura;
 public WarhammerStructureBlock(float h,float r,SoundType s,Aura a,int light){super(BlockBehaviour.Properties.of().strength(h,r).sound(s).lightLevel(st->light).requiresCorrectToolForDrops());aura=a;}
 @Override public void onPlace(BlockState st,Level l,BlockPos p,BlockState old,boolean moved){super.onPlace(st,l,p,old,moved);if(aura!=Aura.NONE&&l instanceof ServerLevel server&&!old.is(st.getBlock()))server.scheduleTick(p,this,40);}
 @Override public void tick(BlockState st,ServerLevel l,BlockPos p,RandomSource random){if(aura==Aura.NONE)return;AABB area=new AABB(p).inflate(6);for(LivingEntity e:l.getEntitiesOfClass(LivingEntity.class,area,x->x.isAlive()&&matches(x)))if(e.getHealth()<e.getMaxHealth())e.heal(1);l.scheduleTick(p,this,40);}
 private boolean matches(LivingEntity e){return switch(aura){
 case IMPERIAL->e instanceof Player||is(e,ModEntities.GUARDSMAN)||is(e,ModEntities.ASTARTES_INTERCESSOR)||is(e,ModEntities.BATTLE_SISTER)||is(e,ModEntities.CUSTODIAN_GUARD);
 case ORKS->is(e,ModEntities.ORK_BOY)||is(e,ModEntities.ORK_NOB)||is(e,ModEntities.GRETCHIN);
 case CHAOS->is(e,ModEntities.CHAOS_MARINE)||is(e,ModEntities.CHAOS_CULTIST);
 case NECRONS->is(e,ModEntities.NECRON_WARRIOR)||is(e,ModEntities.NECRON_IMMORTAL);
 case TAU->is(e,ModEntities.TAU_FIRE_WARRIOR)||is(e,ModEntities.TAU_CRISIS_SUIT);
 case AELDARI->is(e,ModEntities.AELDARI_GUARDIAN)||is(e,ModEntities.DRUKHARI_WARRIOR);
 case TYRANIDS->is(e,ModEntities.HORMAGAUNT)||is(e,ModEntities.TYRANID_WARRIOR)||is(e,ModEntities.GENESTEALER)||is(e,ModEntities.TERMAGANT);
 case NONE->false;};}
 private static boolean is(LivingEntity e,net.minecraft.world.entity.EntityType<?> t){return e.getType()==t;}
}