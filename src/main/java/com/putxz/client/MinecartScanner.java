package com.putxz.client;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Menghitung minecart di jaringan rail yang tersambung dengan rail yang sedang dilihat pemain. */
public final class MinecartScanner {
    private static final int MAX_RAILS = 1024;
    private static int count = -1;

    private MinecartScanner() {}

    /** -1 = tidak sedang melihat rail */
    public static int getCount() {
        return count;
    }

    public static void tick(Minecraft mc) {
        if (!PutxzConfig.get().minecartCounter || mc.level == null || mc.player == null) {
            count = -1;
            return;
        }
        if (mc.player.tickCount % 5 != 0) return;
        BlockPos start = target(mc);
        count = start == null ? -1 : scan(mc.level, start);
    }

    private static boolean isRail(Level level, BlockPos p) {
        return level.getBlockState(p).getBlock() instanceof BaseRailBlock;
    }

    private static BlockPos target(Minecraft mc) {
        HitResult hr = mc.hitResult;
        if (hr == null) return null;
        if (hr instanceof BlockHitResult b && hr.getType() == HitResult.Type.BLOCK) {
            BlockPos p = b.getBlockPos();
            if (isRail(mc.level, p)) return p;
        } else if (hr instanceof EntityHitResult e && EntityKinds.isCart(e.getEntity())) {
            BlockPos p = e.getEntity().blockPosition();
            if (isRail(mc.level, p)) return p;
            if (isRail(mc.level, p.below())) return p.below();
        }
        return null;
    }

    private static Direction[] ends(RailShape s) {
        return switch (s) {
            case NORTH_SOUTH, ASCENDING_NORTH, ASCENDING_SOUTH -> new Direction[]{Direction.NORTH, Direction.SOUTH};
            case EAST_WEST, ASCENDING_EAST, ASCENDING_WEST -> new Direction[]{Direction.EAST, Direction.WEST};
            case SOUTH_EAST -> new Direction[]{Direction.SOUTH, Direction.EAST};
            case SOUTH_WEST -> new Direction[]{Direction.SOUTH, Direction.WEST};
            case NORTH_WEST -> new Direction[]{Direction.NORTH, Direction.WEST};
            case NORTH_EAST -> new Direction[]{Direction.NORTH, Direction.EAST};
        };
    }

    private static int scan(Level level, BlockPos start) {
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        seen.add(start);
        queue.add(start);

        while (!queue.isEmpty() && seen.size() < MAX_RAILS) {
            BlockPos p = queue.poll();
            BlockState state = level.getBlockState(p);
            if (!(state.getBlock() instanceof BaseRailBlock rail)) continue;
            RailShape shape = state.getValue(rail.getShapeProperty());
            for (Direction d : ends(shape)) {
                for (int dy = -1; dy <= 1; dy++) {
                    BlockPos n = p.relative(d).above(dy);
                    if (!seen.contains(n) && isRail(level, n)) {
                        seen.add(n);
                        queue.add(n);
                    }
                }
            }
        }

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE, minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE, maxZ = Integer.MIN_VALUE;
        for (BlockPos p : seen) {
            minX = Math.min(minX, p.getX()); maxX = Math.max(maxX, p.getX());
            minY = Math.min(minY, p.getY()); maxY = Math.max(maxY, p.getY());
            minZ = Math.min(minZ, p.getZ()); maxZ = Math.max(maxZ, p.getZ());
        }
        AABB box = new AABB(minX, minY, minZ, maxX + 1, maxY + 2, maxZ + 1);
        List<Entity> found = level.getEntities((Entity) null, box, EntityKinds::isCart);

        int total = 0;
        for (Entity e : found) {
            BlockPos bp = e.blockPosition();
            if (seen.contains(bp) || seen.contains(bp.below())) total++;
        }
        return total;
    }
}
