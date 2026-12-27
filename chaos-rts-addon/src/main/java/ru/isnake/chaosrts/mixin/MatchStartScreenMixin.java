package ru.isnake.chaosrts.mixin;

import com.solegendary.reignofnether.faction.Faction;
import com.solegendary.reignofnether.faction.Factions;
import com.solegendary.reignofnether.matchstart.MatchStartScreen;
import com.solegendary.reignofnether.startpos.StartPos;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Reign of Nether 1.5.1d hard-codes Villagers, Monsters, Piglins and Random
 * in MatchStartScreen.renderSlotRow. This mixin adds our playable Chaos faction
 * as a fifth selectable tile and widens the reserved row area to fit it.
 */
@Mixin(MatchStartScreen.class)
public abstract class MatchStartScreenMixin {
    @Shadow(remap = false) @Final private static int FRAME_SIZE;
    @Shadow(remap = false) @Final private static int ROW_H;

    @Invoker(value = "renderFactionTile", remap = false)
    protected abstract void chaosrts$renderFactionTile(GuiGraphics graphics, StartPos startPos, Faction faction,
                                                        int x, int y, String localName, int mouseX, int mouseY);

    @ModifyConstant(
            method = "renderSlotRow",
            remap = false,
            constant = @Constant(intValue = 70),
            require = 1
    )
    private int chaosrts$makeRoomForFifthFaction(int original) {
        // Original 1.5.1d reserves 70 px for the four hard-coded buttons.
        return original + FRAME_SIZE;
    }

    @Inject(
            method = "renderSlotRow",
            remap = false,
            at = @At(
                    value = "INVOKE",
                    remap = false,
                    target = "Lcom/solegendary/reignofnether/matchstart/MatchStartScreen;renderReadyTile(Lnet/minecraft/client/gui/GuiGraphics;Lcom/solegendary/reignofnether/startpos/StartPos;IILjava/lang/String;II)V"
            ),
            require = 1
    )
    private void chaosrts$renderChaosFactionTile(
            GuiGraphics graphics, StartPos startPos, String localName,
            int x, int y, int width, int mouseX, int mouseY,
            boolean overlayActive, CallbackInfo ci) {
        Faction chaos = Factions.getFaction(
                new ResourceLocation("chaosrts", "chaos"));
        if (chaos == Factions.NONE) {
            return;
        }

        int readyX = x + width - FRAME_SIZE - 2;
        int tileY = y + ((ROW_H - FRAME_SIZE) / 2) - 1;
        int chaosX = readyX - FRAME_SIZE - 8;

        // renderFactionTile creates the normal selectable button and routes
        // clicks through Reign of Nether's pickFaction flow.
        chaosrts$renderFactionTile(graphics, startPos, chaos, chaosX, tileY,
                localName, mouseX, mouseY);
    }
}
