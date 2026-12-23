package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Orthoceras;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OrthocerasRenderer extends MobRenderer<Orthoceras, OrthocerasModel> {
    private static final ResourceLocation TEXTURE = ErdgeschichteMod.id("textures/entity/orthoceras.png");

    public OrthocerasRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new OrthocerasModel(ctx.bakeLayer(OrthocerasModel.LAYER)), 0.4f);
    }

    @Override
    protected void scale(Orthoceras entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(0.8f, 0.8f, 0.8f);
    }

    @Override
    public ResourceLocation getTextureLocation(Orthoceras entity) {
        return TEXTURE;
    }
}
