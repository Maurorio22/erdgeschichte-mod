package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Zyklothem: die typische Karbon-Abfolge Sandstein - Schieferton - Wurzelboden - Steinkohleflöz - Schieferton,
 * zwei Zyklen übereinander. Die Schichtdicken hängen nur von Weltkoordinaten und Seed ab; dadurch
 * laufen die Schichten über Chunkgrenzen hinweg stetig durch, und das Feature muss nur den eigenen Chunk beschreiben.
 * Die marine Variante erzeugt Kohlenkalk-Folgen (Kalkstein/Schieferton).
 */
public class CyclothemFeature extends Feature<NoneFeatureConfiguration> {
    /** 0 = Kohle-Zyklothem, 1 = marine Kalk-Folge, 2 = Evaporite (Zechstein: Steinsalz und Kalisalz). */
    private final int mode;

    public CyclothemFeature(int mode) {
        super(NoneFeatureConfiguration.CODEC);
        this.mode = mode;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        BlockPos o = ctx.origin();
        int x0 = o.getX() & ~15, z0 = o.getZ() & ~15;
        long seed = level.getSeed();
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        Block[] blocks = new Block[12];
        int[] thick = new int[12];
        boolean any = false;

        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int x = x0 + dx, z = z0 + dz;
                int n = mode == 1 ? marineLayers(seed, x, z, blocks, thick)
                        : mode == 2 ? evaporiteLayers(seed, x, z, blocks, thick)
                        : coalLayers(seed, x, z, blocks, thick);
                int y = 6 + (int) (Noise2D.value(seed, 1, x, z, 96) * 20.0);
                for (int i = 0; i < n; i++) {
                    for (int t = 0; t < thick[i]; t++, y++) {
                        if (y >= level.getMaxBuildHeight()) break;
                        p.set(x, y, z);
                        if (!level.getBlockState(p).is(BlockTags.STONE_ORE_REPLACEABLES)) continue;
                        level.setBlock(p, nodule(blocks[i], x, y, z).defaultBlockState(), 2);
                        any = true;
                    }
                }
            }
        }
        return any;
    }

    private static double v(long seed, int salt, int x, int z, int scale) {
        return Noise2D.value(seed, salt, x, z, scale);
    }

    private static int coalLayers(long seed, int x, int z, Block[] b, int[] t) {
        int n = 0;
        b[n] = ModBlocks.CARBONIFEROUS_SANDSTONE; t[n++] = 3 + (int) (v(seed, 2, x, z, 64) * 3);
        b[n] = ModBlocks.SHALE;                   t[n++] = 2 + (int) (v(seed, 3, x, z, 48) * 2);
        b[n] = ModBlocks.ROOT_SOIL;               t[n++] = 1 + (v(seed, 4, x, z, 40) > 0.6 ? 1 : 0);
        int coal = (int) (v(seed, 5, x, z, 56) * 4.0);          // 0 bis 3, bei kleinen Werten fehlt das Flöz
        if (coal > 0) { b[n] = ModBlocks.HARD_COAL; t[n++] = coal; }
        b[n] = ModBlocks.SHALE;                   t[n++] = 2 + (int) (v(seed, 6, x, z, 48) * 2);
        b[n] = ModBlocks.CARBONIFEROUS_SANDSTONE; t[n++] = 2 + (int) (v(seed, 7, x, z, 64) * 2);
        b[n] = ModBlocks.ROOT_SOIL;               t[n++] = 1;
        int coal2 = (int) (v(seed, 8, x, z, 56) * 3.0);         // 0 bis 2
        if (coal2 > 0) { b[n] = ModBlocks.HARD_COAL; t[n++] = coal2; }
        b[n] = ModBlocks.SHALE;                   t[n++] = 2;
        return n;
    }

    private static int marineLayers(long seed, int x, int z, Block[] b, int[] t) {
        int n = 0;
        b[n] = ModBlocks.SHALE;                    t[n++] = 2 + (int) (v(seed, 12, x, z, 48) * 2);
        b[n] = ModBlocks.CARBONIFEROUS_LIMESTONE;  t[n++] = 3 + (int) (v(seed, 13, x, z, 64) * 3);
        b[n] = ModBlocks.SHALE;                    t[n++] = 1 + (int) (v(seed, 14, x, z, 40) * 2);
        b[n] = ModBlocks.CARBONIFEROUS_LIMESTONE;  t[n++] = 2 + (int) (v(seed, 15, x, z, 64) * 3);
        b[n] = ModBlocks.SHALE;                    t[n++] = 1;
        return n;
    }

    private static int evaporiteLayers(long seed, int x, int z, Block[] b, int[] t) {
        int n = 0;
        b[n] = ModBlocks.SHALE;                    t[n++] = 1 + (int) (v(seed, 22, x, z, 48) * 2);   // Kupferschiefer
        b[n] = ModBlocks.CARBONIFEROUS_LIMESTONE;  t[n++] = 2 + (int) (v(seed, 23, x, z, 64) * 2);   // Zechsteinkalk
        b[n] = ModBlocks.ROCK_SALT;                t[n++] = 3 + (int) (v(seed, 24, x, z, 80) * 4);   // Älteres Steinsalz
        int potash = (int) (v(seed, 25, x, z, 56) * 3.0);                                            // Kalilager, nur stellenweise
        if (potash > 0) { b[n] = ModBlocks.POTASH_SALT; t[n++] = potash; }
        b[n] = ModBlocks.ROCK_SALT;                t[n++] = 2 + (int) (v(seed, 26, x, z, 80) * 4);   // Jüngeres Steinsalz
        b[n] = ModBlocks.SHALE;                    t[n++] = 1;
        return n;
    }

    /** Konkretionen: Toneisenstein im Schieferton, Pyrit in der Kohle, Fossilien im Kalk. */
    private static Block nodule(Block layer, int x, int y, int z) {
        int h = ((x * 73856093) ^ (y * 19349663) ^ (z * 83492791)) & 0x7fffffff;
        if (layer == ModBlocks.SHALE && h % 61 == 0) return ModBlocks.SIDERITE_ORE;
        if (layer == ModBlocks.HARD_COAL && h % 47 == 0) return ModBlocks.PYRITE;
        if (layer == ModBlocks.CARBONIFEROUS_LIMESTONE && h % 53 == 0) return ModBlocks.FOSSIL_SHALE;
        return layer;
    }
}
