package com.erdgeschichte.portal;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;

public class PermPortalBlock extends EraPortalBlock {
    public static final MapCodec<PermPortalBlock> CODEC = simpleCodec(PermPortalBlock::new);

    public PermPortalBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected EraPortal era() {
        return EraPortals.PERM;
    }
}
