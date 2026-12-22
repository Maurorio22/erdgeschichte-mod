package com.erdgeschichte.portal;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.Optional;

/** Sucht in der Zieldimension ein vorhandenes Portal oder baut ein neues. */
public final class KarbonPortalForcer {
    private static final int SEARCH_RADIUS = 16;

    private KarbonPortalForcer() {}

    public static Optional<BlockPos> findPortal(ServerLevel level, BlockPos center) {
        int surface = level.getHeight(Heightmap.Types.MOTION_BLOCKING, center.getX(), center.getZ());
        int minY = Math.max(level.getMinBuildHeight(), surface - 24);
        int maxY = Math.min(level.getMaxBuildHeight() - 1, surface + 24);
        BlockPos.MutableBlockPos m = new BlockPos.MutableBlockPos();
        BlockPos best = null;
        double bestDist = Double.MAX_VALUE;
        for (int dx = -SEARCH_RADIUS; dx <= SEARCH_RADIUS; dx++) {
            for (int dz = -SEARCH_RADIUS; dz <= SEARCH_RADIUS; dz++) {
                for (int y = minY; y <= maxY; y++) {
                    m.set(center.getX() + dx, y, center.getZ() + dz);
                    if (!level.getBlockState(m).is(ModBlocks.KARBON_PORTAL)) continue;
                    if (level.getBlockState(m.below()).is(ModBlocks.KARBON_PORTAL)) continue; // nur die unterste Lage
                    double d = m.distSqr(center);
                    if (d < bestDist) {
                        bestDist = d;
                        best = m.immutable();
                    }
                }
            }
        }
        return Optional.ofNullable(best);
    }

    /** Baut ein Portal (Rahmen 4x5, innen 2x3) mit kleiner Plattform und gibt die untere Portalposition zurück. */
    public static BlockPos createPortal(ServerLevel level, BlockPos center, Direction.Axis axis) {
        int y0 = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, center.getX(), center.getZ());
        y0 = Math.max(y0, level.getMinBuildHeight() + 8);
        y0 = Math.min(y0, level.getMaxBuildHeight() - 10);
        BlockPos base = new BlockPos(center.getX(), y0, center.getZ());

        Direction along = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
        Direction across = axis == Direction.Axis.X ? Direction.SOUTH : Direction.EAST;
        BlockState frame = Blocks.COAL_BLOCK.defaultBlockState();
        BlockState portal = ModBlocks.KARBON_PORTAL.defaultBlockState().setValue(KarbonPortalBlock.AXIS, axis);
        BlockState platform = ModBlocks.CARBONIFEROUS_SANDSTONE.defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();

        for (int a = -2; a <= 3; a++) {
            for (int c = -1; c <= 1; c++) {
                for (int h = -1; h <= 4; h++) {
                    BlockPos pos = base.relative(along, a).relative(across, c).above(h);
                    BlockState state;
                    if (h == -1) {
                        state = (c == 0 && a >= -1 && a <= 2) ? frame : platform;
                    } else if (c == 0 && a >= -1 && a <= 2 && (h == 3 || a == -1 || a == 2)) {
                        state = frame;
                    } else if (c == 0 && a >= 0 && a <= 1 && h <= 2) {
                        state = portal;
                    } else {
                        state = air;
                    }
                    level.setBlock(pos, state, state == portal ? (Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE) : Block.UPDATE_ALL);
                }
            }
        }
        return base;
    }
}
