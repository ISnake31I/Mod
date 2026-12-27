package dev.imperium.client.model;

import dev.imperium.Imperium;
import dev.imperium.entity.FactionWarrior;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public final class FactionWarriorModel extends HierarchicalModel<FactionWarrior> {
    public static final String[] VARIANTS = {
        "guardsman","chaos_marine","necron_warrior","tau_fire_warrior","aeldari_guardian",
        "tyranid_warrior","genestealer","astartes_intercessor","battle_sister","custodian_guard",
        "ork_nob","gretchin","termagant","necron_immortal","tau_crisis_suit","drukhari_warrior","chaos_cultist"
    };

    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg, tail;
    private final String variant;

    public static ModelLayerLocation layer(String variant) {
        return new ModelLayerLocation(Imperium.id("faction_warrior_" + variant), "main");
    }

    private static boolean hasTail(String v) {
        return v.equals("tyranid_warrior") || v.equals("genestealer") || v.equals("termagant");
    }

    public FactionWarriorModel(ModelPart root, String variant) {
        this.root = root;
        this.variant = variant;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.tail = hasTail(variant) ? root.getChild("tail") : null;

        switch (variant) {
            case "gretchin" -> { root.xScale = 0.76F; root.yScale = 0.76F; root.zScale = 0.76F; }
            case "ork_nob" -> { root.xScale = 1.16F; root.yScale = 1.08F; root.zScale = 1.16F; }
            case "custodian_guard" -> { root.xScale = 1.08F; root.yScale = 1.10F; root.zScale = 1.08F; }
            case "tau_crisis_suit" -> { root.xScale = 1.22F; root.yScale = 1.18F; root.zScale = 1.22F; }
            case "termagant" -> { root.xScale = 0.92F; root.yScale = 0.82F; root.zScale = 1.05F; }
            case "drukhari_warrior" -> { root.xScale = 0.94F; root.yScale = 1.06F; root.zScale = 0.94F; }
            default -> { }
        }
    }

    public static LayerDefinition createBodyLayer(String variant) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // The base UVs are deliberately stable; each unit gets distinct proportions and silhouette.
        float headW = 7.0F, headH = 8.0F, headD = 7.0F;
        float bodyW = 8.0F, bodyH = 11.0F, bodyD = 5.0F;
        float armW = 4.0F, armH = 10.0F, armD = 4.0F;
        float shoulderW = 5.0F, shoulderH = 4.0F, shoulderD = 5.0F;
        float legW = 4.4F, legH = 10.0F, legD = 4.4F;
        float bodyInflation = 0.0F, shoulderInflation = 0.0F, headInflation = 0.0F;

        switch (variant) {
            case "chaos_marine" -> { bodyInflation = 0.45F; shoulderInflation = 0.8F; headInflation = 0.35F; }
            case "astartes_intercessor" -> { bodyInflation = 0.40F; shoulderInflation = 0.85F; headInflation = 0.25F; }
            case "battle_sister" -> { bodyInflation = 0.18F; shoulderInflation = 0.5F; headInflation = 0.2F; }
            case "custodian_guard" -> { bodyInflation = 0.55F; shoulderInflation = 0.9F; headInflation = 0.35F; }
            case "ork_nob" -> { headW = 8; bodyW = 9; bodyD = 6; armW = 4.5F; armD = 4.5F; legW = 4.8F; legD = 4.8F; bodyInflation = 0.35F; shoulderInflation = 0.8F; }
            case "gretchin" -> { headW = 6; headH = 7; headD = 6; bodyW = 6; bodyH = 8; bodyD = 4; armW = 3; armH = 7; armD = 3; legW = 3.3F; legH = 7; legD = 3.3F; }
            case "termagant" -> { headH = 6; bodyH = 9; bodyD = 6; armW = 4; armH = 9; armD = 4; legH = 9; shoulderInflation = 0.35F; }
            case "necron_warrior", "necron_immortal" -> { bodyW = 6.5F; bodyD = 4; armW = 3.4F; armD = 3.4F; legW = 3.6F; legD = 3.6F; bodyInflation = 0.12F; }
            case "tau_crisis_suit" -> { headW = 6.5F; headH = 7; headD = 6.5F; bodyW = 9; bodyH = 10; bodyD = 6; armW = 4.8F; armH = 10; armD = 4.8F; legW = 4.8F; legH = 10; legD = 4.8F; bodyInflation = 0.42F; shoulderInflation = 0.9F; }
            case "aeldari_guardian", "drukhari_warrior" -> { bodyW = 6.5F; bodyD = 4; armW = 3.4F; armD = 3.4F; legW = 3.8F; legD = 3.8F; }
            case "tyranid_warrior", "genestealer" -> { bodyW = 8.5F; bodyH = 10; bodyD = 5.5F; headH = 7; armW = 4.2F; armH = 9; armD = 4.2F; shoulderInflation = 0.45F; }
            case "chaos_cultist" -> { headInflation = 0.25F; }
            default -> { }
        }

        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-headW / 2, -8.0F, -headD / 2, headW, headH, headD, new CubeDeformation(headInflation)), PartPose.ZERO);

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 0)
                .addBox(-bodyW / 2, -6.0F, -bodyD / 2, bodyW, bodyH, bodyD, new CubeDeformation(bodyInflation))
                .texOffs(0, 32).addBox(-4.0F, 3.8F, -2.8F, 8.0F, 3.0F, 5.6F),
                PartPose.ZERO);

        if (variant.equals("chaos_marine") || variant.equals("astartes_intercessor")
                || variant.equals("custodian_guard") || variant.equals("tau_crisis_suit")) {
            body.addOrReplaceChild("backpack", CubeListBuilder.create().texOffs(96, 0)
                    .addBox(-3.0F, -5.0F, 2.4F, 6.0F, 8.0F, 3.0F), PartPose.ZERO);
        }
        if (variant.equals("battle_sister") || variant.equals("drukhari_warrior")
                || variant.equals("chaos_cultist")) {
            body.addOrReplaceChild("tabard", CubeListBuilder.create().texOffs(96, 48)
                    .addBox(-2.0F, 1.0F, -3.1F, 4.0F, 8.0F, 1.0F), PartPose.ZERO);
        }
        if (variant.equals("necron_warrior") || variant.equals("necron_immortal")) {
            body.addOrReplaceChild("ribcage", CubeListBuilder.create().texOffs(96, 64)
                    .addBox(-3.0F, -2.0F, -3.0F, 6.0F, 5.0F, 1.0F), PartPose.ZERO);
        }
        body.addOrReplaceChild("breastplate", CubeListBuilder.create().texOffs(88, 32)
                .addBox(-3.0F, -5.0F, -3.15F, 6.0F, 7.0F, 1.0F), PartPose.ZERO);

        float armOffset = variant.equals("ork_nob") || variant.equals("tau_crisis_suit") ? 5.6F : 5.0F;
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(62, 0)
                .addBox(-armW / 2, -2.3F, -armD / 2, armW, armH, armD), PartPose.offset(-armOffset, 2.0F, 0.0F));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(82, 0)
                .addBox(-armW / 2, -2.3F, -armD / 2, armW, armH, armD), PartPose.offset(armOffset, 2.0F, 0.0F));

        rightArm.addOrReplaceChild("shoulder", CubeListBuilder.create().texOffs(42, 32)
                .addBox(-shoulderW / 2, -2.8F, -shoulderD / 2, shoulderW, shoulderH, shoulderD,
                        new CubeDeformation(shoulderInflation)), PartPose.ZERO);
        leftArm.addOrReplaceChild("shoulder", CubeListBuilder.create().texOffs(66, 32)
                .addBox(-shoulderW / 2, -2.8F, -shoulderD / 2, shoulderW, shoulderH, shoulderD,
                        new CubeDeformation(shoulderInflation)), PartPose.ZERO);

        if (variant.equals("ork_nob") || variant.equals("chaos_marine") || variant.equals("drukhari_warrior")) {
            rightArm.addOrReplaceChild("spike", CubeListBuilder.create().texOffs(112, 24)
                    .addBox(-1.0F, -5.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        }
        if (variant.equals("tau_crisis_suit")) {
            rightArm.addOrReplaceChild("gun_pod", CubeListBuilder.create().texOffs(112, 40)
                    .addBox(-2.0F, 0.0F, -2.4F, 4.0F, 4.0F, 3.0F), PartPose.ZERO);
            leftArm.addOrReplaceChild("gun_pod", CubeListBuilder.create().texOffs(112, 40)
                    .addBox(-2.0F, 0.0F, -2.4F, 4.0F, 4.0F, 3.0F), PartPose.ZERO);
        }
        if (variant.equals("tyranid_warrior") || variant.equals("genestealer") || variant.equals("termagant")) {
            rightArm.addOrReplaceChild("scythe", CubeListBuilder.create().texOffs(112, 24)
                    .addBox(-1.0F, 4.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
            leftArm.addOrReplaceChild("scythe", CubeListBuilder.create().texOffs(112, 24)
                    .addBox(-1.0F, 4.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        }

        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 56)
                .addBox(-legW / 2, 0.0F, -legD / 2, legW, legH, legD), PartPose.offset(-1.9F, 12.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(20, 56)
                .addBox(-legW / 2, 0.0F, -legD / 2, legW, legH, legD), PartPose.offset(1.9F, 12.0F, 0.0F));

        if (hasTail(variant)) root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(112, 64)
                .addBox(-1.0F, 0.0F, 0.0F, 2.0F, 8.0F, 2.0F), PartPose.offset(0.0F, 3.0F, 2.0F));
        if (variant.equals("aeldari_guardian") || variant.equals("custodian_guard") || variant.equals("drukhari_warrior")) {
            root.getChild("head").addOrReplaceChild("crest", CubeListBuilder.create().texOffs(112, 0)
                    .addBox(-0.5F, -11.0F, -1.0F, 1.0F, 3.0F, 2.0F), PartPose.ZERO);
        }

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override public ModelPart root() { return this.root; }

    @Override public void setupAnim(FactionWarrior entity, float limbSwing, float limbSwingAmount,
                                    float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        this.body.xRot = (variant.equals("tyranid_warrior") || variant.equals("genestealer")
                || variant.equals("termagant")) ? 0.28F : 0.0F;
        this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 1.35F * limbSwingAmount;
        this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 1.35F * limbSwingAmount;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.15F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 1.15F * limbSwingAmount;
        if (entity.isSprinting()) { this.rightArm.xRot -= 0.35F; this.leftArm.xRot -= 0.35F; }
        if (this.tail != null) this.tail.yRot = Mth.sin(ageInTicks * 0.08F) * 0.18F;
    }
}
