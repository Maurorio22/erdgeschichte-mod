package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Eurypterid;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class EurypteridRenderer extends MobRenderer<Eurypterid, EurypteridModel> {
    private static final ResourceLocation TEXTURE = ErdgeschichteMod.id("textures/entity/eurypterid.png");

    public EurypteridRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new EurypteridModel(ctx.bakeLayer(EurypteridModel.LAYER)), 0.4f);
    }

    @Override
    protected void scale(Eurypterid entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(0.9f, 0.9f, 0.9f);
    }

    @Override
    public ResourceLocation getTextureLocation(Eurypterid entity) {
        return TEXTURE;
    }
}
