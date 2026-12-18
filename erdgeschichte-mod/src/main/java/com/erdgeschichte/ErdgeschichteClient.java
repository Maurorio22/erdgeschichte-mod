package com.erdgeschichte;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;

public class ErdgeschichteClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Blätter (mit Löchern in der Textur)
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutoutMipped(),
                ModBlocks.SIGILLARIA_LEAVES,
                ModBlocks.LEPIDODENDRON_LEAVES,
                ModBlocks.CALAMITES_LEAVES);
        // Setzlinge, Pflanzen, Türen, Falltüren
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(),
                ModBlocks.cutoutBlocks().toArray(new Block[0]));
    }
}
