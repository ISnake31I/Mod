package dev.imperium.entity;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.sounds.SoundEvents;

public class OrkBoy extends Monster {
    private int waaaghCooldown;
    private int waaaghTicks;

    public OrkBoy(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
        this.xpReward = 8;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.22D, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.9D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.waaaghCooldown > 0) this.waaaghCooldown--;
        if (this.waaaghTicks > 0) {
            this.waaaghTicks--;
            this.setSprinting(true);
            if (this.waaaghTicks == 0) {
                this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(6.0D);
            }
        }

        if (this.waaaghCooldown == 0 && this.waaaghTicks == 0
                && this.getTarget() != null
                && this.distanceToSqr(this.getTarget()) < 36.0D) {
            this.waaaghTicks = 100;
            this.waaaghCooldown = 900;
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(9.0D);
            this.playSound(SoundEvents.RAVAGER_ROAR, 1.25F, 0.72F);
            this.setSprinting(true);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        // Ork Boyz have a 5+ armour save: one successful save in three.
        if (!this.level().isClientSide
                && !source.is(DamageTypeTags.BYPASSES_ARMOR)
                && this.getRandom().nextInt(6) < 2) {
            return false;
        }
        return super.hurt(source, amount);
    }
}
