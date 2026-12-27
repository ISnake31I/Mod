package dev.imperium.client.model;

import dev.imperium.Imperium;
import dev.imperium.entity.FactionWarrior;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.util.Mth;

public final class FactionWarriorModel extends HierarchicalModel<FactionWarrior> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(Imperium.id("faction_warrior"), "main");

    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg;

    public FactionWarriorModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5F, -8.0F, -3.5F, 7.0F, 8.0F, 7.0F),
                PartPose.ZERO);

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4.0F, -6.0F, -2.5F, 8.0F, 11.0F, 5.0F)
                .texOffs(0, 32).addBox(-4.0F, 3.8F, -2.8F, 8.0F, 3.0F, 5.6F),
                PartPose.ZERO);
        body.addOrReplaceChild("breastplate", CubeListBuilder.create()
                .texOffs(88, 32).addBox(-3.0F, -5.0F, -3.15F, 6.0F, 7.0F, 1.0F),
                PartPose.ZERO);

        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-2.0F, -2.3F, -2.0F, 4.0F, 10.0F, 4.0F),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        rightArm.addOrReplaceChild("shoulder", CubeListBuilder.create()
                .texOffs(42, 32).addBox(-2.7F, -2.8F, -2.7F, 5.0F, 4.0F, 5.0F),
                PartPose.ZERO);

        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-2.0F, -2.3F, -2.0F, 4.0F, 10.0F, 4.0F),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        leftArm.addOrReplaceChild("shoulder", CubeListBuilder.create()
                .texOffs(66, 32).addBox(-2.3F, -2.8F, -2.7F, 5.0F, 4.0F, 5.0F),
                PartPose.ZERO);

        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 56).addBox(-2.2F, 0.0F, -2.2F, 4.4F, 10.0F, 4.4F),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(20, 56).addBox(-2.2F, 0.0F, -2.2F, 4.4F, 10.0F, 4.4F),
                PartPose.offset(1.9F, 12.0F, 0.0F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override public ModelPart root() { return this.root; }

    @Override
    public void setupAnim(FactionWarrior entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 1.35F * limbSwingAmount;
        this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 1.35F * limbSwingAmount;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.15F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 1.15F * limbSwingAmount;
        if (entity.isSprinting()) {
            this.rightArm.xRot -= 0.35F;
            this.leftArm.xRot -= 0.35F;
        }
    }
}
