package dev.imperium.item;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class AstartesExoskeletonItem extends ArmorItem {
    public AstartesExoskeletonItem() {
        super(Holder.direct(PowerArmor.MATERIAL), Type.CHESTPLATE,
                new Item.Properties().durability(3600));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!PowerArmor.otherArmorSlotsEmpty(player) && !PowerArmor.isEquipped(player)) {
            if (level.isClientSide) {
                player.displayClientMessage(
                        Component.translatable("message.imperium.remove_other_armor"), true);
            }
            return InteractionResultHolder.fail(stack);
        }
        return super.use(level, player, hand);
    }
}
