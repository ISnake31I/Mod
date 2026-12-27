package ru.isnake.chaosrts;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ChaosRts.MOD_ID)
public final class ChaosRts {
    public static final String MOD_ID = "chaosrts";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ChaosRts() {
        LOGGER.info("Chaos RTS Addon initialized (development scaffold)");
    }
}
