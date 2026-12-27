package dev.imperium.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class OrkBoy extends Zombie {
    public OrkBoy(EntityType<? extends Zombie> entityType, Level level) {
        super(entityType, level);
    }
}
