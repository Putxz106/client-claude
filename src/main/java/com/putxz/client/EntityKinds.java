package com.putxz.client;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import java.util.Set;

public final class EntityKinds {
    private static final Set<EntityType<?>> CARTS = Set.of(
            EntityType.MINECART, EntityType.CHEST_MINECART, EntityType.FURNACE_MINECART,
            EntityType.HOPPER_MINECART, EntityType.TNT_MINECART, EntityType.SPAWNER_MINECART,
            EntityType.COMMAND_BLOCK_MINECART);

    private static final Set<EntityType<?>> HEAVY = Set.of(
            EntityType.ITEM, EntityType.ARROW, EntityType.SPECTRAL_ARROW, EntityType.ARMOR_STAND,
            EntityType.MINECART, EntityType.CHEST_MINECART, EntityType.FURNACE_MINECART,
            EntityType.HOPPER_MINECART, EntityType.TNT_MINECART, EntityType.SPAWNER_MINECART,
            EntityType.COMMAND_BLOCK_MINECART);

    private static int budget = 0;

    private EntityKinds() {}

    public static boolean isCart(Entity e) {
        return CARTS.contains(e.getType());
    }

    public static void resetBudget() {
        budget = 0;
    }

    /** true = entity ini jangan dirender (hemat FPS) */
    public static boolean shouldCull(Entity e, double cx, double cy, double cz) {
        PutxzConfig c = PutxzConfig.get();
        if (!c.entityCull || !HEAVY.contains(e.getType())) return false;
        double d = c.cullDistance;
        if (e.distanceToSqr(cx, cy, cz) > d * d) return true;
        return ++budget > c.heavyEntityBudget;
    }
}
