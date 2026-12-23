package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Psaronius (Baumfarn): Stamm mit verdicktem Luftwurzelmantel am Fuß und schirmförmiger,
 * überhängender Wedelkrone.
 */
public class PsaroniusFeature extends Feature<NoneFeatureConfiguration> {
    public PsaroniusFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos o = ctx.origin();

        int h = 6 + r.nextInt(5);
        if (!TreeUtil.canGrowOn(level, o.below(), o)) return false;
        if (o.getY() + h + 4 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, o.above(y), o)) return false;
        }
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, o.above(y), ModBlocks.PSARONIUS_LOG, o);
        }
        // Luftwurzelmantel: die untersten zwei Lagen sind kreuzförmig verdickt
        int[][] n4 = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int y = 0; y < 2; y++) {
            for (int[] d : n4) {
                BlockPos p = o.offset(d[0], y, d[1]);
                if (TreeUtil.isFree(level, p, o)) TreeUtil.log(level, p, ModBlocks.PSARONIUS_LOG, o);
            }
        }
        // Schirmkrone
        BlockPos top = o.above(h - 1);
        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                int r2 = dx * dx + dz * dz;
                if (r2 > 17) continue;
                if (r2 > 4 && r.nextInt(100) < 18) continue;   // Lücken zwischen den Wedeln
                int dy = 1 - (r2 >= 9 ? 1 : 0) - (r2 >= 14 ? 1 : 0);
                leaf(level, o, top.offset(dx, dy, dz));
                if (r2 >= 9 && r.nextBoolean()) leaf(level, o, top.offset(dx, dy - 1, dz));  // herabhängende Spitzen
            }
        }
        TreeUtil.rootSoil(level, o);
        return true;
    }

    private void leaf(WorldGenLevel level, BlockPos origin, BlockPos pos) {
        TreeUtil.leafPersistent(level, pos, ModBlocks.PSARONIUS_LEAVES, origin);
    }
}
