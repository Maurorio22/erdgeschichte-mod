package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Samenfarnbaum (Medullosa): schlanker, unverzweigter Stamm (4-7 Blöcke) mit einer Krone
 * aus großen, bogenförmig überhängenden gefiederten Wedeln.
 */
public class SeedFernTreeFeature extends Feature<NoneFeatureConfiguration> {
    private static final int[][] CARDINAL = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
    private static final int[][] DIAGONAL = {{1, 1}, {-1, 1}, {-1, -1}, {1, -1}};
    /** Höhe der Wedelsegmente über der Stammspitze (Bogen). */
    private static final int[] ARCH_LONG = {1, 2, 2, 1, 0};
    private static final int[] ARCH_SHORT = {1, 2, 1};

    public SeedFernTreeFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos o = ctx.origin();

        int h = 4 + r.nextInt(4);
        if (!TreeUtil.canGrowOn(level, o.below(), o)) return false;
        if (o.getY() + h + 4 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, o.above(y), o)) return false;
        }
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, o.above(y), ModBlocks.SEED_FERN_LOG, o);
        }

        BlockPos top = o.above(h - 1);
        for (int[] d : CARDINAL) {
            frond(level, o, top, d[0], d[1], ARCH_LONG.length - r.nextInt(2), ARCH_LONG, true);
        }
        for (int[] d : DIAGONAL) {
            frond(level, o, top, d[0], d[1], ARCH_SHORT.length, ARCH_SHORT, false);
        }
        // Herz der Krone
        leaf(level, o, top.above(1));
        leaf(level, o, top.above(2));
        TreeUtil.rootSoil(level, o);
        return true;
    }

    private void frond(WorldGenLevel level, BlockPos origin, BlockPos top, int dx, int dz,
                       int len, int[] arch, boolean wide) {
        int px = -dz, pz = dx; // Richtung quer zum Wedel
        for (int i = 1; i <= len; i++) {
            int prev = i == 1 ? 0 : arch[i - 2];
            int cur = arch[i - 1];
            leaf(level, origin, top.offset(dx * i, prev, dz * i));
            leaf(level, origin, top.offset(dx * i, cur, dz * i));
            if (wide && i >= 2 && i < len) {
                leaf(level, origin, top.offset(dx * i + px, cur, dz * i + pz));
                leaf(level, origin, top.offset(dx * i - px, cur, dz * i - pz));
            }
        }
    }

    private void leaf(WorldGenLevel level, BlockPos origin, BlockPos pos) {
        TreeUtil.leafPersistent(level, pos, ModBlocks.SEED_FERN_LEAVES, origin);
    }
}
