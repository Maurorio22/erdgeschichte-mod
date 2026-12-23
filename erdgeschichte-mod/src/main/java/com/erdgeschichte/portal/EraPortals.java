package com.erdgeschichte.portal;

import com.erdgeschichte.ModBlocks;
import com.erdgeschichte.ModDimensions;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

/** Alle Zeitreise-Portale der Mod. Rechtsklick mit einer Uhr auf den Rahmen entzündet sie. */
public final class EraPortals {
    /** Karbon: Rahmen aus Kohleblöcken (auch Steinkohle). */
    public static final EraPortal KARBON = new EraPortal(ModDimensions.KARBON,
            s -> s.is(Blocks.COAL_BLOCK) || s.is(ModBlocks.HARD_COAL),
            () -> ModBlocks.KARBON_PORTAL,
            () -> Blocks.COAL_BLOCK.defaultBlockState(),
            () -> ModBlocks.CARBONIFEROUS_SANDSTONE.defaultBlockState());

    /** Perm: Rahmen aus Steinsalz-Blöcken. */
    public static final EraPortal PERM = new EraPortal(ModDimensions.PERM,
            s -> s.is(ModBlocks.ROCK_SALT),
            () -> ModBlocks.PERM_PORTAL,
            () -> ModBlocks.ROCK_SALT.defaultBlockState(),
            () -> Blocks.RED_SANDSTONE.defaultBlockState());

    public static final List<EraPortal> ALL = List.of(KARBON, PERM);

    private EraPortals() {}

    public static void register() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player.isSpectator() || !player.getItemInHand(hand).is(Items.CLOCK)) return InteractionResult.PASS;
            BlockPos pos = hit.getBlockPos();
            BlockState clicked = level.getBlockState(pos);
            for (EraPortal portal : ALL) {
                if (!portal.isFrame(clicked)) continue;
                if (level.dimension() != Level.OVERWORLD && level.dimension() != portal.dimension()) continue;
                if (level.isClientSide) {
                    if (EraPortalShape.canLight(level, pos, portal)) return InteractionResult.SUCCESS;
                    continue;
                }
                if (EraPortalShape.tryLight(level, pos, portal)) {
                    level.playSound(null, pos, SoundEvents.PORTAL_TRIGGER, SoundSource.BLOCKS, 0.7f, 1.2f);
                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        });
    }
}
