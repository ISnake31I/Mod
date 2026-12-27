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

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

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
        CubeDeformation bulk = new CubeDeformation(0.9F);

        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 9.0F, 9.0F, bulk)
                .texOffs(0, 20).addBox(-3.2F, -5.8F, -5.45F, 6.4F, 2.8F, 1.0F)
                .texOffs(18, 20).addBox(-1.7F, -9.8F, -2.0F, 3.4F, 1.8F, 4.0F),
                PartPose.ZERO);

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-4.9F, -6.5F, -2.9F, 9.8F, 13.0F, 5.8F, bulk)
                .texOffs(32, 30).addBox(-4.6F, -5.6F, -3.8F, 9.2F, 6.5F, 1.3F)
                .texOffs(56, 30).addBox(-3.7F, 1.5F, -3.4F, 7.4F, 4.0F, 1.0F),
                PartPose.ZERO);
        body.addOrReplaceChild("backpack", CubeListBuilder.create()
                .texOffs(0, 60).addBox(-4.6F, -5.2F, 2.6F, 9.2F, 9.7F, 5.0F)
                .texOffs(30, 60).addBox(-5.4F, -4.7F, 3.2F, 1.3F, 8.0F, 3.8F)
                .texOffs(30, 60).addBox(4.1F, -4.7F, 3.2F, 1.3F, 8.0F, 3.8F)
                .texOffs(50, 60).addBox(-3.5F, -7.0F, 3.1F, 7.0F, 2.0F, 3.7F),
                PartPose.ZERO);
        body.addOrReplaceChild("power_core", CubeListBuilder.create()
                .texOffs(48, 74).addBox(-1.5F, -2.8F, -4.25F, 3.0F, 3.0F, 1.1F),
                PartPose.ZERO);

        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-3.5F, -2.5F, -3.1F, 5.4F, 12.5F, 6.2F, bulk)
                .texOffs(88, 0).addBox(-3.7F, 7.5F, -3.3F, 5.8F, 4.7F, 6.6F),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        rightArm.addOrReplaceChild("pauldron", CubeListBuilder.create()
                .texOffs(64, 24).addBox(-4.3F, -3.7F, -3.9F, 7.2F, 5.8F, 7.8F)
                .texOffs(90, 24).addBox(-3.4F, -4.4F, -3.1F, 5.4F, 1.0F, 6.0F),
                PartPose.ZERO);

        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.9F, -2.5F, -3.1F, 5.4F, 12.5F, 6.2F, bulk)
                .texOffs(88, 0).addBox(-2.1F, 7.5F, -3.3F, 5.8F, 4.7F, 6.6F),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        leftArm.addOrReplaceChild("pauldron", CubeListBuilder.create()
                .texOffs(64, 24).addBox(-2.9F, -3.7F, -3.9F, 7.2F, 5.8F, 7.8F)
                .texOffs(90, 24).addBox(-2.0F, -4.4F, -3.1F, 5.4F, 1.0F, 6.0F),
                PartPose.ZERO);

        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 86).addBox(-2.5F, 0.0F, -2.8F, 5.2F, 12.8F, 5.8F, bulk)
                .texOffs(24, 86).addBox(-2.9F, 7.0F, -3.5F, 5.9F, 4.0F, 6.9F),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        rightLeg.addOrReplaceChild("boot", CubeListBuilder.create()
                .texOffs(44, 86).addBox(-2.8F, 9.5F, -4.0F, 5.8F, 3.5F, 7.5F),
                PartPose.ZERO);

        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 86).addBox(-2.5F, 0.0F, -2.8F, 5.2F, 12.8F, 5.8F, bulk)
                .texOffs(24, 86).addBox(-2.9F, 7.0F, -3.5F, 5.9F, 4.0F, 6.9F),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        leftLeg.addOrReplaceChild("boot", CubeListBuilder.create()
                .texOffs(44, 86).addBox(-2.8F, 9.5F, -4.0F, 5.8F, 3.5F, 7.5F),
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
