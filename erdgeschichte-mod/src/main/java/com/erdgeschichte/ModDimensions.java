package com.erdgeschichte;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public final class ModDimensions {
    /** Die Karbon-Dimension (data/erdgeschichte/dimension/karbon.json). */
    public static final ResourceKey<Level> KARBON = ResourceKey.create(Registries.DIMENSION, ErdgeschichteMod.id("karbon"));

    /** Die Perm-Dimension (data/erdgeschichte/dimension/perm.json). */
    public static final ResourceKey<Level> PERM = ResourceKey.create(Registries.DIMENSION, ErdgeschichteMod.id("perm"));

    private ModDimensions() {}
}
