package com.erdgeschichte.portal;

import com.erdgeschichte.ModDimensions;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Rechtsklick mit einer Uhr auf den Kohleblock-Rahmen entzündet das Portal. */
public final class KarbonPortals {
    private KarbonPortals() {}

    public static void register() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player.isSpectator() || !player.getItemInHand(hand).is(Items.CLOCK)) return InteractionResult.PASS;
            if (level.dimension() != Level.OVERWORLD && level.dimension() != ModDimensions.KARBON) return InteractionResult.PASS;
            BlockPos pos = hit.getBlockPos();
            if (!KarbonPortalShape.isFrame(level.getBlockState(pos))) return InteractionResult.PASS;

            if (level.isClientSide) {
                return KarbonPortalShape.canLight(level, pos) ? InteractionResult.SUCCESS : InteractionResult.PASS;
            }
            if (!KarbonPortalShape.tryLight(level, pos)) return InteractionResult.PASS;
            level.playSound(null, pos, SoundEvents.PORTAL_TRIGGER, SoundSource.BLOCKS, 0.7f, 1.2f);
            return InteractionResult.SUCCESS;
        });
    }
}
