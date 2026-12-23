package com.erdgeschichte.portal;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

/** Erkennt einen rechteckigen Rahmen (innen 2x3 bis 21x21) und füllt ihn mit Portalblöcken. */
public final class EraPortalShape {
    private static final int MIN_WIDTH = 2, MAX_WIDTH = 21, MIN_HEIGHT = 3, MAX_HEIGHT = 21;

    public record Result(Direction.Axis axis, BlockPos bottomLeft, int width, int height) {}

    private EraPortalShape() {}

    private static boolean isEmpty(BlockState state, EraPortal portal) {
        return state.isAir() || state.is(BlockTags.FIRE) || state.is(portal.portalBlock());
    }

    public static Optional<Result> findFrom(LevelReader level, BlockPos clickedFrame, EraPortal portal) {
        for (Direction d : Direction.values()) {
            BlockPos start = clickedFrame.relative(d);
            if (!isEmpty(level.getBlockState(start), portal)) continue;
            for (Direction.Axis axis : new Direction.Axis[]{Direction.Axis.X, Direction.Axis.Z}) {
                Optional<Result> r = find(level, start, axis, portal);
                if (r.isPresent()) return r;
            }
        }
        return Optional.empty();
    }

    private static Optional<Result> find(LevelReader level, BlockPos start, Direction.Axis axis, EraPortal portal) {
        Direction right = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
        Direction left = right.getOpposite();

        BlockPos p = start;
        for (int i = 0; i < MAX_HEIGHT && isEmpty(level.getBlockState(p.below()), portal); i++) p = p.below();
        if (!portal.isFrame(level.getBlockState(p.below()))) return Optional.empty();

        BlockPos bl = p;
        int guard = 0;
        while (guard++ < MAX_WIDTH && isEmpty(level.getBlockState(bl.relative(left)), portal)) bl = bl.relative(left);
        if (!portal.isFrame(level.getBlockState(bl.relative(left)))) return Optional.empty();

        int width = 1;
        BlockPos q = bl;
        while (width <= MAX_WIDTH && isEmpty(level.getBlockState(q.relative(right)), portal)) {
            q = q.relative(right);
            width++;
        }
        if (!portal.isFrame(level.getBlockState(q.relative(right)))) return Optional.empty();
        if (width < MIN_WIDTH || width > MAX_WIDTH) return Optional.empty();

        for (int i = 0; i < width; i++) {
            if (!portal.isFrame(level.getBlockState(bl.relative(right, i).below()))) return Optional.empty();
        }

        int height = 0;
        while (height < MAX_HEIGHT) {
            BlockPos row = bl.above(height);
            boolean ok = portal.isFrame(level.getBlockState(row.relative(left)))
                    && portal.isFrame(level.getBlockState(row.relative(right, width)));
            for (int i = 0; ok && i < width; i++) ok = isEmpty(level.getBlockState(row.relative(right, i)), portal);
            if (!ok) break;
            height++;
        }
        if (height < MIN_HEIGHT || height > MAX_HEIGHT) return Optional.empty();
        for (int i = 0; i < width; i++) {
            if (!portal.isFrame(level.getBlockState(bl.relative(right, i).above(height)))) return Optional.empty();
        }
        return Optional.of(new Result(axis, bl, width, height));
    }

    public static boolean canLight(LevelReader level, BlockPos clickedFrame, EraPortal portal) {
        return findFrom(level, clickedFrame, portal).isPresent();
    }

    public static boolean tryLight(Level level, BlockPos clickedFrame, EraPortal portal) {
        Optional<Result> r = findFrom(level, clickedFrame, portal);
        if (r.isEmpty()) return false;
        Result res = r.get();
        Direction right = res.axis() == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
        BlockState state = portal.portalBlock().defaultBlockState().setValue(EraPortalBlock.AXIS, res.axis());
        for (int i = 0; i < res.width(); i++) {
            for (int j = 0; j < res.height(); j++) {
                level.setBlock(res.bottomLeft().relative(right, i).above(j), state, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
            }
        }
        return true;
    }
}
