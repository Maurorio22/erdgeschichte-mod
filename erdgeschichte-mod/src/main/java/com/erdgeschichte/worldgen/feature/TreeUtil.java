package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.WorldGenRegion;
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

    /**
     * WorldGenRegion erlaubt nicht beliebige Zugriffe auf Nachbarchunks.
     * Deshalb bleiben alle Lese- und Schreibzugriffe dieses Features im Chunk
     * des Feature-Ursprungs. Die Chunk-Koordinaten werden korrekt auch für
     * negative Weltkoordinaten über Shift um 4 ermittelt.
     * Wächst ein Baum dagegen aus einem Setzling (normale Welt, kein WorldGenRegion),
     * gilt die Einschränkung nicht, damit die Bäume nicht an Chunkgrenzen abgeschnitten werden.
     */
    static boolean isInsideOriginChunk(LevelAccessor level, BlockPos pos, BlockPos origin) {
        if (!(level instanceof WorldGenRegion)) return true;
        return (pos.getX() >> 4) == (origin.getX() >> 4)
                && (pos.getZ() >> 4) == (origin.getZ() >> 4);
    }

    static boolean canGrowOn(LevelAccessor level, BlockPos pos, BlockPos origin) {
        if (!isInsideOriginChunk(level, pos, origin)) return false;
        BlockState s = level.getBlockState(pos);
        return s.is(BlockTags.DIRT) || s.is(BlockTags.SAND) || s.is(Blocks.CLAY) || s.is(ModBlocks.PEAT);
    }

    /** Platz für Stämme: Luft, Pflanzen, Wasser, Blätter. */
    static boolean isFree(LevelAccessor level, BlockPos pos, BlockPos origin) {
        if (!isInsideOriginChunk(level, pos, origin)) return false;
        BlockState s = level.getBlockState(pos);
        return s.isAir() || s.is(BlockTags.REPLACEABLE) || s.is(BlockTags.LEAVES) || s.is(Blocks.WATER);
    }

    /** Platz für Blätter: wie oben, aber nie in Wasser. */
    static boolean isLeafFree(LevelAccessor level, BlockPos pos, BlockPos origin) {
        if (!isInsideOriginChunk(level, pos, origin)) return false;
        BlockState s = level.getBlockState(pos);
        if (!s.getFluidState().isEmpty()) return false;
        return s.isAir() || s.is(BlockTags.REPLACEABLE) || s.is(BlockTags.LEAVES);
    }

    static void log(LevelAccessor level, BlockPos pos, Block block, BlockPos origin) {
        if (!isInsideOriginChunk(level, pos, origin)) return;
        level.setBlock(pos, block.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y), 2);
    }

    static void leaf(LevelAccessor level, BlockPos pos, Block block, BlockPos origin) {
        if (isLeafFree(level, pos, origin)) {
            level.setBlock(pos, block.defaultBlockState().setValue(LeavesBlock.DISTANCE, 1), 2);
        }
    }

    /** Blatt, das nie zerfällt (für weit auskragende Wedel, die zu weit vom Stamm entfernt sind). */
    static void leafPersistent(LevelAccessor level, BlockPos pos, Block block, BlockPos origin) {
        if (isLeafFree(level, pos, origin)) {
            level.setBlock(pos, block.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true), 2);
        }
    }
}
