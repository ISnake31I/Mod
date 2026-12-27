package ru.isnake.chaosrts.entities.units;

import com.solegendary.reignofnether.resources.ResourceCost;
import com.solegendary.reignofnether.unit.units.monsters.WraithUnit;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import ru.isnake.chaosrts.entities.ChaosAnimatedUnit;
import ru.isnake.chaosrts.entities.ChaosUnitAttributes;
import ru.isnake.chaosrts.entities.ChaosUnitCosts;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;

/** Fast RTS flanker using the Bloody Gadfly artwork. */
public final class ChaosBloodyGadflyUnit extends WraithUnit implements ChaosAnimatedUnit {
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public ChaosBloodyGadflyUnit(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ChaosUnitAttributes.tune(WraithUnit.createAttributes(),
                20.0, 0.34, 3.0, 0.80, 2.5, 16.0, 24.0, 0.0, 0.20);
    }

    @Override public ResourceCost getCost() { return ChaosUnitCosts.BLOODY_GADFLY; }
    @Override public AnimatableInstanceCache chaosrts$getCache() { return geoCache; }
    @Override public String chaosrts$getIdleAnimation() { return "idle"; }
    @Override public String chaosrts$getWalkAnimation() { return "walk"; }

    @Override
    public boolean isFlyingUnit() {
        return true;
    }
}
