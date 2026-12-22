package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Meganeura;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MeganeuraRenderer extends MobRenderer<Meganeura, MeganeuraModel> {
    private static final ResourceLocation TEXTURE = ErdgeschichteMod.id("textures/entity/meganeura.png");

    public MeganeuraRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new MeganeuraModel(ctx.bakeLayer(MeganeuraModel.LAYER)), 0.25f);
    }

    @Override
    public ResourceLocation getTextureLocation(Meganeura entity) {
        return TEXTURE;
    }
}
