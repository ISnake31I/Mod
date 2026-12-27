package ru.isnake.chaosrts.balance;

import java.util.List;
import static ru.isnake.chaosrts.balance.UnitSpec.Role.*;

/** Initial balance proposal; entity IDs and integration require verification. */
public final class ChaosRoster {
    private ChaosRoster() {}
    public static final List<UnitSpec> UNITS = List.of(
        new UnitSpec("born_in_chaos_v1:bone_imp", WORKER, 50, 0, 0, 1, 200, 20, 2),
        new UnitSpec("born_in_chaos_v1:baby_skeleton", SCOUT, 40, 0, 0, 1, 160, 16, 2),
        new UnitSpec("born_in_chaos_v1:barrel_zombie", MELEE, 60, 0, 20, 2, 300, 32, 5),
        new UnitSpec("born_in_chaos_v1:bonescaller", RANGED, 70, 30, 20, 3, 400, 24, 4),
        new UnitSpec("born_in_chaos_v1:bloody_gadfly", MOBILE, 60, 20, 10, 2, 280, 20, 3)
    );
}
