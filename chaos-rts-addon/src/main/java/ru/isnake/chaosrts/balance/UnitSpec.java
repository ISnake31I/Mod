package ru.isnake.chaosrts.balance;

/** Proposed RTS-only values. Not applied to vanilla or Born in Chaos entities. */
public record UnitSpec(String entityId, Role role, int food, int wood, int ore,
                       int population, int trainTicks, int maxHealth, float attack) {
    public enum Role { WORKER, SCOUT, MELEE, RANGED, MOBILE }
    public UnitSpec {
        if (entityId == null || !entityId.matches("[a-z0-9_]+:[a-z0-9_/]+") || role == null)
            throw new IllegalArgumentException("Invalid entity or role");
        if (food < 0 || wood < 0 || ore < 0 || population < 1 || trainTicks < 1
                || maxHealth < 1 || !Float.isFinite(attack) || attack < 0)
            throw new IllegalArgumentException("Invalid RTS values");
    }
}
