package com.erdgeschichte.worldgen;

import com.erdgeschichte.ErdgeschichteMod;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class ErdgeschichteTerraBlender implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new KarbonRegion(ErdgeschichteMod.id("overworld"), 10));
    }
}
