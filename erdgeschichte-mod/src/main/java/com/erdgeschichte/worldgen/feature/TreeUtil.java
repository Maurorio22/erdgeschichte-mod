package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;

final class TreeUtil {
    /** Die 8 Himmelsrichtungen als (dx, dz). */
    static final int[][] DIRS8 = {{1, 0}, {1, 1}, {0, 1}, {-1, 1}, {-1, 0}, {-1, -1}, {0, -1}, {1, -1}};

    private TreeUtil() {}

    static boolean canGrowOn(LevelAccessor level, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        return s.is(BlockTags.DIRT) || s.is(BlockTags.SAND) || s.is(Blocks.CLAY) || s.is(ModBlocks.PEAT);
    }

    /** Platz für Stämme: Luft, Pflanzen, Wasser, Blätter. */
    static boolean isFree(LevelAccessor level, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        return s.isAir() || s.is(BlockTags.REPLACEABLE) || s.is(BlockTags.LEAVES) || s.is(Blocks.WATER);
    }

    /** Platz für Blätter: wie oben, aber nie in Wasser. */
    static boolean isLeafFree(LevelAccessor level, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        if (!s.getFluidState().isEmpty()) return false;
        return s.isAir() || s.is(BlockTags.REPLACEABLE) || s.is(BlockTags.LEAVES);
    }

    static void log(LevelAccessor level, BlockPos pos, Block block) {
        level.setBlock(pos, block.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y), 2);
    }

    static void leaf(LevelAccessor level, BlockPos pos, Block block) {
        if (isLeafFree(level, pos)) {
            level.setBlock(pos, block.defaultBlockState().setValue(LeavesBlock.DISTANCE, 1), 2);
        }
    }
}
