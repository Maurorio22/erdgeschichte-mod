package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.ArrayList;
import java.util.List;

/** Schuppenbaum mit dichotomer Verzweigung und Blattkronen. */
public class LepidodendronFeature extends Feature<NoneFeatureConfiguration> {
    public LepidodendronFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos origin = ctx.origin();

        int h = 14 + r.nextInt(9);
        if (!TreeUtil.canGrowOn(level, origin.below(), origin)) return false;
        if (origin.getY() + h + 8 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, origin.above(y), origin)) return false;
        }

        Block log = ModBlocks.LEPIDODENDRON_LOG;
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, origin.above(y), log, origin);
        }

        BlockPos top = origin.above(h - 1);
        List<BlockPos> tips = new ArrayList<>();
        int forks = 2 + r.nextInt(2);
        int start = r.nextInt(8);
        for (int f = 0; f < forks; f++) {
            branch(level, r, top, (start + f * 8 / forks) % 8, 1, log, tips, origin);
        }
        for (BlockPos tip : tips) {
            crown(level, tip, origin);
        }
        TreeUtil.rootSoil(level, origin);
        return true;
    }

    private void branch(WorldGenLevel level, RandomSource r, BlockPos from, int dir, int depth,
                        Block log, List<BlockPos> tips, BlockPos origin) {
        int[] d = TreeUtil.DIRS8[dir];
        BlockPos p = from;
        int len = 2 + r.nextInt(2);
        for (int i = 0; i < len; i++) {
            BlockPos next = p.above();
            if (i % 2 == 1) next = next.offset(d[0], 0, d[1]);
            // Nicht einmal lesen, wenn der nächste Block außerhalb des Ursprungschunks liegt.
            if (!TreeUtil.isInsideOriginChunk(level, next, origin)
                    || !TreeUtil.isFree(level, next, origin)) break;
            p = next;
            TreeUtil.log(level, p, log, origin);
        }
        if (depth > 0) {
            branch(level, r, p, (dir + 7) % 8, depth - 1, log, tips, origin);
            branch(level, r, p, (dir + 1) % 8, depth - 1, log, tips, origin);
        } else {
            tips.add(p);
        }
    }

    private void crown(WorldGenLevel level, BlockPos tip, BlockPos origin) {
        BlockPos c = tip.above();
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -1; dy <= 2; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    int dist = dx * dx + dz * dz + (dy - 1) * (dy - 1) * 2;
                    if (dist <= 6) {
                        TreeUtil.leaf(level, c.offset(dx, dy - 1, dz), ModBlocks.LEPIDODENDRON_LEAVES, origin);
                    }
                }
            }
        }
    }
}
