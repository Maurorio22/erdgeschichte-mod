package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Trilobite;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Kopfschild, vier Rumpfsegmente, Schwanzschild und vier Beinpaare. */
public class TrilobiteModel extends HierarchicalModel<Trilobite> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("trilobite"), "main");
    private static final float LEG_ANGLE = 0.8f;

    private final ModelPart root;
    private final ModelPart[] legsL = new ModelPart[4];
    private final ModelPart[] legsR = new ModelPart[4];

    public TrilobiteModel(ModelPart root) {
        this.root = root;
        for (int i = 0; i < 4; i++) {
            legsL[i] = root.getChild("leg_l" + i);
            legsR[i] = root.getChild("leg_r" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float y = 22.0f;
        r.addOrReplaceChild("cephalon", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0f, -1.0f, -4.0f, 8.0f, 2.0f, 4.0f)
                        .texOffs(0, 20).addBox(-3.0f, -2.0f, -3.0f, 1.0f, 1.0f, 1.0f)
                        .addBox(2.0f, -2.0f, -3.0f, 1.0f, 1.0f, 1.0f),
                PartPose.offset(0.0f, y, 0.0f));
        for (int i = 0; i < 4; i++) {
            float w = 7.0f - 0.5f * i;
            r.addOrReplaceChild("seg" + i, CubeListBuilder.create()
                            .texOffs(0, 8).addBox(-w / 2.0f, -1.0f, 0.0f, w, 2.0f, 2.0f),
                    PartPose.offset(0.0f, y, i * 2.0f));
            float z = i * 2.0f + 1.0f;
            r.addOrReplaceChild("leg_r" + i, CubeListBuilder.create()
                            .texOffs(0, 24).addBox(0.0f, -0.5f, -0.5f, 3.0f, 1.0f, 1.0f),
                    PartPose.offsetAndRotation(w / 2.0f - 0.5f, y + 0.8f, z, 0.0f, 0.0f, LEG_ANGLE));
            r.addOrReplaceChild("leg_l" + i, CubeListBuilder.create()
                            .texOffs(0, 24).addBox(-3.0f, -0.5f, -0.5f, 3.0f, 1.0f, 1.0f),
                    PartPose.offsetAndRotation(-w / 2.0f + 0.5f, y + 0.8f, z, 0.0f, 0.0f, -LEG_ANGLE));
        }
        r.addOrReplaceChild("pygidium", CubeListBuilder.create()
                        .texOffs(0, 14).addBox(-2.5f, -1.0f, 0.0f, 5.0f, 2.0f, 3.0f),
                PartPose.offset(0.0f, y, 8.0f));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Trilobite entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float amp = Math.min(1.0f, limbSwingAmount * 3.0f);
        for (int i = 0; i < 4; i++) {
            float phase = limbSwing * 1.2f + i * 0.8f;
            float swing = Mth.sin(phase) * 0.5f * amp + Mth.sin(ageInTicks * 0.15f + i) * 0.04f;
            legsR[i].yRot = swing;
            legsL[i].yRot = -swing;
        }
    }
}
