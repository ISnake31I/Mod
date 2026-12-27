package dev.imperium.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.imperium.Imperium;
import dev.imperium.client.model.AstartesExoskeletonModel;
import dev.imperium.item.PowerArmor;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class AstartesExoskeletonLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE =
            Imperium.id("textures/entity/astartes_exoskeleton.png");
    private final AstartesExoskeletonModel armour;

    public AstartesExoskeletonLayer(PlayerRenderer renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.armour = new AstartesExoskeletonModel(
                context.bakeLayer(AstartesExoskeletonModel.LAYER));
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!PowerArmor.isEquipped(player)) return;

        this.armour.copyAnimationFrom(this.getParentModel());
        this.armour.render(poseStack, buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),
                packedLight, OverlayTexture.NO_OVERLAY);
    }
}
