package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Orthoceras;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Gerades Kegelgehäuse (spitz nach hinten), vorn Kopf mit Augen und sechs Tentakeln. */
public class OrthocerasModel extends HierarchicalModel<Orthoceras> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("orthoceras"), "main");
    private static final int TENTACLES = 6;
    private static final float[][] TENT_POS = {{-1.5f, -1.5f}, {1.5f, -1.5f}, {-2.0f, 0.5f}, {2.0f, 0.5f}, {-1.0f, 2.0f}, {1.0f, 2.0f}};

    private final ModelPart root;
    private final ModelPart[] tentacles = new ModelPart[TENTACLES];

    public OrthocerasModel(ModelPart root) {
        this.root = root;
        for (int i = 0; i < TENTACLES; i++) tentacles[i] = root.getChild("tent" + i);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float y = 20.0f;
        for (int i = 0; i < 5; i++) {
            float w = 8.0f - 1.4f * i;
            r.addOrReplaceChild("shell" + i, CubeListBuilder.create()
                            .texOffs(0, 0).addBox(-w / 2.0f, -w / 2.0f, 0.0f, w, w, 5.0f),
                    PartPose.offset(0.0f, y, i * 5.0f));
        }
        r.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(26, 0).addBox(-2.5f, -2.0f, -3.0f, 5.0f, 4.0f, 3.0f)
                        .texOffs(44, 8).addBox(-4.0f, -1.5f, -2.5f, 1.5f, 1.5f, 1.5f)
                        .addBox(2.5f, -1.5f, -2.5f, 1.5f, 1.5f, 1.5f),
                PartPose.offset(0.0f, y, 0.0f));
        for (int i = 0; i < TENTACLES; i++) {
            r.addOrReplaceChild("tent" + i, CubeListBuilder.create()
                            .texOffs(26, 8).addBox(-0.5f, -0.5f, -5.0f, 1.0f, 1.0f, 5.0f),
                    PartPose.offset(TENT_POS[i][0], y + TENT_POS[i][1], -3.0f));
        }
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Orthoceras entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        for (int i = 0; i < TENTACLES; i++) {
            tentacles[i].xRot = Mth.sin(ageInTicks * 0.25f + i * 0.9f) * 0.25f;
            tentacles[i].yRot = Mth.cos(ageInTicks * 0.2f + i * 1.3f) * 0.12f;
        }
    }
}
