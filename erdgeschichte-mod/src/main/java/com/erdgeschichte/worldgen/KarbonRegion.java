package com.erdgeschichte.worldgen;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

/**
 * Ersetzt in diesem Bereich die Vanilla-Sümpfe durch den Steinkohlewald.
 * Das Gewicht (weight) bestimmt, wie häufig diese Region gegenüber Vanilla (10) auftritt.
 */
public class KarbonRegion extends Region {
    public KarbonRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry,
                          Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        this.addModifiedVanillaOverworldBiomes(mapper, builder -> {
            builder.replaceBiome(Biomes.SWAMP, ModBiomes.STEINKOHLEWALD);
            builder.replaceBiome(Biomes.MANGROVE_SWAMP, ModBiomes.KARBON_KUESTENEBENE);
            builder.replaceBiome(Biomes.WARM_OCEAN, ModBiomes.KARBON_FLACHMEER);
            builder.replaceBiome(Biomes.LUKEWARM_OCEAN, ModBiomes.KARBON_FLACHMEER);
            builder.replaceBiome(Biomes.WINDSWEPT_HILLS, ModBiomes.KARBON_GEBIRGSRAND);
            builder.replaceBiome(Biomes.SNOWY_PLAINS, ModBiomes.KARBON_EISRAND);
            builder.replaceBiome(Biomes.SAVANNA, ModBiomes.KARBON_TROCKENLAND);
        });
    }
}
