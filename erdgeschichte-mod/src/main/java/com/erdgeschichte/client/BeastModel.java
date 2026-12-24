package com.erdgeschichte.client;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

/** Parametrisches Vierbeinermodell (Textur 128x96, siehe BeastSpec). */
public class BeastModel<T extends Mob> extends HierarchicalModel<T> {
    private final ModelPart root, head, tail1, tail2, fr, fl, br, bl;

    public BeastModel(ModelPart root, BeastSpec spec) {
        this.root = root;
        this.head = root.getChild("head");
        this.tail1 = spec.tailLen() > 0 ? root.getChild("tail1") : null;
        this.tail2 = spec.tailLen() > 0 ? root.getChild("tail2") : null;
        this.fr = root.getChild("leg_fr");
        this.fl = root.getChild("leg_fl");
        this.br = root.getChild("leg_br");
        this.bl = root.getChild("leg_bl");
    }

    public static LayerDefinition createBodyLayer(BeastSpec s) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        float drop = s.legLen() * Mth.cos(s.splay());
        float bodyBottom = 24.0f - drop;
        float cy = bodyBottom - s.bodyH() / 2.0f;

        r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-s.bodyW() / 2.0f, -s.bodyH() / 2.0f, -s.bodyL() / 2.0f, s.bodyW(), s.bodyH(), s.bodyL()),
                PartPose.offset(0.0f, cy, 0.0f));

        CubeListBuilder headBox = CubeListBuilder.create().texOffs(0, 26)
                .addBox(-s.headW() / 2.0f, -s.headH() / 2.0f, -s.headL(), s.headW(), s.headH(), s.headL())
                .texOffs(60, 26)
                .addBox(-s.headW() / 2.0f + 0.2f, -s.headH() / 2.0f - 1.0f, -s.headL() + 1.0f, 1.0f, 1.0f, 1.0f)
                .addBox(s.headW() / 2.0f - 1.2f, -s.headH() / 2.0f - 1.0f, -s.headL() + 1.0f, 1.0f, 1.0f, 1.0f);
        if (s.tusk() > 0) {
            headBox = headBox.texOffs(74, 26)
                    .addBox(-s.headW() / 2.0f + 0.5f, s.headH() / 2.0f, -s.headL(), 1.0f, s.tusk(), 1.0f)
                    .addBox(s.headW() / 2.0f - 1.5f, s.headH() / 2.0f, -s.headL(), 1.0f, s.tusk(), 1.0f);
        }
        r.addOrReplaceChild("head", headBox, PartPose.offset(0.0f, cy - s.bodyH() * 0.1f, -s.bodyL() / 2.0f));

        if (s.tailLen() > 0) {
            float half = s.tailLen() / 2.0f;
            r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(34, 26).addBox(-1.5f, -1.5f, 0.0f, 3.0f, 3.0f, half),
                    PartPose.offset(0.0f, cy, s.bodyL() / 2.0f));
            r.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(34, 26).addBox(-1.0f, -1.0f, 0.0f, 2.0f, 2.0f, half),
                    PartPose.offset(0.0f, cy, s.bodyL() / 2.0f + half));
        }
        if (s.sailH() > 0) {
            r.addOrReplaceChild("sail", CubeListBuilder.create().texOffs(0, 46)
                            .addBox(-0.5f, -s.sailH(), -s.sailL() / 2.0f, 1.0f, s.sailH(), s.sailL()),
                    PartPose.offset(0.0f, cy - s.bodyH() / 2.0f, 0.0f));
        }

        float lw = s.legW();
        CubeListBuilder leg = CubeListBuilder.create().texOffs(60, 34).addBox(-lw / 2.0f, 0.0f, -lw / 2.0f, lw, s.legLen(), lw);
        float lx = s.bodyW() / 2.0f - lw / 2.0f;
        float zf = -s.bodyL() / 2.0f + lw / 2.0f + 1.0f, zb = s.bodyL() / 2.0f - lw / 2.0f - 1.0f;
        r.addOrReplaceChild("leg_fr", leg, PartPose.offsetAndRotation(lx, bodyBottom, zf, 0.0f, 0.0f, -s.splay()));
        r.addOrReplaceChild("leg_fl", leg, PartPose.offsetAndRotation(-lx, bodyBottom, zf, 0.0f, 0.0f, s.splay()));
        r.addOrReplaceChild("leg_br", leg, PartPose.offsetAndRotation(lx, bodyBottom, zb, 0.0f, 0.0f, -s.splay()));
        r.addOrReplaceChild("leg_bl", leg, PartPose.offsetAndRotation(-lx, bodyBottom, zb, 0.0f, 0.0f, s.splay()));
        return LayerDefinition.create(mesh, 128, 96);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float amp = Math.min(1.0f, limbSwingAmount * 2.0f);
        float swing = Mth.sin(limbSwing * 0.7f) * 0.7f * amp;
        fr.xRot = swing;
        bl.xRot = swing;
        fl.xRot = -swing;
        br.xRot = -swing;
        head.yRot = netHeadYaw * ((float) Math.PI / 180.0f) * 0.6f;
        head.xRot = headPitch * ((float) Math.PI / 180.0f) * 0.6f;
        if (tail1 != null) {
            float sway = Mth.sin(limbSwing * 0.5f) * 0.3f * amp + Mth.sin(ageInTicks * 0.07f) * 0.06f;
            tail1.yRot = sway;
            tail2.yRot = sway * 1.6f;
        }
    }
}
