package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Eurypterid;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Breiter Kopfschild mit Fangarmen, sechs Hinterleibssegmente, Stachel (Telson) und zwei Paddelbeine. */
public class EurypteridModel extends HierarchicalModel<Eurypterid> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("eurypterid"), "main");
    private static final int LEGS = 4;

    private final ModelPart root, paddleR, paddleL;
    private final ModelPart[] legsR = new ModelPart[LEGS];
    private final ModelPart[] legsL = new ModelPart[LEGS];

    public EurypteridModel(ModelPart root) {
        this.root = root;
        this.paddleR = root.getChild("paddle_r");
        this.paddleL = root.getChild("paddle_l");
        for (int i = 0; i < LEGS; i++) {
            legsR[i] = root.getChild("leg_r" + i);
            legsL[i] = root.getChild("leg_l" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float y = 21.0f;
        r.addOrReplaceChild("prosoma", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0f, -1.5f, -4.0f, 8.0f, 3.0f, 4.0f)
                        .texOffs(26, 0).addBox(-2.5f, -2.5f, -3.0f, 1.0f, 1.0f, 1.0f)
                        .addBox(1.5f, -2.5f, -3.0f, 1.0f, 1.0f, 1.0f),
                PartPose.offset(0.0f, y, 0.0f));
        r.addOrReplaceChild("claw_r", CubeListBuilder.create().texOffs(26, 8).addBox(-0.5f, -0.5f, -4.0f, 1.0f, 1.0f, 4.0f),
                PartPose.offset(2.0f, y, -4.0f));
        r.addOrReplaceChild("claw_l", CubeListBuilder.create().texOffs(26, 8).addBox(-0.5f, -0.5f, -4.0f, 1.0f, 1.0f, 4.0f),
                PartPose.offset(-2.0f, y, -4.0f));
        for (int i = 0; i < 6; i++) {
            float w = 7.0f - 0.8f * i;
            r.addOrReplaceChild("seg" + i, CubeListBuilder.create().texOffs(0, 8).addBox(-w / 2.0f, -1.0f, 0.0f, w, 2.0f, 2.0f),
                    PartPose.offset(0.0f, y, i * 2.0f));
        }
        r.addOrReplaceChild("telson", CubeListBuilder.create().texOffs(0, 13).addBox(-0.5f, -0.5f, 0.0f, 1.0f, 1.0f, 5.0f),
                PartPose.offset(0.0f, y, 12.0f));
        r.addOrReplaceChild("paddle_r", CubeListBuilder.create().texOffs(0, 20).addBox(0.0f, -0.5f, -1.5f, 6.0f, 1.0f, 3.0f),
                PartPose.offset(3.5f, y + 0.5f, -1.0f));
        r.addOrReplaceChild("paddle_l", CubeListBuilder.create().texOffs(0, 20).addBox(-6.0f, -0.5f, -1.5f, 6.0f, 1.0f, 3.0f),
                PartPose.offset(-3.5f, y + 0.5f, -1.0f));
        for (int i = 0; i < LEGS; i++) {
            float z = 1.0f + i * 2.0f;
            r.addOrReplaceChild("leg_r" + i, CubeListBuilder.create().texOffs(26, 14).addBox(0.0f, -0.5f, -0.5f, 4.0f, 1.0f, 1.0f),
                    PartPose.offsetAndRotation(3.0f, y + 1.0f, z, 0.0f, 0.0f, 0.6f));
            r.addOrReplaceChild("leg_l" + i, CubeListBuilder.create().texOffs(26, 14).addBox(-4.0f, -0.5f, -0.5f, 4.0f, 1.0f, 1.0f),
                    PartPose.offsetAndRotation(-3.0f, y + 1.0f, z, 0.0f, 0.0f, -0.6f));
        }
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Eurypterid entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float flap = Mth.sin(ageInTicks * 0.35f) * 0.5f;
        paddleR.zRot = flap;
        paddleL.zRot = -flap;
        for (int i = 0; i < LEGS; i++) {
            float s = Mth.sin(ageInTicks * 0.2f + i * 0.9f) * 0.25f;
            legsR[i].yRot = s;
            legsL[i].yRot = -s;
        }
    }
}
