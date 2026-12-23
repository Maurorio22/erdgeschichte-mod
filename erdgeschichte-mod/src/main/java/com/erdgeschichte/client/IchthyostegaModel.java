package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Ichthyostega;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Gedrungener Körper, flacher Kopf, vier abgespreizte Beine und ein langer Ruderschwanz. */
public class IchthyostegaModel extends HierarchicalModel<Ichthyostega> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("ichthyostega"), "main");

    private final ModelPart root, head, tail, frontRight, frontLeft, backRight, backLeft;

    public IchthyostegaModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.tail = root.getChild("tail");
        this.frontRight = root.getChild("front_right");
        this.frontLeft = root.getChild("front_left");
        this.backRight = root.getChild("back_right");
        this.backLeft = root.getChild("back_left");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float y = 19.0f;
        r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0f, -2.0f, -5.0f, 6.0f, 4.0f, 10.0f),
                PartPose.offset(0.0f, y, 0.0f));
        r.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.5f, -1.5f, -5.0f, 5.0f, 3.0f, 5.0f)
                        .texOffs(26, 16).addBox(-2.5f, -2.5f, -4.0f, 1.0f, 1.0f, 1.0f)
                        .addBox(1.5f, -2.5f, -4.0f, 1.0f, 1.0f, 1.0f),
                PartPose.offset(0.0f, y, -5.0f));
        r.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 26).addBox(-1.5f, -1.5f, 0.0f, 3.0f, 3.0f, 8.0f),
                PartPose.offset(0.0f, y + 0.5f, 5.0f));
        CubeListBuilder leg = CubeListBuilder.create().texOffs(0, 40).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 4.0f, 2.0f);
        r.addOrReplaceChild("front_right", leg, PartPose.offsetAndRotation(3.5f, y + 1.0f, -3.0f, 0.0f, 0.0f, -0.5f));
        r.addOrReplaceChild("front_left", leg, PartPose.offsetAndRotation(-3.5f, y + 1.0f, -3.0f, 0.0f, 0.0f, 0.5f));
        r.addOrReplaceChild("back_right", leg, PartPose.offsetAndRotation(3.5f, y + 1.0f, 3.0f, 0.0f, 0.0f, -0.5f));
        r.addOrReplaceChild("back_left", leg, PartPose.offsetAndRotation(-3.5f, y + 1.0f, 3.0f, 0.0f, 0.0f, 0.5f));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Ichthyostega entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float amp = Math.min(1.0f, limbSwingAmount * 2.0f);
        float swing = Mth.sin(limbSwing * 0.8f) * 0.8f * amp;
        frontRight.xRot = swing;
        backLeft.xRot = swing;
        frontLeft.xRot = -swing;
        backRight.xRot = -swing;
        tail.yRot = Mth.sin(limbSwing * 0.6f) * 0.35f * amp + Mth.sin(ageInTicks * 0.08f) * 0.08f;
        head.yRot = netHeadYaw * ((float) Math.PI / 180.0f) * 0.5f;
    }
}
