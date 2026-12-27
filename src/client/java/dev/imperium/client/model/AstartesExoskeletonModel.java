package dev.imperium.client.model;

import dev.imperium.Imperium;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.PlayerModel;

public final class AstartesExoskeletonModel {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(Imperium.id("astartes_exoskeleton"), "main");

    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg;

    public AstartesExoskeletonModel(ModelPart root) {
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
        CubeDeformation trim = new CubeDeformation(0.22F);

        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.2F, -8.2F, -4.2F, 8.4F, 8.4F, 8.4F, trim)
                .texOffs(0, 22).addBox(-3.0F, -5.8F, -4.75F, 6.0F, 2.4F, 0.8F),
                PartPose.ZERO);

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-4.2F, -6.4F, -2.7F, 8.4F, 12.4F, 5.4F, trim),
                PartPose.ZERO);
        body.addOrReplaceChild("breastplate", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-4.5F, -5.7F, -3.45F, 9.0F, 5.8F, 1.1F)
                .texOffs(92, 0).addBox(-3.7F, 0.2F, -3.25F, 7.4F, 3.2F, 0.9F),
                PartPose.ZERO);
        body.addOrReplaceChild("backpack", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-4.0F, -5.2F, 2.4F, 8.0F, 9.0F, 3.6F),
                PartPose.ZERO);
        body.addOrReplaceChild("power_core", CubeListBuilder.create()
                .texOffs(28, 30).addBox(-1.2F, -2.3F, -4.1F, 2.4F, 2.4F, 1.2F),
                PartPose.ZERO);

        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(36, 30).addBox(-2.25F, -2.5F, -2.55F, 4.5F, 12.0F, 5.1F, trim),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        rightArm.addOrReplaceChild("pauldron", CubeListBuilder.create()
                .texOffs(68, 30).addBox(-3.6F, -3.2F, -3.25F, 6.2F, 4.6F, 6.5F),
                PartPose.ZERO);
        rightArm.addOrReplaceChild("forearm_plate", CubeListBuilder.create()
                .texOffs(96, 30).addBox(-2.5F, 5.4F, -3.05F, 5.0F, 4.2F, 5.8F),
                PartPose.ZERO);

        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(36, 30).addBox(-2.25F, -2.5F, -2.55F, 4.5F, 12.0F, 5.1F, trim),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        leftArm.addOrReplaceChild("pauldron", CubeListBuilder.create()
                .texOffs(68, 30).addBox(-2.6F, -3.2F, -3.25F, 6.2F, 4.6F, 6.5F),
                PartPose.ZERO);
        leftArm.addOrReplaceChild("forearm_plate", CubeListBuilder.create()
                .texOffs(96, 30).addBox(-2.5F, 5.4F, -3.05F, 5.0F, 4.2F, 5.8F),
                PartPose.ZERO);

        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-2.4F, 0.0F, -2.6F, 4.8F, 12.0F, 5.2F, trim),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        rightLeg.addOrReplaceChild("greave", CubeListBuilder.create()
                .texOffs(80, 86).addBox(-2.25F, 3.0F, -3.35F, 4.5F, 6.5F, 1.0F)
                .texOffs(112, 86).addBox(-2.0F, 2.0F, -3.52F, 4.0F, 2.5F, 0.7F),
                PartPose.ZERO);
        rightLeg.addOrReplaceChild("boot", CubeListBuilder.create()
                .texOffs(64, 58).addBox(-2.5F, 9.0F, -3.7F, 5.0F, 3.0F, 7.0F),
                PartPose.ZERO);

        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(32, 58).addBox(-2.4F, 0.0F, -2.6F, 4.8F, 12.0F, 5.2F, trim),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        leftLeg.addOrReplaceChild("greave", CubeListBuilder.create()
                .texOffs(80, 86).addBox(-2.25F, 3.0F, -3.35F, 4.5F, 6.5F, 1.0F),
                PartPose.ZERO);
        leftLeg.addOrReplaceChild("boot", CubeListBuilder.create()
                .texOffs(90, 58).addBox(-2.5F, 9.0F, -3.7F, 5.0F, 3.0F, 7.0F),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 128);
    }

    public void copyAnimationFrom(PlayerModel<?> player) {
        this.head.copyFrom(player.head);
        this.body.copyFrom(player.body);
        this.rightArm.copyFrom(player.rightArm);
        this.leftArm.copyFrom(player.leftArm);
        this.rightLeg.copyFrom(player.rightLeg);
        this.leftLeg.copyFrom(player.leftLeg);
    }

    public void render(com.mojang.blaze3d.vertex.PoseStack poseStack,
                       com.mojang.blaze3d.vertex.VertexConsumer consumer,
                       int packedLight, int packedOverlay) {
        this.root.render(poseStack, consumer, packedLight, packedOverlay);
    }
}
