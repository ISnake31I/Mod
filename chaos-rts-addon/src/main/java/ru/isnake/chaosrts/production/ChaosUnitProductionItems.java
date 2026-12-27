package ru.isnake.chaosrts.production;

import net.minecraft.resources.ResourceLocation;
import ru.isnake.chaosrts.ChaosRts;
import ru.isnake.chaosrts.entities.ChaosEntities;
import ru.isnake.chaosrts.entities.ChaosUnitCosts;

/** Production definitions are independent from Born in Chaos survival spawn rules. */
public final class ChaosUnitProductionItems {
    private static ResourceLocation icon(String path) {
        return ResourceLocation.fromNamespaceAndPath("born_in_chaos_v1", "textures/entities/" + path + ".png");
    }

    public static final ChaosUnitProductionItem BONE_IMP = new ChaosUnitProductionItem(
            "Bone Imp", "entity.chaosrts.bone_imp_unit", icon("bone_imp"),
            ChaosEntities.BONE_IMP.get(), ChaosUnitCosts.BONE_IMP);

    public static final ChaosUnitProductionItem BABY_SKELETON = new ChaosUnitProductionItem(
            "Baby Skeleton", "entity.chaosrts.baby_skeleton_unit", icon("baby_skeleton"),
            ChaosEntities.BABY_SKELETON.get(), ChaosUnitCosts.BABY_SKELETON);

    public static final ChaosUnitProductionItem BARREL_ZOMBIE = new ChaosUnitProductionItem(
            "Barrel Zombie", "entity.chaosrts.barrel_zombie_unit", icon("barrel_zombie"),
            ChaosEntities.BARREL_ZOMBIE.get(), ChaosUnitCosts.BARREL_ZOMBIE);

    public static final ChaosUnitProductionItem BONESCALLER = new ChaosUnitProductionItem(
            "Bonescaller", "entity.chaosrts.bonescaller_unit", icon("bonescaller"),
            ChaosEntities.BONESCALLER.get(), ChaosUnitCosts.BONESCALLER);

    public static final ChaosUnitProductionItem BLOODY_GADFLY = new ChaosUnitProductionItem(
            "Bloody Gadfly", "entity.chaosrts.bloody_gadfly_unit", icon("bloodygadfly"),
            ChaosEntities.BLOODY_GADFLY.get(), ChaosUnitCosts.BLOODY_GADFLY);

    private ChaosUnitProductionItems() {}
}
