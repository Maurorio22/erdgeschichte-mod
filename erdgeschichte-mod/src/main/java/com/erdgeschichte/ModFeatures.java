package com.erdgeschichte;

import com.erdgeschichte.worldgen.feature.CalamitesFeature;
import com.erdgeschichte.worldgen.feature.CordaitesFeature;
import com.erdgeschichte.worldgen.feature.CyclothemFeature;
import com.erdgeschichte.worldgen.feature.GlossopterisFeature;
import com.erdgeschichte.worldgen.feature.LeadZincVeinFeature;
import com.erdgeschichte.worldgen.feature.PsaroniusFeature;
import com.erdgeschichte.worldgen.feature.LepidodendronFeature;
import com.erdgeschichte.worldgen.feature.SeedFernTreeFeature;
import com.erdgeschichte.worldgen.feature.SigillariaFeature;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;

public final class ModFeatures {
    public static final Feature<?> SIGILLARIA = register("sigillaria", new SigillariaFeature());
    public static final Feature<?> LEPIDODENDRON = register("lepidodendron", new LepidodendronFeature());
    public static final Feature<?> CALAMITES = register("calamites", new CalamitesFeature());
    public static final Feature<?> SEED_FERN = register("seed_fern", new SeedFernTreeFeature());
    public static final Feature<?> PSARONIUS = register("psaronius", new PsaroniusFeature());
    public static final Feature<?> CORDAITES = register("cordaites", new CordaitesFeature());
    public static final Feature<?> GLOSSOPTERIS = register("glossopteris", new GlossopterisFeature());
    public static final Feature<?> CYCLOTHEM = register("cyclothem", new CyclothemFeature(0));
    public static final Feature<?> LEAD_ZINC_VEIN = register("lead_zinc_vein", new LeadZincVeinFeature());
    public static final Feature<?> EVAPORITES = register("evaporites", new CyclothemFeature(2));
    public static final Feature<?> MARINE_CYCLOTHEM = register("marine_cyclothem", new CyclothemFeature(1));

    private ModFeatures() {}

    private static <F extends Feature<?>> F register(String name, F feature) {
        return Registry.register(BuiltInRegistries.FEATURE, ErdgeschichteMod.id(name), feature);
    }

    public static void register() { /* löst die statische Initialisierung aus */ }
}
