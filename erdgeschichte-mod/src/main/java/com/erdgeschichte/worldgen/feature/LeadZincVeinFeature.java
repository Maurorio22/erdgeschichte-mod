package com.erdgeschichte.worldgen.feature;

import com.erdgeschichte.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Blei-Zink-Gang: eine steil einfallende, tafelförmige Mineralisation (hydrothermaler Erzgang) mit
 * Streichen (horizontale Richtung), Einfallen (65 bis 90 Grad), nach den Rändern abnehmender Mächtigkeit
 * und Gangart (Calcit). Geschrieben wird nur innerhalb des 3x3-Chunk-Bereichs um den Ursprung.
 */
public class LeadZincVeinFeature extends Feature<NoneFeatureConfiguration> {
    public LeadZincVeinFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        BlockPos o = ctx.origin();

        double strike = r.nextDouble() * Math.PI;
        double dip = Math.toRadians(65 + r.nextInt(26));
        int length = 18 + r.nextInt(15);
        int depth = 12 + r.nextInt(13);
        double thick = 1.0 + r.nextDouble();
        double phase = r.nextDouble() * Math.PI * 2.0;

        double sx = Math.cos(strike), sz = Math.sin(strike);
        // Fallrichtung im Gang (nach unten) und Normale der Gangfläche
        double dx = -sz * Math.cos(dip), dy = -Math.sin(dip), dz = sx * Math.cos(dip);
        double nx = sz * Math.sin(dip), ny = -Math.cos(dip), nz = -sx * Math.sin(dip);

        int chunkX = o.getX() >> 4, chunkZ = o.getZ() >> 4;
        BlockState ore = ModBlocks.LEAD_ZINC_ORE.defaultBlockState();
        BlockState calcite = Blocks.CALCITE.defaultBlockState();
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        boolean any = false;

        for (int u = -length / 2; u <= length / 2; u++) {
            double f = 1.0 - Math.pow(Math.abs(u) / (length / 2.0), 2.0);
            if (f <= 0.05) continue;
            int half = (int) (depth * f / 2.0);
            for (int v = -half; v <= half; v++) {
                double wobble = Math.sin(u * 0.35 + phase) * 0.8 + Math.sin(v * 0.5 + phase * 2.0) * 0.5;
                double cx = o.getX() + sx * u + dx * v + nx * wobble;
                double cy = o.getY() + dy * v + ny * wobble;
                double cz = o.getZ() + sz * u + dz * v + nz * wobble;
                double t = thick * f;
                int reach = (int) Math.ceil(t / 2.0 + 0.5);
                for (int k = -reach; k <= reach; k++) {
                    if (Math.abs(k) > t / 2.0 + 0.3) continue;
                    p.set(Mth.floor(cx + nx * k + 0.5), Mth.floor(cy + ny * k + 0.5), Mth.floor(cz + nz * k + 0.5));
                    if (Math.abs((p.getX() >> 4) - chunkX) > 1 || Math.abs((p.getZ() >> 4) - chunkZ) > 1) continue;
                    if (p.getY() < level.getMinBuildHeight() || p.getY() >= level.getMaxBuildHeight()) continue;
                    BlockState current = level.getBlockState(p);
                    if (!(current.is(BlockTags.STONE_ORE_REPLACEABLES) || current.is(BlockTags.DEEPSLATE_ORE_REPLACEABLES))) continue;
                    double roll = r.nextDouble();
                    if (roll < 0.30) level.setBlock(p, ore, 2);
                    else if (roll < 0.48) level.setBlock(p, calcite, 2);
                    else continue;
                    any = true;
                }
            }
        }
        return any;
    }
}
