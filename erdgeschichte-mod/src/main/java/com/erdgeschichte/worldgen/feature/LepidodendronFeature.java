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

/**
 * Schuppenbaum: sehr hoher Stamm, der sich oben mehrfach gabelt (dichotome Verzweigung)
 * und an den Astenden büschelige Blattkronen trägt.
 */
public class LepidodendronFeature extends Feature<NoneFeatureConfiguration> {
    public LepidodendronFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos o = ctx.origin();

        int h = 14 + r.nextInt(9);
        if (!TreeUtil.canGrowOn(level, o.below())) return false;
        if (o.getY() + h + 8 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, o.above(y))) return false;
        }

        Block log = ModBlocks.LEPIDODENDRON_LOG;
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, o.above(y), log);
        }

        BlockPos top = o.above(h - 1);
        List<BlockPos> tips = new ArrayList<>();
        int forks = 2 + r.nextInt(2);
        int start = r.nextInt(8);
        for (int f = 0; f < forks; f++) {
            branch(level, r, top, (start + f * 8 / forks) % 8, 1, log, tips);
        }
        for (BlockPos tip : tips) {
            crown(level, tip);
        }
        return true;
    }

    private void branch(WorldGenLevel level, RandomSource r, BlockPos from, int dir, int depth,
                        Block log, List<BlockPos> tips) {
        int[] d = TreeUtil.DIRS8[dir];
        BlockPos p = from;
        int len = 2 + r.nextInt(2);
        for (int i = 0; i < len; i++) {
            p = p.above();
            if (i % 2 == 1) p = p.offset(d[0], 0, d[1]);
            if (!TreeUtil.isFree(level, p)) break;
            TreeUtil.log(level, p, log);
        }
        if (depth > 0) {
            branch(level, r, p, (dir + 7) % 8, depth - 1, log, tips);
            branch(level, r, p, (dir + 1) % 8, depth - 1, log, tips);
        } else {
            tips.add(p);
        }
    }

    private void crown(WorldGenLevel level, BlockPos tip) {
        BlockPos c = tip.above();
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -1; dy <= 2; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    int dist = dx * dx + dz * dz + (dy - 1) * (dy - 1) * 2;
                    if (dist <= 6) {
                        TreeUtil.leaf(level, c.offset(dx, dy - 1, dz), ModBlocks.LEPIDODENDRON_LEAVES);
                    }
                }
            }
        }
    }
}
