package dev.imperium.entity;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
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

public class Hormagaunt extends Monster {
    private int leapCooldown;

    public Hormagaunt(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
        this.xpReward = 4;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.45D, true));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.15D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.leapCooldown > 0) this.leapCooldown--;
        if (this.leapCooldown == 0 && this.onGround() && this.getTarget() != null) {
            double distance = this.distanceToSqr(this.getTarget());
            if (distance > 8.0D && distance < 81.0D) {
                double dx = this.getTarget().getX() - this.getX();
                double dz = this.getTarget().getZ() - this.getZ();
                double length = Math.max(0.001D, Math.sqrt(dx * dx + dz * dz));
                this.setDeltaMovement(dx / length * 0.78D, 0.48D, dz / length * 0.78D);
                this.hasImpulse = true;
                this.leapCooldown = 48;
            }
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        // Chitinous carapace: a 5+ save, weaker than powered armour.
        if (!this.level().isClientSide
                && !source.is(DamageTypeTags.BYPASSES_ARMOR)
                && this.getRandom().nextInt(6) < 2) {
            return false;
        }
        return super.hurt(source, amount);
    }
}
