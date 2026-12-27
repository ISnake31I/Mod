package dev.imperium.client.model;

import dev.imperium.Imperium;
import dev.imperium.entity.OrkBoy;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.util.Mth;

public class OrkBoyModel extends HierarchicalModel<OrkBoy> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(Imperium.id("ork_boy"), "main");

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart torso;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public OrkBoyModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.torso = root.getChild("torso");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5F, -4.5F, -4.0F, 9.0F, 9.0F, 8.0F)
                .texOffs(38, 0).addBox(-5.5F, -1.0F, -1.0F, 1.5F, 3.0F, 2.0F)
                .texOffs(46, 0).addBox(4.0F, -1.0F, -1.0F, 1.5F, 3.0F, 2.0F)
                .texOffs(54, 0).addBox(-3.0F, 1.5F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(78, 0).addBox(-2.2F, 1.0F, -5.8F, 1.0F, 3.0F, 1.0F)
                .texOffs(85, 0).addBox(1.2F, 1.0F, -5.8F, 1.0F, 3.0F, 1.0F)
                .texOffs(92, 0).addBox(-2.0F, -6.0F, -1.5F, 4.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 4.5F, 0.0F));

        PartDefinition torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-5.5F, -6.0F, -3.0F, 11.0F, 13.0F, 6.0F)
                .texOffs(38, 28).addBox(-6.0F, 2.0F, -3.5F, 12.0F, 4.0F, 7.0F)
                .texOffs(80, 28).addBox(-3.5F, -5.0F, -4.0F, 7.0F, 5.0F, 1.0F),
                PartPose.offset(0.0F, 13.0F, 0.0F));
        torso.addOrReplaceChild("chest_glyph", CubeListBuilder.create()
                .texOffs(80, 28).addBox(-3.5F, -5.0F, -4.05F, 7.0F, 5.0F, 0.6F),
                PartPose.ZERO);

        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 56).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 12.0F, 5.0F),
                PartPose.offset(-7.0F, 10.5F, 0.0F));
        rightArm.addOrReplaceChild("shoulder", CubeListBuilder.create()
                .texOffs(48, 56).addBox(-3.3F, -3.0F, -3.2F, 6.0F, 4.5F, 6.0F),
                PartPose.ZERO);
        rightArm.addOrReplaceChild("forearm", CubeListBuilder.create()
                .texOffs(104, 56).addBox(-2.2F, 6.0F, -2.9F, 4.5F, 4.0F, 5.0F),
                PartPose.ZERO);

        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(24, 56).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 12.0F, 5.0F),
                PartPose.offset(7.0F, 10.5F, 0.0F));
        leftArm.addOrReplaceChild("shoulder", CubeListBuilder.create()
                .texOffs(76, 56).addBox(-2.7F, -3.0F, -3.2F, 6.0F, 4.5F, 6.0F),
                PartPose.ZERO);
        leftArm.addOrReplaceChild("forearm", CubeListBuilder.create()
                .texOffs(104, 56).addBox(-2.2F, 6.0F, -2.9F, 4.5F, 4.0F, 5.0F),
                PartPose.ZERO);

        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 84).addBox(-2.5F, 0.0F, -2.7F, 5.0F, 11.0F, 5.4F)
                .texOffs(48, 84).addBox(-3.0F, 7.0F, -3.2F, 6.0F, 4.5F, 6.0F),
                PartPose.offset(-3.0F, 21.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(24, 84).addBox(-2.5F, 0.0F, -2.7F, 5.0F, 11.0F, 5.4F)
                .texOffs(76, 84).addBox(-3.0F, 7.0F, -3.2F, 6.0F, 4.5F, 6.0F),
                PartPose.offset(3.0F, 21.0F, 0.0F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override public ModelPart root() { return this.root; }

    @Override
    public void setupAnim(OrkBoy entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        float stride = entity.isSprinting() ? 1.85F : 1.45F;
        this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * stride * limbSwingAmount;
        this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * stride * limbSwingAmount;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.2F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 1.2F * limbSwingAmount;
        this.torso.yRot = Mth.sin(ageInTicks * 0.08F) * 0.025F;
    }
}
