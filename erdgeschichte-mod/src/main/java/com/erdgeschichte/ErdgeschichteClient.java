package com.erdgeschichte;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;

public class ErdgeschichteClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutoutMipped(),
                ModBlocks.SIGILLARIA_LEAVES,
                ModBlocks.LEPIDODENDRON_LEAVES,
                ModBlocks.CALAMITES_LEAVES);
    }
}
