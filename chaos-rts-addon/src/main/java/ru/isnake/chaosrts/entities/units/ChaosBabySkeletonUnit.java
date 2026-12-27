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

/** RTS scout using the Baby Skeleton artwork; original mob behaviour is unchanged. */
public final class ChaosBabySkeletonUnit extends SkeletonUnit implements ChaosAnimatedUnit {
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public ChaosBabySkeletonUnit(EntityType<? extends Skeleton> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ChaosUnitAttributes.tune(SkeletonUnit.createAttributes(),
                16.0, 0.30, 2.0, 0.65, 2.0, 12.0, 20.0, 0.0, 0.05);
    }

    @Override public ResourceCost getCost() { return ChaosUnitCosts.BABY_SKELETON; }
    @Override public AnimatableInstanceCache chaosrts$getCache() { return geoCache; }
    @Override public String chaosrts$getIdleAnimation() { return "idle"; }
    @Override public String chaosrts$getWalkAnimation() { return "walk"; }
}
