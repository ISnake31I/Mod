package dev.imperium.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class ImperialProjectile extends ThrowableItemProjectile {
    private float impactDamage = 8.0F;
    private double gravity = 0.002D;
    private boolean lasBolt;

    public ImperialProjectile(EntityType<? extends ImperialProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public ImperialProjectile(EntityType<? extends ImperialProjectile> entityType, LivingEntity shooter,
                              Level level, Item visualItem, float damage, double speed,
                              double gravity, boolean lasBolt, float spread) {
        super(entityType, shooter, level);
        this.impactDamage = damage;
        this.gravity = gravity;
        this.lasBolt = lasBolt;
        this.setItem(new ItemStack(visualItem));
        this.setPos(shooter.getX(), shooter.getEyeY() - 0.12D, shooter.getZ());
        this.shootFromRotation(shooter, shooter.getXRot(), shooter.getYRot(), 0.0F, (float) speed, spread);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.IRON_NUGGET;
    }

    @Override
    protected double getDefaultGravity() {
        return this.gravity;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level() instanceof ServerLevel serverLevel && this.isAlive()) {
            if (this.lasBolt) {
                serverLevel.sendParticles(ParticleTypes.END_ROD,
                        this.getX(), this.getY(), this.getZ(), 1, 0.006D, 0.006D, 0.006D, 0.0D);
            } else {
                serverLevel.sendParticles(ParticleTypes.SMOKE,
                        this.getX(), this.getY(), this.getZ(), 1, 0.008D, 0.008D, 0.008D, 0.0D);
                if (this.tickCount % 2 == 0) {
                    serverLevel.sendParticles(ParticleTypes.CRIT,
                            this.getX(), this.getY(), this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
                }
            }
        }
        if (this.tickCount > 100) this.discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide && result.getEntity() instanceof LivingEntity target) {
            target.hurt(this.damageSources().thrown(this, this.getOwner()), this.impactDamage);
            if (this.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.CRIT,
                        result.getLocation().x, result.getLocation().y, result.getLocation().z,
                        this.lasBolt ? 5 : 10, 0.12D, 0.12D, 0.12D, 0.04D);
                if (!this.lasBolt) {
                    serverLevel.sendParticles(ParticleTypes.SMOKE,
                            result.getLocation().x, result.getLocation().y, result.getLocation().z,
                            4, 0.08D, 0.08D, 0.08D, 0.015D);
                }
            }
            this.level().playSound(null, this.blockPosition(),
                    this.lasBolt ? SoundEvents.BEACON_DEACTIVATE : SoundEvents.FIRECHARGE_USE,
                    SoundSource.NEUTRAL, 0.45F, this.lasBolt ? 1.7F : 1.2F);
        }
        this.discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!this.level().isClientSide && this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(this.lasBolt ? ParticleTypes.END_ROD : ParticleTypes.CRIT,
                    result.getLocation().x, result.getLocation().y, result.getLocation().z,
                    this.lasBolt ? 6 : 12, 0.12D, 0.12D, 0.12D, 0.025D);
            if (!this.lasBolt) {
                serverLevel.sendParticles(ParticleTypes.SMOKE,
                        result.getLocation().x, result.getLocation().y, result.getLocation().z,
                        5, 0.10D, 0.10D, 0.10D, 0.02D);
            }
            this.level().playSound(null, result.getBlockPos(),
                    this.lasBolt ? SoundEvents.AMETHYST_BLOCK_CHIME : SoundEvents.FIRECHARGE_USE,
                    SoundSource.BLOCKS, 0.35F, this.lasBolt ? 1.9F : 1.3F);
        }
        this.discard();
    }
}
