package com.erdgeschichte.entity;

import com.erdgeschichte.ModItems;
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

/** Eurypteride (Seeskorpion): flacher Gliederfüßer mit Paddelbeinen, schwimmt im Flachmeer. */
public class Eurypterid extends AbstractFish {
    public Eurypterid(EntityType<? extends Eurypterid> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractFish.createAttributes();
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType spawnType) {
        return level.getFluidState(this.blockPosition()).is(FluidTags.WATER)
                && level.getFluidState(this.blockPosition().above()).is(FluidTags.WATER)
                && super.checkSpawnRules(level, spawnType);
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(ModItems.EURYPTERID_BUCKET);
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.COD_FLOP;
    }
}
