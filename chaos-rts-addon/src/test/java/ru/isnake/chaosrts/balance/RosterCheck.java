package ru.isnake.chaosrts.balance;

import java.util.HashSet;
import java.util.Set;

public final class RosterCheck {
    public static void main(String[] args) {
        Set<String> ids = new HashSet<>();
        Set<UnitSpec.Role> roles = new HashSet<>();
        for (UnitSpec unit : ChaosRoster.UNITS) {
            if (!ids.add(unit.entityId())) throw new AssertionError("Duplicate: " + unit.entityId());
            roles.add(unit.role());
        }
        if (ids.size() != 5 || roles.size() != UnitSpec.Role.values().length)
            throw new AssertionError("Incomplete roster");
        expectInvalid(() -> new UnitSpec("bad id", UnitSpec.Role.WORKER, 0, 0, 0, 1, 1, 1, 0));
        expectInvalid(() -> new UnitSpec("test:unit", UnitSpec.Role.WORKER, -1, 0, 0, 1, 1, 1, 0));
        expectInvalid(() -> new UnitSpec("test:unit", UnitSpec.Role.WORKER, 0, 0, 0, 0, 1, 1, 0));
        expectInvalid(() -> new UnitSpec("test:unit", UnitSpec.Role.WORKER, 0, 0, 0, 1, 1, 1, Float.NaN));
        System.out.println("Roster validation passed: " + ids.size() + " proposed units");
    }

    private static void expectInvalid(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected invalid unit");
    }
}
