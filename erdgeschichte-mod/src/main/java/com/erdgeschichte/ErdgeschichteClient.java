package com.erdgeschichte;

import com.erdgeschichte.client.ArthropleuraModel;
import com.erdgeschichte.client.ArthropleuraRenderer;
import com.erdgeschichte.client.BeastModel;
import com.erdgeschichte.client.BeastSpec;
import com.erdgeschichte.client.EurypteridModel;
import com.erdgeschichte.client.EurypteridRenderer;
import com.erdgeschichte.client.IchthyostegaModel;
import com.erdgeschichte.client.IchthyostegaRenderer;
import com.erdgeschichte.client.MeganeuraModel;
import com.erdgeschichte.client.MeganeuraRenderer;
import com.erdgeschichte.client.OrthocerasModel;
import com.erdgeschichte.client.OrthocerasRenderer;
import com.erdgeschichte.client.ScorpionModel;
import com.erdgeschichte.client.SimpleMobRenderer;
import com.erdgeschichte.client.TrilobiteModel;
import com.erdgeschichte.client.TrilobiteRenderer;
import com.erdgeschichte.client.XenacanthusModel;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Block;

public class ErdgeschichteClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Blätter (mit Löchern in der Textur)
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutoutMipped(),
                ModBlocks.leavesBlocks().toArray(new Block[0]));
        // Setzlinge, Pflanzen, Türen, Falltüren, Seelilien
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(),
                ModBlocks.cutoutBlocks().toArray(new Block[0]));

        // Mobs mit eigenen Modellklassen
        EntityModelLayerRegistry.registerModelLayer(ArthropleuraModel.LAYER, ArthropleuraModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ARTHROPLEURA, ArthropleuraRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(MeganeuraModel.LAYER, MeganeuraModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.MEGANEURA, MeganeuraRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(TrilobiteModel.LAYER, TrilobiteModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.TRILOBITE, TrilobiteRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(OrthocerasModel.LAYER, OrthocerasModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ORTHOCERAS, OrthocerasRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(IchthyostegaModel.LAYER, IchthyostegaModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ICHTHYOSTEGA, IchthyostegaRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(EurypteridModel.LAYER, EurypteridModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.EURYPTERID, EurypteridRenderer::new);

        // Skorpion und Süßwasserhai
        EntityModelLayerRegistry.registerModelLayer(ScorpionModel.LAYER, ScorpionModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.PULMONOSCORPIUS, ctx -> new SimpleMobRenderer<>(ctx,
                new ScorpionModel(ctx.bakeLayer(ScorpionModel.LAYER)), 0.5f, 1.2f,
                ErdgeschichteMod.id("textures/entity/pulmonoscorpius.png")));
        EntityModelLayerRegistry.registerModelLayer(XenacanthusModel.LAYER, XenacanthusModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.XENACANTHUS, ctx -> new SimpleMobRenderer<>(ctx,
                new XenacanthusModel(ctx.bakeLayer(XenacanthusModel.LAYER)), 0.4f, 1.0f,
                ErdgeschichteMod.id("textures/entity/xenacanthus.png")));

        // Vierbeiner aus dem parametrischen Baukasten
        beast(ModEntities.HYLONOMUS, BeastSpec.HYLONOMUS);
        beast(ModEntities.DIMETRODON, BeastSpec.DIMETRODON);
        beast(ModEntities.EDAPHOSAURUS, BeastSpec.EDAPHOSAURUS);
        beast(ModEntities.GORGONOPSID, BeastSpec.GORGONOPSID);
        beast(ModEntities.DICYNODONT, BeastSpec.DICYNODONT);
    }

    private static <T extends Mob> void beast(EntityType<T> type, BeastSpec spec) {
        EntityModelLayerRegistry.registerModelLayer(spec.layer(), () -> BeastModel.createBodyLayer(spec));
        EntityRendererRegistry.register(type, ctx -> new SimpleMobRenderer<T, BeastModel<T>>(ctx,
                new BeastModel<T>(ctx.bakeLayer(spec.layer()), spec), spec.shadow(), spec.scale(), spec.texture()));
    }
}
