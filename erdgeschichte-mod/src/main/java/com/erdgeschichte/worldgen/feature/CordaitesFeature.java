package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Cordaites (Vorläufer der Koniferen): hoher, schlanker Stamm mit einer Krone aus langen, bandförmigen Blättern.
 */
public class CordaitesFeature extends Feature<NoneFeatureConfiguration> {
    public CordaitesFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos o = ctx.origin();

        int h = 9 + r.nextInt(7);
        if (!TreeUtil.canGrowOn(level, o.below(), o)) return false;
        if (o.getY() + h + 4 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, o.above(y), o)) return false;
        }
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, o.above(y), ModBlocks.CORDAITES_LOG, o);
        }
        BlockPos top = o.above(h - 1);
        int[] radius = {1, 2, 3, 2};
        for (int j = 0; j < radius.length; j++) {
            int rj = radius[j];
            for (int dx = -rj; dx <= rj; dx++) {
                for (int dz = -rj; dz <= rj; dz++) {
                    int r2 = dx * dx + dz * dz;
                    if (r2 == 0 || r2 > rj * rj + 1) continue;
                    if (j >= 2 && r.nextInt(100) < 15) continue;
                    TreeUtil.leaf(level, top.offset(dx, 1 - j, dz), ModBlocks.CORDAITES_LEAVES, o);
                }
            }
        }
        TreeUtil.leaf(level, top.above(1), ModBlocks.CORDAITES_LEAVES, o);
        TreeUtil.leaf(level, top.above(2), ModBlocks.CORDAITES_LEAVES, o);
        TreeUtil.rootSoil(level, o);
        return true;
    }
}
