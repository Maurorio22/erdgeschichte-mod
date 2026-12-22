package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Trilobite;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class TrilobiteRenderer extends MobRenderer<Trilobite, TrilobiteModel> {
    private static final ResourceLocation TEXTURE = ErdgeschichteMod.id("textures/entity/trilobite.png");

    public TrilobiteRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new TrilobiteModel(ctx.bakeLayer(TrilobiteModel.LAYER)), 0.3f);
    }

    @Override
    protected void scale(Trilobite entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(0.9f, 0.9f, 0.9f);
    }

    @Override
    public ResourceLocation getTextureLocation(Trilobite entity) {
        return TEXTURE;
    }
}
