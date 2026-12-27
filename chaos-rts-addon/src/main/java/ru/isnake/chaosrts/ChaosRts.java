package ru.isnake.chaosrts;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import ru.isnake.chaosrts.entities.ChaosEntities;
import ru.isnake.chaosrts.faction.ChaosFactionRegistration;

@Mod(ChaosRts.MOD_ID)
public final class ChaosRts {
    public static final String MOD_ID = "chaosrts";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ChaosRts() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ChaosEntities.register(modBus);
        modBus.addListener(this::onLoadComplete);
        LOGGER.info("Chaos RTS Addon initialized; waiting for Reign of Nether faction registry");
    }

    private void onLoadComplete(FMLLoadCompleteEvent event) {
        event.enqueueWork(() -> {
            ChaosFactionRegistration.register();
            LOGGER.info("Registered playable faction: chaosrts:chaos");
        });
    }
}
