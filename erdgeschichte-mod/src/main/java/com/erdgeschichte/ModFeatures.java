package com.erdgeschichte;

import com.erdgeschichte.worldgen.feature.CalamitesFeature;
import com.erdgeschichte.worldgen.feature.LepidodendronFeature;
import com.erdgeschichte.worldgen.feature.SigillariaFeature;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;

public final class ModFeatures {
    public static final Feature<?> SIGILLARIA = register("sigillaria", new SigillariaFeature());
    public static final Feature<?> LEPIDODENDRON = register("lepidodendron", new LepidodendronFeature());
    public static final Feature<?> CALAMITES = register("calamites", new CalamitesFeature());

    private ModFeatures() {}

    private static <F extends Feature<?>> F register(String name, F feature) {
        return Registry.register(BuiltInRegistries.FEATURE, ErdgeschichteMod.id(name), feature);
    }

    public static void register() { /* löst die statische Initialisierung aus */ }
}
