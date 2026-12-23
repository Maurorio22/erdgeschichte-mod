package com.erdgeschichte.client;

import com.erdgeschichte.ErdgeschichteMod;
import com.erdgeschichte.entity.Meganeura;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Riesenlibelle: Kopf mit großen Augen, Brust, langer Hinterleib, zwei Flügelpaare. */
public class MeganeuraModel extends HierarchicalModel<Meganeura> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ErdgeschichteMod.id("meganeura"), "main");

    private final ModelPart root;
    private final ModelPart abdomen;
    private final ModelPart foreR, foreL, hindR, hindL;

    public MeganeuraModel(ModelPart root) {
        this.root = root;
        this.abdomen = root.getChild("abdomen");
        this.foreR = root.getChild("fore_r");
        this.foreL = root.getChild("fore_l");
        this.hindR = root.getChild("hind_r");
        this.hindL = root.getChild("hind_l");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float y = 20.0f;

        r.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.0f, -2.0f, -3.0f, 4.0f, 4.0f, 3.0f),
                PartPose.offset(0.0f, y, 0.0f));
        r.addOrReplaceChild("eye_l", CubeListBuilder.create()
                        .texOffs(16, 0).addBox(-4.0f, -2.5f, -3.0f, 2.0f, 3.0f, 2.0f),
                PartPose.offset(0.0f, y, 0.0f));
        r.addOrReplaceChild("eye_r", CubeListBuilder.create()
                        .texOffs(16, 0).addBox(2.0f, -2.5f, -3.0f, 2.0f, 3.0f, 2.0f),
                PartPose.offset(0.0f, y, 0.0f));
        r.addOrReplaceChild("thorax", CubeListBuilder.create()
                        .texOffs(0, 8).addBox(-2.5f, -2.5f, 0.0f, 5.0f, 5.0f, 5.0f),
                PartPose.offset(0.0f, y, 0.0f));
        r.addOrReplaceChild("abdomen", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-1.0f, -1.0f, 5.0f, 2.0f, 2.0f, 14.0f),
                PartPose.offset(0.0f, y, 0.0f));

        // Flügel: Gelenk an der Oberseite der Brust
        float wy = y - 2.0f;
        r.addOrReplaceChild("fore_r", CubeListBuilder.create()
                        .texOffs(0, 19).addBox(0.0f, 0.0f, -2.0f, 11.0f, 1.0f, 4.0f),
                PartPose.offset(2.0f, wy, 1.5f));
        r.addOrReplaceChild("fore_l", CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-11.0f, 0.0f, -2.0f, 11.0f, 1.0f, 4.0f),
                PartPose.offset(-2.0f, wy, 1.5f));
        r.addOrReplaceChild("hind_r", CubeListBuilder.create()
                        .texOffs(0, 19).addBox(0.0f, 0.0f, -2.0f, 11.0f, 1.0f, 4.0f),
                PartPose.offset(2.0f, wy + 0.2f, 4.0f));
        r.addOrReplaceChild("hind_l", CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-11.0f, 0.0f, -2.0f, 11.0f, 1.0f, 4.0f),
                PartPose.offset(-2.0f, wy + 0.2f, 4.0f));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Meganeura entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float fore = Mth.sin(ageInTicks * 2.2f) * 0.7f;
        float hind = Mth.sin(ageInTicks * 2.2f + 1.6f) * 0.7f;
        foreR.zRot = fore;
        foreL.zRot = -fore;
        hindR.zRot = hind;
        hindL.zRot = -hind;
        abdomen.xRot = Mth.sin(ageInTicks * 0.2f) * 0.06f;
    }
}
