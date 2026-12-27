package ru.isnake.chaosrts.entities;

import com.solegendary.reignofnether.resources.ResourceCost;

/** Training times are stored in RON seconds (ResourceCost.Unit converts them to ticks). */
public final class ChaosUnitCosts {
    private ChaosUnitCosts() {}

    public static final ResourceCost BONE_IMP = ResourceCost.Unit(50, 0, 0, 10, 1);
    public static final ResourceCost BABY_SKELETON = ResourceCost.Unit(40, 0, 0, 8, 1);
    public static final ResourceCost BARREL_ZOMBIE = ResourceCost.Unit(60, 0, 20, 15, 2);
    public static final ResourceCost BONESCALLER = ResourceCost.Unit(70, 30, 20, 20, 3);
    public static final ResourceCost BLOODY_GADFLY = ResourceCost.Unit(60, 20, 10, 14, 2);
}
