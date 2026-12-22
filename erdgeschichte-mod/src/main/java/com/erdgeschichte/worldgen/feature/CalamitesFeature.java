package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Calamiten: Gruppe schlanker, gegliederter Stängel mit Blattquirlen. */
public class CalamitesFeature extends Feature<NoneFeatureConfiguration> {
    public CalamitesFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos origin = ctx.origin();

        int stems = 3 + r.nextInt(5);
        boolean placed = false;
        for (int i = 0; i < stems; i++) {
            BlockPos candidate = origin.offset(r.nextInt(5) - 2, 0, r.nextInt(5) - 2);
            BlockPos base = findBase(level, candidate, origin);
            if (base == null) continue;
            placed |= stem(level, r, base, origin);
        }
        if (placed) TreeUtil.rootSoil(level, origin);
        return placed;
    }

    private BlockPos findBase(WorldGenLevel level, BlockPos pos, BlockPos origin) {
        for (int dy = 2; dy >= -3; dy--) {
            BlockPos p = pos.above(dy);
            if (TreeUtil.canGrowOn(level, p.below(), origin)
                    && TreeUtil.isFree(level, p, origin)) return p;
        }
        return null;
    }

    private boolean stem(WorldGenLevel level, RandomSource r, BlockPos base, BlockPos origin) {
        int h = 4 + r.nextInt(6);
        if (base.getY() + h + 2 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, base.above(y), origin)) return false;
        }
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, base.above(y), ModBlocks.CALAMITES_STEM, origin);
        }
        for (int y = 2; y < h; y += 2) {
            BlockPos p = base.above(y);
            TreeUtil.leaf(level, p.north(), ModBlocks.CALAMITES_LEAVES, origin);
            TreeUtil.leaf(level, p.south(), ModBlocks.CALAMITES_LEAVES, origin);
            TreeUtil.leaf(level, p.east(), ModBlocks.CALAMITES_LEAVES, origin);
            TreeUtil.leaf(level, p.west(), ModBlocks.CALAMITES_LEAVES, origin);
        }
        BlockPos top = base.above(h - 1);
        for (int[] d : TreeUtil.DIRS8) {
            TreeUtil.leaf(level, top.offset(d[0], 0, d[1]), ModBlocks.CALAMITES_LEAVES, origin);
        }
        TreeUtil.leaf(level, top.above(), ModBlocks.CALAMITES_LEAVES, origin);
        return true;
    }
}
