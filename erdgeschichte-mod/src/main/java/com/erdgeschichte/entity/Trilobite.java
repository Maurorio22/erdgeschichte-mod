package com.erdgeschichte.entity;

import com.erdgeschichte.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

/** Trilobit: kleiner Bodenbewohner des Karbon-Flachmeers, sinkt zu Boden und kann im Eimer gefangen werden. */
public class Trilobite extends AbstractFish {
    public Trilobite(EntityType<? extends Trilobite> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractFish.createAttributes();
    }

    @Override
    public void aiStep() {
        // bleibt nahe am Meeresboden
        if (this.isInWater() && !this.onGround()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0, -0.02, 0.0));
        }
        super.aiStep();
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType spawnType) {
        BlockPos pos = this.blockPosition();
        BlockPos below = pos.below();
        return level.getFluidState(pos).is(FluidTags.WATER)
                && level.getBlockState(below).isFaceSturdy(level, below, Direction.UP)
                && super.checkSpawnRules(level, spawnType);
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(ModItems.TRILOBITE_BUCKET);
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.COD_FLOP;
    }
}
