package com.erdgeschichte.portal;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;

public class KarbonPortalBlock extends EraPortalBlock {
    public static final MapCodec<KarbonPortalBlock> CODEC = simpleCodec(KarbonPortalBlock::new);

    public KarbonPortalBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected EraPortal era() {
        return EraPortals.KARBON;
    }
}
