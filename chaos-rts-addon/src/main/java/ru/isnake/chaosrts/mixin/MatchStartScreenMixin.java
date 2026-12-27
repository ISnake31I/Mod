package ru.isnake.chaosrts.mixin;

import com.mojang.logging.LogUtils;
import com.solegendary.reignofnether.faction.Faction;
import com.solegendary.reignofnether.faction.Factions;
import com.solegendary.reignofnether.matchstart.MatchStartScreen;
import com.solegendary.reignofnether.startpos.StartPos;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Reign of Nether 1.5.1d hard-codes four faction tiles in renderSlotRow.
 * This mixin reserves one more tile and draws Chaos after the original row.
 */
@Mixin(value = MatchStartScreen.class, remap = false)
public abstract class MatchStartScreenMixin {
    private static final Logger CHAOSRTS_LOGGER = LogUtils.getLogger();
    private static final AtomicBoolean CHAOSRTS_HOOK_LOGGED = new AtomicBoolean(false);
    private static final int TILE_SIZE = 22;
    private static final int ROW_HEIGHT = 26;

    @Invoker(value = "renderFactionTile", remap = false)
    protected abstract void chaosrts$renderFactionTile(
            GuiGraphics graphics, StartPos startPos, Faction faction,
            int x, int y, String localName, int mouseX, int mouseY);

    @ModifyConstant(
            method = "renderSlotRow",
            remap = false,
            constant = @Constant(intValue = 70),
            require = 1
    )
    private int chaosrts$makeRoomForFifthFaction(int original) {
        return original + TILE_SIZE;
    }

    @Inject(method = "renderSlotRow", at = @At("TAIL"), remap = false, require = 1)
    private void chaosrts$renderChaosFactionTile(
            GuiGraphics graphics, StartPos startPos, String localName,
            int x, int y, int width, int mouseX, int mouseY,
            boolean overlayActive, CallbackInfo ci) {
        Faction chaos = Factions.getFaction(new ResourceLocation("chaosrts", "chaos"));
        if (CHAOSRTS_HOOK_LOGGED.compareAndSet(false, true)) {
            CHAOSRTS_LOGGER.info("Chaos RTS: MatchStartScreen faction selector hook active; factionRegistered={}",
                    chaos != Factions.NONE);
        }
        if (chaos == null || chaos == Factions.NONE) {
            CHAOSRTS_LOGGER.warn("Chaos RTS: selector hook ran, but chaosrts:chaos is not in the Reign of Nether faction registry");
            return;
        }

        int readyX = x + width - TILE_SIZE - 2;
        int tileY = y + ((ROW_HEIGHT - TILE_SIZE) / 2) - 1;
        int chaosX = readyX - TILE_SIZE - 8;
        chaosrts$renderFactionTile(graphics, startPos, chaos, chaosX, tileY,
                localName, mouseX, mouseY);
    }
}
