package ru.isnake.chaosrts.entities;

import com.solegendary.reignofnether.registrars.AttributeRegistrar;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** RTS-only stat overrides on top of each Reign of Nether unit base. */
public final class ChaosUnitAttributes {
    private ChaosUnitAttributes() {}

    public static AttributeSupplier.Builder tune(
            AttributeSupplier.Builder builder,
            double health, double speed, double damage, double attacksPerSecond,
            double attackRange, double aggroRange, double sightRange,
            double rangedResistance, double evasion) {
        return builder
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, speed)
                .add(AttributeRegistrar.ATTACK_DAMAGE.get(), damage)
                .add(AttributeRegistrar.ATTACKS_PER_SECOND.get(), attacksPerSecond)
                .add(AttributeRegistrar.ATTACK_RANGE.get(), attackRange)
                .add(AttributeRegistrar.AGGRO_RANGE.get(), aggroRange)
                .add(AttributeRegistrar.SIGHT_RANGE.get(), sightRange)
                .add(AttributeRegistrar.RANGED_DAMAGE_RESIST.get(), rangedResistance)
                .add(AttributeRegistrar.EVASION_CHANCE.get(), evasion);
    }
}
