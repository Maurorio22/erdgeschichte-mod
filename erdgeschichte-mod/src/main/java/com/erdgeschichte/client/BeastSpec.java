package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

/** Maße eines vierbeinigen Urtieres (Modellbaukasten für Hylonomus, Dimetrodon, Edaphosaurus, Gorgonopside, Dicynodont). */
public record BeastSpec(String name, float bodyW, float bodyH, float bodyL,
                        float headW, float headH, float headL,
                        float legW, float legLen, float splay,
                        float tailLen, float sailH, float sailL, float tusk,
                        float scale, float shadow) {

    public static final BeastSpec HYLONOMUS = new BeastSpec("hylonomus", 3, 2, 8, 3, 2, 3, 1, 3, 0.6f, 8, 0, 0, 0, 1.0f, 0.2f);
    public static final BeastSpec DIMETRODON = new BeastSpec("dimetrodon", 8, 6, 16, 5, 5, 8, 3, 5, 0.6f, 14, 9, 12, 0, 1.0f, 0.7f);
    public static final BeastSpec EDAPHOSAURUS = new BeastSpec("edaphosaurus", 8, 6, 14, 3, 3, 3, 3, 4, 0.5f, 12, 8, 10, 0, 1.0f, 0.6f);
    public static final BeastSpec GORGONOPSID = new BeastSpec("gorgonopsid", 8, 8, 16, 6, 6, 10, 3, 7, 0.15f, 6, 0, 0, 3, 1.1f, 0.8f);
    public static final BeastSpec DICYNODONT = new BeastSpec("dicynodont", 9, 8, 14, 6, 5, 6, 3, 5, 0.3f, 4, 0, 0, 3, 1.0f, 0.7f);

    public ModelLayerLocation layer() {
        return new ModelLayerLocation(ErdgeschichteMod.id(name), "main");
    }

    public ResourceLocation texture() {
        return ErdgeschichteMod.id("textures/entity/" + name + ".png");
    }
}
