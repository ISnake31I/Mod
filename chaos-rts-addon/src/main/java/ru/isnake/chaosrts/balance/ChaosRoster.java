package ru.isnake.chaosrts.balance;

import java.util.List;
import static ru.isnake.chaosrts.balance.UnitSpec.Role.*;

/** Initial RTS balance sheet mirroring the entity attributes and production costs. */
public final class ChaosRoster {
    private ChaosRoster() {}
    public static final List<UnitSpec> UNITS = List.of(
        new UnitSpec("chaosrts:bone_imp_unit", WORKER, 50, 0, 0, 1, 200, 20, 2),
        new UnitSpec("chaosrts:baby_skeleton_unit", SCOUT, 40, 0, 0, 1, 160, 16, 2),
        new UnitSpec("chaosrts:barrel_zombie_unit", MELEE, 60, 0, 20, 2, 300, 32, 5),
        new UnitSpec("chaosrts:bonescaller_unit", RANGED, 70, 30, 20, 3, 400, 24, 4),
        new UnitSpec("chaosrts:bloody_gadfly_unit", MOBILE, 60, 20, 10, 2, 280, 20, 3)
    );
}
