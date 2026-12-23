package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Glossopteris (Zungenfarn, Leitpflanze des Gondwana-Kontinents): laubwerfender Baum mit kräftigem Stamm
 * und breiter, flacher Krone aus zungenförmigen Blättern.
 */
public class GlossopterisFeature extends Feature<NoneFeatureConfiguration> {
    public GlossopterisFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos o = ctx.origin();

        int h = 6 + r.nextInt(5);
        if (!TreeUtil.canGrowOn(level, o.below(), o)) return false;
        if (o.getY() + h + 5 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, o.above(y), o)) return false;
        }
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, o.above(y), ModBlocks.GLOSSOPTERIS_LOG, o);
        }
        BlockPos top = o.above(h - 1);

        // zwei kurze Seitenäste, an deren Enden zusätzliche Blattbüschel hängen
        int[][] dirs = TreeUtil.DIRS8;
        int d1 = r.nextInt(8), d2 = (d1 + 3 + r.nextInt(3)) % 8;
        for (int d : new int[]{d1, d2}) {
            BlockPos tip = top.offset(dirs[d][0] * 2, 0, dirs[d][1] * 2);
            TreeUtil.log(level, top.offset(dirs[d][0], 0, dirs[d][1]), ModBlocks.GLOSSOPTERIS_LOG, o);
            TreeUtil.log(level, tip, ModBlocks.GLOSSOPTERIS_LOG, o);
            blob(level, r, tip.above(), 2, o);
        }
        // Hauptkrone: drei Lagen, in der Mitte am breitesten
        layer(level, r, top, 2, 5, 0, o);
        layer(level, r, top.above(1), 3, 9, 15, o);
        layer(level, r, top.above(2), 2, 4, 0, o);
        TreeUtil.rootSoil(level, o);
        return true;
    }

    private void layer(WorldGenLevel level, RandomSource r, BlockPos center, int radius, int maxR2, int dropPercent, BlockPos origin) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                int r2 = dx * dx + dz * dz;
                if (r2 > maxR2) continue;
                if (dropPercent > 0 && r2 > 4 && r.nextInt(100) < dropPercent) continue;
                TreeUtil.leaf(level, center.offset(dx, 0, dz), ModBlocks.GLOSSOPTERIS_LEAVES, origin);
                // herabhängende Zungenblätter am Rand
                if (r2 >= 5 && r.nextInt(100) < 35) {
                    TreeUtil.leaf(level, center.offset(dx, -1, dz), ModBlocks.GLOSSOPTERIS_LEAVES, origin);
                }
            }
        }
    }

    private void blob(WorldGenLevel level, RandomSource r, BlockPos c, int radius, BlockPos origin) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (dx * dx + dz * dz + dy * dy * 2 <= radius * radius + 1) {
                        TreeUtil.leaf(level, c.offset(dx, dy, dz), ModBlocks.GLOSSOPTERIS_LEAVES, origin);
                    }
                }
            }
        }
    }
}
