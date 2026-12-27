package dev.imperium.item;

import dev.imperium.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.projectile.ProjectileUtil;

public class ImperialGunItem extends Item {
    private final Item ammunition;
    private final Item projectileItem;
    private final float damage;
    private final int cooldownTicks;
    private final double range;
    private final double projectileSpeed;
    private final double gravity;
    private final float pitch;
    private final boolean lasWeapon;
    private final boolean rapidFire;

    public ImperialGunItem(Item ammunition, Item projectileItem, float damage, int cooldownTicks,
                           double range, double projectileSpeed, double gravity,
                           float pitch, boolean lasWeapon, boolean rapidFire) {
        super(new Item.Properties().stacksTo(1).durability(2400));
        this.ammunition = ammunition;
        this.projectileItem = projectileItem;
        this.damage = damage;
        this.cooldownTicks = cooldownTicks;
        this.range = range;
        this.projectileSpeed = projectileSpeed;
        this.gravity = gravity;
        this.pitch = pitch;
        this.lasWeapon = lasWeapon;
        this.rapidFire = rapidFire;
    }

    /**
     * A single right-click fires immediately. This avoids relying on the
     * charge/release path, which could leave players aiming without firing.
     */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack weapon = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(weapon);
        }

        if (!player.getAbilities().instabuild && countAmmo(player) < 1) {
            if (level.isClientSide) {
                player.displayClientMessage(
                        net.minecraft.network.chat.Component.translatable("message.imperium.no_ammo"), true);
            }
            return InteractionResultHolder.fail(weapon);
        }

        if (level.isClientSide) {
            return InteractionResultHolder.sidedSuccess(weapon, true);
        }

        double targetDistance = getTargetDistance(level, player);
        boolean rapidBurst = this.rapidFire && targetDistance > 0.0D
                && targetDistance <= this.range * 0.5D && countAmmo(player) >= 2;

        if (!player.getAbilities().instabuild) {
            ItemStack firstRound = findAmmo(player);
            if (firstRound.isEmpty()) {
                return InteractionResultHolder.fail(weapon);
            }
            firstRound.shrink(1);
            if (rapidBurst) {
                ItemStack secondRound = findAmmo(player);
                if (secondRound.isEmpty()) {
                    rapidBurst = false;
                } else {
                    secondRound.shrink(1);
                }
            }
        }

        fire(level, player, 0.0F);
        if (rapidBurst) {
            fire(level, player, player.getRandom().nextBoolean() ? 1.15F : -1.15F);
        }

        player.getCooldowns().addCooldown(this, this.cooldownTicks);
        weapon.hurtAndBreak(1, player, hand == InteractionHand.MAIN_HAND
                ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
        player.swing(hand, true);
        return InteractionResultHolder.sidedSuccess(weapon, false);
    }

    private int countAmmo(Player player) {
        int count = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.is(this.ammunition)) count += stack.getCount();
        }
        if (player.getOffhandItem().is(this.ammunition)) {
            count += player.getOffhandItem().getCount();
        }
        return count;
    }

    private ItemStack findAmmo(Player player) {
        for (ItemStack stack : player.getInventory().items) {
            if (stack.is(this.ammunition) && !stack.isEmpty()) return stack;
        }
        ItemStack offhand = player.getOffhandItem();
        return offhand.is(this.ammunition) && !offhand.isEmpty() ? offhand : ItemStack.EMPTY;
    }

    private double getTargetDistance(Level level, Player player) {
        Vec3 start = player.getEyePosition();
        Vec3 end = start.add(player.getLookAngle().scale(this.range));
        AABB searchBox = player.getBoundingBox().expandTowards(end.subtract(start)).inflate(1.0D);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(
                level, player, start, end, searchBox,
                target -> target != player && target instanceof LivingEntity && target.isPickable()
        );
        return hit == null ? 0.0D : start.distanceTo(hit.getLocation());
    }

    private void fire(Level level, Player player, float yawSpread) {
        ImperialProjectile projectile = new ImperialProjectile(
                ModEntities.IMPERIAL_PROJECTILE, player, level,
                this.projectileItem, this.damage, this.projectileSpeed,
                this.gravity, this.lasWeapon, this.lasWeapon ? 0.1F : 0.65F
        );
        if (yawSpread != 0.0F) {
            projectile.shootFromRotation(player, player.getXRot(),
                    player.getYRot() + yawSpread, 0.0F, (float) this.projectileSpeed, 0.65F);
        }
        level.addFreshEntity(projectile);

        Vec3 muzzle = player.getEyePosition().add(player.getLookAngle().scale(0.55D));
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(this.lasWeapon ? ParticleTypes.END_ROD : ParticleTypes.FLAME,
                    muzzle.x, muzzle.y, muzzle.z, this.lasWeapon ? 4 : 7,
                    0.05D, 0.05D, 0.05D, 0.025D);
        }
        level.playSound(null, player.blockPosition(),
                this.lasWeapon ? SoundEvents.BEACON_ACTIVATE : SoundEvents.CROSSBOW_SHOOT,
                SoundSource.PLAYERS, this.lasWeapon ? 0.25F : 0.7F,
                this.pitch + (player.getRandom().nextFloat() - 0.5F) * 0.08F);
    }
}
