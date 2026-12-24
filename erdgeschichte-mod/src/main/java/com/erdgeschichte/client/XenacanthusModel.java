package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Xenacanthus;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Aalförmiger Süßwasserhai mit Nackenstachel, langer Rückenflosse und senkrechter Schwanzflosse. */
public class XenacanthusModel extends HierarchicalModel<Xenacanthus> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("xenacanthus"), "main");

    private final ModelPart root, seg1, seg2, seg3;

    public XenacanthusModel(ModelPart root) {
        this.root = root;
        this.seg1 = root.getChild("seg1");
        this.seg2 = seg1.getChild("seg2");
        this.seg3 = seg2.getChild("seg3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float y = 21.0f;
        r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0f, -1.5f, -4.0f, 4.0f, 3.0f, 4.0f),
                PartPose.offset(0.0f, y, 0.0f));
        r.addOrReplaceChild("spine", CubeListBuilder.create().texOffs(20, 0).addBox(-0.5f, -0.5f, 0.0f, 1.0f, 1.0f, 6.0f),
                PartPose.offsetAndRotation(0.0f, y - 1.5f, -1.0f, 0.6f, 0.0f, 0.0f));
        PartDefinition s1 = r.addOrReplaceChild("seg1", CubeListBuilder.create()
                        .texOffs(0, 8).addBox(-2.0f, -1.5f, 0.0f, 4.0f, 3.0f, 5.0f)
                        .texOffs(36, 0).addBox(-0.5f, -3.5f, 0.5f, 1.0f, 2.0f, 9.0f),
                PartPose.offset(0.0f, y, 0.0f));
        s1.addOrReplaceChild("fin_r", CubeListBuilder.create().texOffs(36, 12).addBox(0.0f, -0.5f, -1.0f, 4.0f, 1.0f, 2.0f),
                PartPose.offsetAndRotation(2.0f, 1.0f, 1.5f, 0.0f, 0.0f, 0.5f));
        s1.addOrReplaceChild("fin_l", CubeListBuilder.create().texOffs(36, 12).addBox(-4.0f, -0.5f, -1.0f, 4.0f, 1.0f, 2.0f),
                PartPose.offsetAndRotation(-2.0f, 1.0f, 1.5f, 0.0f, 0.0f, -0.5f));
        PartDefinition s2 = s1.addOrReplaceChild("seg2", CubeListBuilder.create().texOffs(0, 17).addBox(-1.5f, -1.25f, 0.0f, 3.0f, 2.5f, 5.0f),
                PartPose.offset(0.0f, 0.0f, 5.0f));
        PartDefinition s3 = s2.addOrReplaceChild("seg3", CubeListBuilder.create().texOffs(20, 10).addBox(-1.0f, -1.0f, 0.0f, 2.0f, 2.0f, 5.0f),
                PartPose.offset(0.0f, 0.0f, 5.0f));
        s3.addOrReplaceChild("tailfin", CubeListBuilder.create().texOffs(20, 18).addBox(-0.5f, -3.0f, 0.0f, 1.0f, 6.0f, 4.0f),
                PartPose.offset(0.0f, 0.0f, 5.0f));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Xenacanthus entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        seg1.yRot = Mth.sin(ageInTicks * 0.3f) * 0.15f;
        seg2.yRot = Mth.sin(ageInTicks * 0.3f - 0.8f) * 0.25f;
        seg3.yRot = Mth.sin(ageInTicks * 0.3f - 1.6f) * 0.35f;
    }
}
