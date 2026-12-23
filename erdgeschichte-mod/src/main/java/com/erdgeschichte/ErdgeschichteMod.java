package com.erdgeschichte;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;

public class ErdgeschichteMod implements ModInitializer {
    public static final String MOD_ID = "erdgeschichte";

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModEntities.register();
        ModItems.register();
        ModFeatures.register();
        com.erdgeschichte.world.ModLoot.register();
        com.erdgeschichte.world.VillageGeologistHouse.register();
        com.erdgeschichte.world.OverworldRocks.register();
        com.erdgeschichte.portal.KarbonPortals.register();
    }
}
