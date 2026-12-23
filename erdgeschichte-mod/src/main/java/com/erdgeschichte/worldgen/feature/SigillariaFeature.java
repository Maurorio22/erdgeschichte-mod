package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Siegelbaum: hoher Stamm mit einem Schopf überhängender Wedel. */
public class SigillariaFeature extends Feature<NoneFeatureConfiguration> {
    public SigillariaFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos origin = ctx.origin();

        int h = 9 + r.nextInt(7);
        if (!TreeUtil.canGrowOn(level, origin.below(), origin)) return false;
        if (origin.getY() + h + 4 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, origin.above(y), origin)) return false;
        }

        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, origin.above(y), ModBlocks.SIGILLARIA_LOG, origin);
        }

        BlockPos top = origin.above(h - 1);
        int[] rise = {1, 1, 0, -1};
        for (int[] d : TreeUtil.DIRS8) {
            boolean diagonal = d[0] != 0 && d[1] != 0;
            int max = diagonal ? 3 : 4;
            for (int i = 1; i <= max; i++) {
                BlockPos p = top.offset(d[0] * i, rise[i - 1], d[1] * i);
                TreeUtil.leaf(level, p, ModBlocks.SIGILLARIA_LEAVES, origin);
            }
        }
        BlockPos cap = top.above();
        TreeUtil.leaf(level, cap, ModBlocks.SIGILLARIA_LEAVES, origin);
        TreeUtil.leaf(level, cap.above(), ModBlocks.SIGILLARIA_LEAVES, origin);
        TreeUtil.leaf(level, cap.north(), ModBlocks.SIGILLARIA_LEAVES, origin);
        TreeUtil.leaf(level, cap.south(), ModBlocks.SIGILLARIA_LEAVES, origin);
        TreeUtil.leaf(level, cap.east(), ModBlocks.SIGILLARIA_LEAVES, origin);
        TreeUtil.leaf(level, cap.west(), ModBlocks.SIGILLARIA_LEAVES, origin);
        TreeUtil.rootSoil(level, origin);
        return true;
    }
}
