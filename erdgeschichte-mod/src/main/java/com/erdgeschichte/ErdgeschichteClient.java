package com.erdgeschichte;

import com.erdgeschichte.client.ArthropleuraModel;
import com.erdgeschichte.client.ArthropleuraRenderer;
import com.erdgeschichte.client.MeganeuraModel;
import com.erdgeschichte.client.MeganeuraRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;

public class ErdgeschichteClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Blätter (mit Löchern in der Textur)
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutoutMipped(),
                ModBlocks.leavesBlocks().toArray(new Block[0]));
        // Setzlinge, Pflanzen, Türen, Falltüren
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(),
                ModBlocks.cutoutBlocks().toArray(new Block[0]));

        // Mobs
        EntityModelLayerRegistry.registerModelLayer(ArthropleuraModel.LAYER, ArthropleuraModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(MeganeuraModel.LAYER, MeganeuraModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ARTHROPLEURA, ArthropleuraRenderer::new);
        EntityRendererRegistry.register(ModEntities.MEGANEURA, MeganeuraRenderer::new);
    }
}
