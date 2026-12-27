package dev.imperium.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class ChainswordItem extends SwordItem {
    public ChainswordItem() {
        super(Tiers.NETHERITE, new Item.Properties().durability(2600)
                .attributes(SwordItem.createAttributes(Tiers.NETHERITE, 8, -2.35F)));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) return InteractionResultHolder.fail(stack);
        level.playSound(null, player.blockPosition(), SoundEvents.RAVAGER_ROAR,
                SoundSource.PLAYERS, 0.45F, 1.35F);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.SPEAR;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (!(entity instanceof Player player) || level.isClientSide) return;
        int heldTicks = this.getUseDuration(stack, entity) - timeLeft;
        if (heldTicks < 8) return;

        player.getCooldowns().addCooldown(this, 24);
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.CRIT,
                    player.getX(), player.getEyeY() - 0.25D, player.getZ(),
                    10, 0.28D, 0.22D, 0.28D, 0.04D);
        }
        level.playSound(null, player.blockPosition(), SoundEvents.RAVAGER_ATTACK,
                SoundSource.PLAYERS, 0.8F, 0.85F);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);
        if (!target.level().isClientSide) {
            target.level().playSound(null, target.blockPosition(), SoundEvents.RAVAGER_ATTACK,
                    SoundSource.NEUTRAL, 0.55F, 1.25F);
            if (target.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.CRIT,
                        target.getX(), target.getY() + target.getBbHeight() * 0.55D, target.getZ(),
                        6, 0.22D, 0.25D, 0.22D, 0.03D);
            }
        }
        return result;
    }
}
