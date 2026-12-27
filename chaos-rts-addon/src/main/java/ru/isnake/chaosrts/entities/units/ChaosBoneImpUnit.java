package ru.isnake.chaosrts.entities.units;

import com.solegendary.reignofnether.resources.ResourceCost;
import com.solegendary.reignofnether.unit.units.villagers.VillagerUnit;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.level.Level;
import ru.isnake.chaosrts.entities.ChaosAnimatedUnit;
import ru.isnake.chaosrts.entities.ChaosUnitAttributes;
import ru.isnake.chaosrts.entities.ChaosUnitCosts;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;

/** A separate RTS worker entity; the survival Bone Imp is untouched. */
public final class ChaosBoneImpUnit extends VillagerUnit implements ChaosAnimatedUnit {
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public ChaosBoneImpUnit(EntityType<? extends Vindicator> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ChaosUnitAttributes.tune(VillagerUnit.createAttributes(),
                20.0, 0.28, 2.0, 0.70, 2.0, 8.0, 16.0, 0.0, 0.0);
    }

    @Override public ResourceCost getCost() { return ChaosUnitCosts.BONE_IMP; }
    @Override public AnimatableInstanceCache chaosrts$getCache() { return geoCache; }
    @Override public String chaosrts$getIdleAnimation() { return "animation.idle.new"; }
    @Override public String chaosrts$getWalkAnimation() { return "walk"; }
}
