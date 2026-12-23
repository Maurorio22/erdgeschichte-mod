package com.erdgeschichte.portal;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Predicate;
import java.util.function.Supplier;

/** Beschreibt ein Zeitreise-Portal: Zieldimension, Rahmenblock, Portalblock und Baumaterial für das Gegenportal. */
public final class EraPortal {
    private final ResourceKey<Level> dimension;
    private final Predicate<BlockState> frame;
    private final Supplier<Block> portalBlock;
    private final Supplier<BlockState> frameState;
    private final Supplier<BlockState> platformState;

    public EraPortal(ResourceKey<Level> dimension, Predicate<BlockState> frame, Supplier<Block> portalBlock,
                     Supplier<BlockState> frameState, Supplier<BlockState> platformState) {
        this.dimension = dimension;
        this.frame = frame;
        this.portalBlock = portalBlock;
        this.frameState = frameState;
        this.platformState = platformState;
    }

    public ResourceKey<Level> dimension() { return dimension; }
    public boolean isFrame(BlockState state) { return frame.test(state); }
    public Block portalBlock() { return portalBlock.get(); }
    public BlockState frameState() { return frameState.get(); }
    public BlockState platformState() { return platformState.get(); }
}
