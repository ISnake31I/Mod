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
        CubeDeformation shell = new CubeDeformation(0.10F);
        CubeDeformation trim = new CubeDeformation(0.06F);

        // Helmet follows the player's head but closes the crown and cheeks.
        PartDefinition helmet = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.9F, -8.0F, -3.9F, 7.8F, 8.0F, 7.8F, shell)
                .texOffs(0, 22).addBox(-2.9F, -5.8F, -4.18F, 5.8F, 1.8F, 0.55F)
                .texOffs(20, 22).addBox(-3.2F, -2.0F, -4.0F, 6.4F, 1.8F, 0.55F),
                PartPose.ZERO);
        helmet.addOrReplaceChild("left_cheek", CubeListBuilder.create()
                .texOffs(0, 26).addBox(-3.9F, -4.9F, -3.2F, 1.0F, 3.4F, 2.5F),
                PartPose.ZERO);
        helmet.addOrReplaceChild("right_cheek", CubeListBuilder.create()
                .texOffs(12, 26).addBox(2.9F, -4.9F, -3.2F, 1.0F, 3.4F, 2.5F),
                PartPose.ZERO);

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-3.9F, -6.0F, -2.55F, 7.8F, 12.0F, 5.1F, shell),
                PartPose.ZERO);
        body.addOrReplaceChild("breastplate", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-3.75F, -5.3F, -3.18F, 7.5F, 5.2F, 0.82F, trim)
                .texOffs(92, 0).addBox(-3.25F, 0.05F, -3.03F, 6.5F, 3.2F, 0.68F, trim),
                PartPose.ZERO);
        body.addOrReplaceChild("backpack", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-3.05F, -5.0F, 2.25F, 6.1F, 8.2F, 3.0F, trim),
                PartPose.ZERO);
        body.addOrReplaceChild("power_core", CubeListBuilder.create()
                .texOffs(28, 30).addBox(-1.0F, -2.25F, -3.78F, 2.0F, 2.2F, 0.85F),
                PartPose.ZERO);
        body.addOrReplaceChild("ribbed_abdomen", CubeListBuilder.create()
                .texOffs(28, 34).addBox(-2.8F, 2.0F, -3.0F, 5.6F, 2.2F, 0.45F),
                PartPose.ZERO);

        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(36, 30).addBox(-2.0F, -2.2F, -2.35F, 4.0F, 11.2F, 4.7F, shell),
                PartPose.offset(-4.5F, 2.0F, 0.0F));
        rightArm.addOrReplaceChild("pauldron", CubeListBuilder.create()
                .texOffs(68, 30).addBox(-2.55F, -3.0F, -2.75F, 5.1F, 3.8F, 5.5F, trim),
                PartPose.ZERO);
        rightArm.addOrReplaceChild("forearm_plate", CubeListBuilder.create()
                .texOffs(96, 30).addBox(-2.15F, 5.0F, -2.72F, 4.3F, 4.0F, 5.35F, trim),
                PartPose.ZERO);

        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(36, 30).addBox(-2.0F, -2.2F, -2.35F, 4.0F, 11.2F, 4.7F, shell),
                PartPose.offset(4.5F, 2.0F, 0.0F));
        leftArm.addOrReplaceChild("pauldron", CubeListBuilder.create()
                .texOffs(68, 30).addBox(-2.55F, -3.0F, -2.75F, 5.1F, 3.8F, 5.5F, trim),
                PartPose.ZERO);
        leftArm.addOrReplaceChild("forearm_plate", CubeListBuilder.create()
                .texOffs(96, 30).addBox(-2.15F, 5.0F, -2.72F, 4.3F, 4.0F, 5.35F, trim),
                PartPose.ZERO);

        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-2.0F, 0.0F, -2.35F, 4.0F, 12.0F, 4.7F, shell),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        rightLeg.addOrReplaceChild("greave", CubeListBuilder.create()
                .texOffs(80, 86).addBox(-2.05F, 3.0F, -2.95F, 4.1F, 6.0F, 0.72F, trim),
                PartPose.ZERO);
        rightLeg.addOrReplaceChild("boot", CubeListBuilder.create()
                .texOffs(64, 58).addBox(-2.1F, 9.0F, -3.0F, 4.2F, 3.0F, 5.8F, trim),
                PartPose.ZERO);

        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(32, 58).addBox(-2.0F, 0.0F, -2.35F, 4.0F, 12.0F, 4.7F, shell),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        leftLeg.addOrReplaceChild("greave", CubeListBuilder.create()
                .texOffs(80, 86).addBox(-2.05F, 3.0F, -2.95F, 4.1F, 6.0F, 0.72F, trim),
                PartPose.ZERO);
        leftLeg.addOrReplaceChild("boot", CubeListBuilder.create()
                .texOffs(90, 58).addBox(-2.1F, 9.0F, -3.0F, 4.2F, 3.0F, 5.8F, trim),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 128);
    }

    private static void copyPose(ModelPart target, ModelPart source) {
        target.x = source.x;
        target.y = source.y;
        target.z = source.z;
        target.xRot = source.xRot;
        target.yRot = source.yRot;
        target.zRot = source.zRot;
    }

    public void copyAnimationFrom(PlayerModel<?> player) {
        copyPose(this.head, player.head);
        copyPose(this.body, player.body);
        copyPose(this.rightArm, player.rightArm);
        copyPose(this.leftArm, player.leftArm);
        copyPose(this.rightLeg, player.rightLeg);
        copyPose(this.leftLeg, player.leftLeg);
    }

    public void render(com.mojang.blaze3d.vertex.PoseStack poseStack,
                       com.mojang.blaze3d.vertex.VertexConsumer consumer,
                       int packedLight, int packedOverlay) {
        this.root.render(poseStack, consumer, packedLight, packedOverlay);
    }
}
