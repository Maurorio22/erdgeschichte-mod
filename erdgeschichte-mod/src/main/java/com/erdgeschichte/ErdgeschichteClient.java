package com.erdgeschichte;

import com.erdgeschichte.client.ArthropleuraModel;
import com.erdgeschichte.client.ArthropleuraRenderer;
import com.erdgeschichte.client.EurypteridModel;
import com.erdgeschichte.client.EurypteridRenderer;
import com.erdgeschichte.client.IchthyostegaModel;
import com.erdgeschichte.client.IchthyostegaRenderer;
import com.erdgeschichte.client.MeganeuraModel;
import com.erdgeschichte.client.MeganeuraRenderer;
import com.erdgeschichte.client.OrthocerasModel;
import com.erdgeschichte.client.OrthocerasRenderer;
import com.erdgeschichte.client.TrilobiteModel;
import com.erdgeschichte.client.TrilobiteRenderer;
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
        EntityModelLayerRegistry.registerModelLayer(TrilobiteModel.LAYER, TrilobiteModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(OrthocerasModel.LAYER, OrthocerasModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.TRILOBITE, TrilobiteRenderer::new);
        EntityRendererRegistry.register(ModEntities.ORTHOCERAS, OrthocerasRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(IchthyostegaModel.LAYER, IchthyostegaModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(EurypteridModel.LAYER, EurypteridModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ICHTHYOSTEGA, IchthyostegaRenderer::new);
        EntityRendererRegistry.register(ModEntities.EURYPTERID, EurypteridRenderer::new);
    }
}
