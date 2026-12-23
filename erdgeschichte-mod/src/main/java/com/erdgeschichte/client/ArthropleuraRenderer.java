package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Arthropleura;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ArthropleuraRenderer extends MobRenderer<Arthropleura, ArthropleuraModel> {
    private static final ResourceLocation TEXTURE = ErdgeschichteMod.id("textures/entity/arthropleura.png");

    public ArthropleuraRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new ArthropleuraModel(ctx.bakeLayer(ArthropleuraModel.LAYER)), 0.9f);
    }

    @Override
    protected void scale(Arthropleura entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(1.4f, 1.4f, 1.4f);
    }

    @Override
    public ResourceLocation getTextureLocation(Arthropleura entity) {
        return TEXTURE;
    }
}
