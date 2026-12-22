package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Arthropleura;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Gegliederter Körper aus 6 Segmenten mit je einem Beinpaar. */
public class ArthropleuraModel extends HierarchicalModel<Arthropleura> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("arthropleura"), "main");
    private static final int SEGMENTS = 6;
    private static final float LEG_ANGLE = 0.7f;

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart[] segments = new ModelPart[SEGMENTS];
    private final ModelPart[] legsL = new ModelPart[SEGMENTS];
    private final ModelPart[] legsR = new ModelPart[SEGMENTS];

    public ArthropleuraModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        for (int i = 0; i < SEGMENTS; i++) {
            segments[i] = root.getChild("seg" + i);
            legsL[i] = root.getChild("leg_l" + i);
            legsR[i] = root.getChild("leg_r" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();

        r.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-4.0f, -3.0f, -6.0f, 8.0f, 6.0f, 6.0f)
                        .texOffs(0, 28).addBox(-5.0f, 0.0f, -8.0f, 3.0f, 1.0f, 3.0f)
                        .addBox(2.0f, 0.0f, -8.0f, 3.0f, 1.0f, 3.0f),
                PartPose.offset(0.0f, 19.0f, -10.0f));

        for (int i = 0; i < SEGMENTS; i++) {
            float z = -7.5f + i * 5.0f;
            float width = 12.0f - i;
            float half = width / 2.0f;
            r.addOrReplaceChild("seg" + i, CubeListBuilder.create()
                            .texOffs(0, 0).addBox(-half, -3.0f, -2.5f, width, 6.0f, 5.0f),
                    PartPose.offset(0.0f, 18.0f, z));
            r.addOrReplaceChild("leg_r" + i, CubeListBuilder.create()
                            .texOffs(0, 12).addBox(0.0f, -0.5f, -1.0f, 7.0f, 1.0f, 2.0f),
                    PartPose.offsetAndRotation(half - 0.5f, 19.5f, z, 0.0f, 0.0f, LEG_ANGLE));
            r.addOrReplaceChild("leg_l" + i, CubeListBuilder.create()
                            .texOffs(0, 12).addBox(-7.0f, -0.5f, -1.0f, 7.0f, 1.0f, 2.0f),
                    PartPose.offsetAndRotation(-half + 0.5f, 19.5f, z, 0.0f, 0.0f, -LEG_ANGLE));
        }
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Arthropleura entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float amp = Math.min(1.0f, limbSwingAmount * 2.0f);
        head.yRot = netHeadYaw * ((float) Math.PI / 180.0f) * 0.5f;
        for (int i = 0; i < SEGMENTS; i++) {
            float phase = limbSwing * 0.9f + i * 0.9f;
            // Körperwelle
            segments[i].x = Mth.sin(limbSwing * 0.45f + i * 0.6f) * 1.2f * amp;
            // Beine: Schwingen nach vorn/hinten und leichtes Anheben
            float swing = Mth.sin(phase) * 0.45f * amp;
            float lift = Math.max(0.0f, Mth.cos(phase)) * 0.35f * amp;
            legsR[i].yRot = swing;
            legsL[i].yRot = -swing;
            legsR[i].zRot = LEG_ANGLE - lift;
            legsL[i].zRot = -(LEG_ANGLE - lift);
            legsR[i].x = segments[i].x + (12.0f - i) / 2.0f - 0.5f;
            legsL[i].x = segments[i].x - (12.0f - i) / 2.0f + 0.5f;
        }
    }
}
