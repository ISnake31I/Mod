package ru.isnake.chaosrts.entities;

import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;

/** Shares the original Born in Chaos geometry, textures and walk/idle clips. */
public interface ChaosAnimatedUnit extends GeoEntity {
    AnimatableInstanceCache chaosrts$getCache();
    String chaosrts$getIdleAnimation();
    String chaosrts$getWalkAnimation();

    @Override
    default AnimatableInstanceCache getAnimatableInstanceCache() {
        return chaosrts$getCache();
    }

    @Override
    default void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "rts_locomotion", 2, state -> {
            String clip = state.isMoving() ? chaosrts$getWalkAnimation() : chaosrts$getIdleAnimation();
            state.getController().setAnimation(RawAnimation.begin().thenLoop(clip));
            return PlayState.CONTINUE;
        }));
    }
}
