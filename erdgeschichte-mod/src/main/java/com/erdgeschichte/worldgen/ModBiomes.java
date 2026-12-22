package com.erdgeschichte.worldgen;

import com.erdgeschichte.ErdgeschichteMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

public final class ModBiomes {
    public static final ResourceKey<Biome> STEINKOHLEWALD = key("steinkohlewald");
    public static final ResourceKey<Biome> KARBON_FLACHMEER = key("karbon_flachmeer");
    public static final ResourceKey<Biome> KARBON_KUESTENEBENE = key("karbon_kuestenebene");
    public static final ResourceKey<Biome> KARBON_GEBIRGSRAND = key("karbon_gebirgsrand");
    public static final ResourceKey<Biome> KARBON_EISRAND = key("karbon_eisrand");
    public static final ResourceKey<Biome> KARBON_TROCKENLAND = key("karbon_trockenland");

    private ModBiomes() {}

    private static ResourceKey<Biome> key(String name) {
        return ResourceKey.create(Registries.BIOME, ErdgeschichteMod.id(name));
    }
}
