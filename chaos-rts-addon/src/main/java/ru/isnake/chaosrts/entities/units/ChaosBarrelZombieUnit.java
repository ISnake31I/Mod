package ru.isnake.chaosrts.entities.units;

import com.solegendary.reignofnether.resources.ResourceCost;
import com.solegendary.reignofnether.unit.units.monsters.ZombieUnit;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;
import ru.isnake.chaosrts.entities.ChaosAnimatedUnit;
import ru.isnake.chaosrts.entities.ChaosUnitAttributes;
import ru.isnake.chaosrts.entities.ChaosUnitCosts;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;

/** RTS frontline infantry using the Barrel Zombie artwork. */
public final class ChaosBarrelZombieUnit extends ZombieUnit implements ChaosAnimatedUnit {
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public ChaosBarrelZombieUnit(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ChaosUnitAttributes.tune(ZombieUnit.createAttributes(),
                32.0, 0.22, 5.0, 0.55, 2.0, 10.0, 16.0, 0.10, 0.0);
    }

    @Override public ResourceCost getCost() { return ChaosUnitCosts.BARREL_ZOMBIE; }
    @Override public AnimatableInstanceCache chaosrts$getCache() { return geoCache; }
    @Override public String chaosrts$getIdleAnimation() { return "idle"; }
    @Override public String chaosrts$getWalkAnimation() { return "walk"; }
}
