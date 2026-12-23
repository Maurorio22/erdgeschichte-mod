package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Ichthyostega;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class IchthyostegaRenderer extends MobRenderer<Ichthyostega, IchthyostegaModel> {
    private static final ResourceLocation TEXTURE = ErdgeschichteMod.id("textures/entity/ichthyostega.png");

    public IchthyostegaRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new IchthyostegaModel(ctx.bakeLayer(IchthyostegaModel.LAYER)), 0.4f);
    }

    @Override
    public ResourceLocation getTextureLocation(Ichthyostega entity) {
        return TEXTURE;
    }
}
