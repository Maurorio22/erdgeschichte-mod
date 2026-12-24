package com.erdgeschichte.world;

import com.erdgeschichte.ErdgeschichteMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/**
 * Die Mod-Biome gibt es nur in der Karbon-Dimension. In der Overworld erscheinen lediglich die neuen Gesteine
 * als Adern im Untergrund (jeweils eigene "ow_"-Features, damit sich die Feature-Reihenfolge nicht mit den
 * Dimensions-Biomen beißt).
 */
public final class OverworldRocks {
    private static final String[] FEATURES = {
            "ow_shale", "ow_sandstone", "ow_limestone", "ow_tillite", "ow_hard_coal",
            "ow_siderite", "ow_pyrite", "ow_anthracite", "ow_fossil_shale", "ow_rock_salt", "ow_potash", "ow_lead_zinc_vein"
    };

    private OverworldRocks() {}

    public static void register() {
        for (String name : FEATURES) {
            BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES,
                    ResourceKey.<PlacedFeature>create(Registries.PLACED_FEATURE, ErdgeschichteMod.id(name)));
        }
    }
}
