package ru.isnake.chaosrts.entities.units;

import com.solegendary.reignofnether.resources.ResourceCost;
import com.solegendary.reignofnether.unit.units.monsters.SkeletonUnit;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.level.Level;
import ru.isnake.chaosrts.entities.ChaosAnimatedUnit;
import ru.isnake.chaosrts.entities.ChaosUnitAttributes;
import ru.isnake.chaosrts.entities.ChaosUnitCosts;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;

/** RTS ranged unit using the Bonescaller model and animations. */
public final class ChaosBonescallerUnit extends SkeletonUnit implements ChaosAnimatedUnit {
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public ChaosBonescallerUnit(EntityType<? extends Skeleton> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ChaosUnitAttributes.tune(SkeletonUnit.createAttributes(),
                24.0, 0.24, 4.0, 0.48, 10.0, 14.0, 22.0, 0.05, 0.0);
    }

    @Override public ResourceCost getCost() { return ChaosUnitCosts.BONESCALLER; }
    @Override public AnimatableInstanceCache chaosrts$getCache() { return geoCache; }
    @Override public String chaosrts$getIdleAnimation() { return "idle"; }
    @Override public String chaosrts$getWalkAnimation() { return "walk"; }
}
