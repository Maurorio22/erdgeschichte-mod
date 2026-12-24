package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Pulmonoscorpius;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Riesenskorpion: flacher Körper, über den Rücken gebogener Schwanz mit Stachel, zwei Scheren, vier Beinpaare. */
public class ScorpionModel extends HierarchicalModel<Pulmonoscorpius> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("pulmonoscorpius"), "main");
    private static final int LEGS = 4;

    private final ModelPart root, tail1, tail2, tail3, tail4, armR, armL;
    private final ModelPart[] legsR = new ModelPart[LEGS];
    private final ModelPart[] legsL = new ModelPart[LEGS];

    public ScorpionModel(ModelPart root) {
        this.root = root;
        ModelPart body = root.getChild("body");
        this.tail1 = body.getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
        this.tail4 = tail3.getChild("tail4");
        this.armR = body.getChild("arm_r");
        this.armL = body.getChild("arm_l");
        for (int i = 0; i < LEGS; i++) {
            legsR[i] = body.getChild("leg_r" + i);
            legsL[i] = body.getChild("leg_l" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float y = 21.0f;
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.0f, -1.5f, 0.0f, 6.0f, 3.0f, 7.0f)
                        .texOffs(0, 12).addBox(-4.0f, -1.5f, -5.0f, 8.0f, 3.0f, 5.0f),
                PartPose.offset(0.0f, y, 0.0f));
        CubeListBuilder seg = CubeListBuilder.create().texOffs(0, 24).addBox(-1.0f, -1.0f, 0.0f, 2.0f, 2.0f, 3.0f);
        PartDefinition t1 = body.addOrReplaceChild("tail1", seg, PartPose.offsetAndRotation(0.0f, 0.0f, 7.0f, -0.5f, 0.0f, 0.0f));
        PartDefinition t2 = t1.addOrReplaceChild("tail2", seg, PartPose.offsetAndRotation(0.0f, 0.0f, 3.0f, -0.6f, 0.0f, 0.0f));
        PartDefinition t3 = t2.addOrReplaceChild("tail3", seg, PartPose.offsetAndRotation(0.0f, 0.0f, 3.0f, -0.6f, 0.0f, 0.0f));
        PartDefinition t4 = t3.addOrReplaceChild("tail4", seg, PartPose.offsetAndRotation(0.0f, 0.0f, 3.0f, -0.7f, 0.0f, 0.0f));
        t4.addOrReplaceChild("stinger", CubeListBuilder.create().texOffs(14, 24).addBox(-0.5f, -0.5f, 0.0f, 1.0f, 1.0f, 3.0f),
                PartPose.offsetAndRotation(0.0f, 0.0f, 3.0f, -0.8f, 0.0f, 0.0f));

        CubeListBuilder arm = CubeListBuilder.create().texOffs(28, 0).addBox(-0.5f, -0.5f, -4.0f, 1.0f, 1.0f, 4.0f);
        CubeListBuilder pincer = CubeListBuilder.create().texOffs(28, 8).addBox(-1.0f, -0.5f, -3.0f, 2.0f, 1.0f, 3.0f);
        PartDefinition ar = body.addOrReplaceChild("arm_r", arm, PartPose.offsetAndRotation(3.0f, 0.0f, -5.0f, 0.0f, -0.4f, 0.0f));
        ar.addOrReplaceChild("pincer_r", pincer, PartPose.offset(0.0f, 0.0f, -4.0f));
        PartDefinition al = body.addOrReplaceChild("arm_l", arm, PartPose.offsetAndRotation(-3.0f, 0.0f, -5.0f, 0.0f, 0.4f, 0.0f));
        al.addOrReplaceChild("pincer_l", pincer, PartPose.offset(0.0f, 0.0f, -4.0f));

        for (int i = 0; i < LEGS; i++) {
            float z = -3.0f + i * 2.2f;
            body.addOrReplaceChild("leg_r" + i, CubeListBuilder.create().texOffs(28, 14).addBox(0.0f, -0.5f, -0.5f, 4.0f, 1.0f, 1.0f),
                    PartPose.offsetAndRotation(3.5f, 1.0f, z, 0.0f, 0.0f, 0.8f));
            body.addOrReplaceChild("leg_l" + i, CubeListBuilder.create().texOffs(28, 14).addBox(-4.0f, -0.5f, -0.5f, 4.0f, 1.0f, 1.0f),
                    PartPose.offsetAndRotation(-3.5f, 1.0f, z, 0.0f, 0.0f, -0.8f));
        }
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Pulmonoscorpius entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float amp = Math.min(1.0f, limbSwingAmount * 2.0f);
        for (int i = 0; i < LEGS; i++) {
            float s = Mth.sin(limbSwing * 1.1f + i * 1.3f) * 0.45f * amp;
            legsR[i].yRot = s;
            legsL[i].yRot = -s;
        }
        float wag = Mth.sin(ageInTicks * 0.12f) * 0.06f;
        tail1.xRot = -0.5f + wag;
        tail2.xRot = -0.6f + wag;
        tail3.xRot = -0.6f + wag * 1.3f;
        tail4.xRot = -0.7f + wag * 1.6f;
        armR.yRot = -0.4f + Mth.sin(ageInTicks * 0.1f) * 0.1f;
        armL.yRot = 0.4f - Mth.sin(ageInTicks * 0.1f) * 0.1f;
    }
}
