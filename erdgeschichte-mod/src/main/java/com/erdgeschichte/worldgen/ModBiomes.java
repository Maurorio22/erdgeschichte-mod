package com.erdgeschichte.worldgen;

import com.erdgeschichte.ErdgeschichteMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

public final class ModBiomes {
    public static final ResourceKey<Biome> STEINKOHLEWALD =
            ResourceKey.create(Registries.BIOME, ErdgeschichteMod.id("steinkohlewald"));

    private ModBiomes() {}
}
