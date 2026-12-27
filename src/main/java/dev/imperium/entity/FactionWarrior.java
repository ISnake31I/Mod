package dev.imperium.entity;

import dev.imperium.registry.ModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class FactionWarrior extends Monster {
    private int leapCooldown;
    private int repairCooldown;

    public FactionWarrior(EntityType<? extends FactionWarrior> entityType, Level level) {
        super(entityType, level);
        this.xpReward = 7;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.12D, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.88D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 14.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.getType() == ModEntities.NECRON_WARRIOR) {
            if (this.repairCooldown > 0) this.repairCooldown--;
            if (this.repairCooldown == 0) {
                this.repairCooldown = 100;
                if (this.getHealth() < this.getMaxHealth()) this.heal(1.0F);
            }
        }

        boolean fastAssault = this.getType() == ModEntities.TYRANID_WARRIOR
                || this.getType() == ModEntities.GENESTEALER;
        if (fastAssault) {
            if (this.leapCooldown > 0) this.leapCooldown--;
            if (this.leapCooldown == 0 && this.onGround() && this.getTarget() != null) {
                double distance = this.distanceToSqr(this.getTarget());
                if (distance > 7.0D && distance < 64.0D) {
                    double dx = this.getTarget().getX() - this.getX();
                    double dz = this.getTarget().getZ() - this.getZ();
                    double length = Math.max(0.001D, Math.sqrt(dx * dx + dz * dz));
                    double impulse = this.getType() == ModEntities.GENESTEALER ? 0.72D : 0.58D;
                    this.setDeltaMovement(dx / length * impulse, 0.38D, dz / length * impulse);
                    this.hasImpulse = true;
                    this.leapCooldown = this.getType() == ModEntities.GENESTEALER ? 36 : 58;
                }
            }
        }

        if (this.getType() == ModEntities.AELDARI_GUARDIAN && this.getTarget() != null
                && this.distanceToSqr(this.getTarget()) < 16.0D) {
            this.setSprinting(true);
        }
    }

    @Override
    public boolean hurt(net.minecraft.world.damagesource.DamageSource source, float amount) {
        if (this.getType() == ModEntities.NECRON_WARRIOR && !this.level().isClientSide
                && this.getRandom().nextInt(10) == 0) {
            return false;
        }
        return super.hurt(source, amount);
    }
}
