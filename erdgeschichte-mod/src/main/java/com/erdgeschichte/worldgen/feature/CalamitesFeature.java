package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Calamiten (Schachtelhalm-Verwandte): Gruppe schlanker, gegliederter Stängel
 * mit quirlständigen Blättern an den Knoten, bevorzugt im feuchten Uferbereich.
 */
public class CalamitesFeature extends Feature<NoneFeatureConfiguration> {
    public CalamitesFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos o = ctx.origin();

        int stems = 3 + r.nextInt(5);
        boolean placed = false;
        for (int i = 0; i < stems; i++) {
            BlockPos base = findBase(level, o.offset(r.nextInt(5) - 2, 0, r.nextInt(5) - 2));
            if (base == null) continue;
            placed |= stem(level, r, base);
        }
        return placed;
    }

    /** Sucht in der Nähe die Höhe, auf der ein Stängel auf festem Grund stehen kann. */
    private BlockPos findBase(WorldGenLevel level, BlockPos pos) {
        for (int dy = 2; dy >= -3; dy--) {
            BlockPos p = pos.above(dy);
            if (TreeUtil.canGrowOn(level, p.below()) && TreeUtil.isFree(level, p)) return p;
        }
        return null;
    }

    private boolean stem(WorldGenLevel level, RandomSource r, BlockPos base) {
        int h = 4 + r.nextInt(6);
        if (base.getY() + h + 2 > level.getMaxBuildHeight()) return false;
        for (int y = 0; y < h; y++) {
            if (!TreeUtil.isFree(level, base.above(y))) return false;
        }
        for (int y = 0; y < h; y++) {
            TreeUtil.log(level, base.above(y), ModBlocks.CALAMITES_STEM);
        }
        // Blattquirle an jedem zweiten Knoten
        for (int y = 2; y < h; y += 2) {
            BlockPos p = base.above(y);
            TreeUtil.leaf(level, p.north(), ModBlocks.CALAMITES_LEAVES);
            TreeUtil.leaf(level, p.south(), ModBlocks.CALAMITES_LEAVES);
            TreeUtil.leaf(level, p.east(), ModBlocks.CALAMITES_LEAVES);
            TreeUtil.leaf(level, p.west(), ModBlocks.CALAMITES_LEAVES);
        }
        // Spitze
        BlockPos top = base.above(h - 1);
        for (int[] d : TreeUtil.DIRS8) {
            TreeUtil.leaf(level, top.offset(d[0], 0, d[1]), ModBlocks.CALAMITES_LEAVES);
        }
        TreeUtil.leaf(level, top.above(), ModBlocks.CALAMITES_LEAVES);
        return true;
    }
}
