package dev.imperium.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.projectile.ProjectileUtil;

public class ImperialGunItem extends Item {
    private final Item ammunition;
    private final float damage;
    private final int cooldownTicks;
    private final double range;
    private final float pitch;

    public ImperialGunItem(Item ammunition, float damage, int cooldownTicks, double range, float pitch) {
        super(new Item.Properties().stacksTo(1).durability(900));
        this.ammunition = ammunition;
        this.damage = damage;
        this.cooldownTicks = cooldownTicks;
        this.range = range;
        this.pitch = pitch;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack weapon = player.getItemInHand(hand);
        ItemStack ammoStack = findAmmo(player);

        if (!player.getAbilities().instabuild && ammoStack.isEmpty()) {
            if (level.isClientSide) {
                player.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.imperium.no_ammo"), true);
            }
            return InteractionResultHolder.fail(weapon);
        }

        player.getCooldowns().addCooldown(this, cooldownTicks);
        if (!level.isClientSide) {
            if (!player.getAbilities().instabuild) ammoStack.shrink(1);
            fire(level, player);
            weapon.hurtAndBreak(1, player, hand == InteractionHand.MAIN_HAND
                    ? net.minecraft.world.entity.EquipmentSlot.MAINHAND
                    : net.minecraft.world.entity.EquipmentSlot.OFFHAND);
        }
        return InteractionResultHolder.sidedSuccess(weapon, level.isClientSide);
    }

    private ItemStack findAmmo(Player player) {
        for (ItemStack stack : player.getInventory().items) {
            if (stack.is(ammunition)) return stack;
        }
        return ItemStack.EMPTY;
    }

    private void fire(Level level, Player player) {
        Vec3 start = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        Vec3 end = start.add(look.scale(range));

        HitResult blockHit = level.clip(new ClipContext(
                start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if (blockHit.getType() != HitResult.Type.MISS) end = blockHit.getLocation();

        AABB searchBox = player.getBoundingBox().expandTowards(end.subtract(start)).inflate(1.0D);
        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                level, player, start, end, searchBox,
                entity -> entity != player && entity instanceof LivingEntity && entity.isPickable()
        );

        Vec3 impact = end;
        if (entityHit != null && entityHit.getEntity() instanceof LivingEntity target) {
            impact = entityHit.getLocation();
            target.hurt(level.damageSources().playerAttack(player), damage);
        }

        level.playSound(null, player.blockPosition(), SoundEvents.CROSSBOW_SHOOT,
                SoundSource.PLAYERS, 0.45F, pitch);

        if (level instanceof ServerLevel serverLevel) {
            Vec3 beam = impact.subtract(start);
            double distance = beam.length();
            Vec3 direction = distance > 0.0D ? beam.scale(1.0D / distance) : look;
            int points = Math.max(2, (int) (distance * 1.5D));
            for (int i = 1; i <= points; i++) {
                Vec3 point = start.add(direction.scale(distance * i / points));
                serverLevel.sendParticles(ParticleTypes.END_ROD,
                        point.x, point.y, point.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
        }
    }
}
