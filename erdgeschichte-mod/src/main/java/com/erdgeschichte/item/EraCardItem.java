package com.erdgeschichte.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * Inventarkarte eines Erdzeitalters: Der Tooltip zeigt Zeitspanne und Kurzbeschreibung,
 * ein Rechtsklick schreibt alle Eckdaten in den Chat.
 */
public class EraCardItem extends Item {
    private static final int LINES = 6;
    private final String era;

    public EraCardItem(String era, Properties properties) {
        super(properties);
        this.era = era;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("card.erdgeschichte." + era + ".line1").withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.translatable("card.erdgeschichte." + era + ".line2").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("card.erdgeschichte.hint").withStyle(ChatFormatting.DARK_GRAY));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.sendSystemMessage(Component.translatable("card.erdgeschichte." + era + ".title").withStyle(ChatFormatting.BOLD, ChatFormatting.GOLD));
            for (int i = 1; i <= LINES; i++) {
                player.sendSystemMessage(Component.translatable("card.erdgeschichte." + era + ".line" + i));
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
