package dev.imperium.client.model;

import dev.imperium.Imperium;
import dev.imperium.entity.Hormagaunt;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.util.Mth;

public class HormagauntModel extends HierarchicalModel< Hormagaunt > {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(Imperium.id("hormagaunt"), "main");

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart thorax;
    private final ModelPart leftScythe;
    private final ModelPart rightScythe;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart tail;

    public HormagauntModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.thorax = root.getChild("thorax");
        this.leftScythe = root.getChild("left_scythe");
        this.rightScythe = root.getChild("right_scythe");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 9.0F)
                .texOffs(32, 0).addBox(-2.5F, -5.0F, -3.5F, 5.0F, 2.5F, 6.0F)
                .texOffs(0, 18).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 7.0F, -4.0F));

        root.addOrReplaceChild("thorax", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-4.0F, -3.5F, -5.0F, 8.0F, 8.0F, 12.0F)
                .texOffs(40, 20).addBox(-4.5F, -5.0F, -4.0F, 9.0F, 3.0F, 9.0F)
                .texOffs(0, 50).addBox(-3.0F, 2.5F, -2.0F, 6.0F, 4.0F, 7.0F),
                PartPose.offset(0.0F, 13.0F, 1.0F));

        root.addOrReplaceChild("left_scythe", CubeListBuilder.create()
                .texOffs(40, 34).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 8.0F, 3.0F)
                .texOffs(48, 45).addBox(-1.0F, 4.0F, -4.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offsetAndRotation(5.5F, 10.0F, -1.0F, 0.0F, 0.0F, -0.5F));
        root.addOrReplaceChild("right_scythe", CubeListBuilder.create()
                .texOffs(40, 34).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 8.0F, 3.0F)
                .texOffs(48, 45).addBox(-1.0F, 4.0F, -4.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offsetAndRotation(-5.5F, 10.0F, -1.0F, 0.0F, 0.0F, 0.5F));

        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 42).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                .texOffs(16, 48).addBox(-2.5F, 6.0F, -4.0F, 5.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(3.0F, 18.0F, 3.0F, -0.35F, 0.0F, -0.2F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 42).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                .texOffs(16, 48).addBox(-2.5F, 6.0F, -4.0F, 5.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(-3.0F, 18.0F, 3.0F, -0.35F, 0.0F, 0.2F));

        root.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(24, 50).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 11.0F)
                .texOffs(52, 0).addBox(-1.0F, -1.0F, 8.0F, 2.0F, 2.0F, 5.0F),
                PartPose.offset(0.0F, 16.0F, 6.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(Hormagaunt entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.9F) * 1.35F * limbSwingAmount;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.9F + Mth.PI) * 1.35F * limbSwingAmount;
        this.leftScythe.xRot = Mth.cos(limbSwing * 0.7F + Mth.PI) * 0.7F * limbSwingAmount;
        this.rightScythe.xRot = Mth.cos(limbSwing * 0.7F) * 0.7F * limbSwingAmount;
        this.tail.xRot = 0.14F + Mth.sin(ageInTicks * 0.15F) * 0.16F;
        this.tail.yRot = Mth.sin(ageInTicks * 0.12F) * 0.15F;
        if (entity.getDeltaMovement().horizontalDistanceSqr() > 0.025D) {
            this.thorax.xRot = -0.12F;
        } else {
            this.thorax.xRot = 0.0F;
        }
    }
}
