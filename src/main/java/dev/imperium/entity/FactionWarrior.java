package dev.imperium.entity;
import dev.imperium.registry.ModEntities;import net.minecraft.world.entity.EntityType;import net.minecraft.world.entity.ai.attributes.Attributes;import net.minecraft.world.entity.ai.goal.*;import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;import net.minecraft.world.entity.monster.Monster;import net.minecraft.world.entity.player.Player;import net.minecraft.world.level.Level;
public class FactionWarrior extends Monster{
 private int leapCooldown,repairCooldown,surgeCooldown,surgeTicks;
 public FactionWarrior(EntityType<? extends FactionWarrior> t,Level l){super(t,l);xpReward=7;}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(2,new MeleeAttackGoal(this,1.12D,true));goalSelector.addGoal(5,new WaterAvoidingRandomStrollGoal(this,.88D));goalSelector.addGoal(6,new LookAtPlayerGoal(this,Player.class,14));goalSelector.addGoal(7,new RandomLookAroundGoal(this));targetSelector.addGoal(1,new HurtByTargetGoal(this));targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,Player.class,true));}
 @Override public void tick(){super.tick();if(level().isClientSide)return;
  if(getType()==ModEntities.NECRON_WARRIOR||getType()==ModEntities.NECRON_IMMORTAL){if(repairCooldown>0)repairCooldown--;if(repairCooldown==0){repairCooldown=100;if(getHealth()<getMaxHealth())heal(1);}}
  boolean leap=getType()==ModEntities.TYRANID_WARRIOR||getType()==ModEntities.GENESTEALER||getType()==ModEntities.TERMAGANT||getType()==ModEntities.DRUKHARI_WARRIOR;
  if(leap){if(leapCooldown>0)leapCooldown--;if(leapCooldown==0&&onGround()&&getTarget()!=null){double d=distanceToSqr(getTarget());if(d>7&&d<64){double dx=getTarget().getX()-getX(),dz=getTarget().getZ()-getZ(),len=Math.max(.001,Math.sqrt(dx*dx+dz*dz));double impulse=getType()==ModEntities.GENESTEALER?.72:.58;setDeltaMovement(dx/len*impulse,.38,dz/len*impulse);hasImpulse=true;leapCooldown=getType()==ModEntities.GENESTEALER?36:58;}}}
  if((getType()==ModEntities.AELDARI_GUARDIAN||getType()==ModEntities.DRUKHARI_WARRIOR)&&getTarget()!=null&&distanceToSqr(getTarget())<25)setSprinting(true);
  if(getType()==ModEntities.ORK_NOB){if(surgeCooldown>0)surgeCooldown--;if(surgeTicks>0){surgeTicks--;setSprinting(true);}if(surgeCooldown==0&&surgeTicks==0&&getTarget()!=null&&distanceToSqr(getTarget())<49){surgeTicks=80;surgeCooldown=700;playSound(net.minecraft.sounds.SoundEvents.RAVAGER_ROAR,1.1F,.82F);}}
 }
 @Override public boolean hurt(net.minecraft.world.damagesource.DamageSource s,float a){if((getType()==ModEntities.NECRON_WARRIOR||getType()==ModEntities.NECRON_IMMORTAL)&&!level().isClientSide&&getRandom().nextInt(10)==0)return false;return super.hurt(s,a);}
}