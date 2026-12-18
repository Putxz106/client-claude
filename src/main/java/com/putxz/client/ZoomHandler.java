package com.putxz.client;

import net.minecraft.client.Minecraft;

public final class ZoomHandler {
    private static double level = 2.0;
    private static double smooth = 1.0;
    private static boolean wasActive = false;

    private ZoomHandler() {}

    public static boolean isActive() {
        Minecraft mc = Minecraft.getInstance();
        return PutxzConfig.get().zoom && PutxzClient.ZOOM_KEY != null
                && PutxzClient.ZOOM_KEY.isDown() && mc.screen == null;
    }

    public static void tick() {
        boolean active = isActive();
        if (active && !wasActive) level = PutxzConfig.get().zoomDefault;
        wasActive = active;
        double target = active ? level : 1.0;
        smooth += (target - smooth) * 0.5;
        if (!active && Math.abs(smooth - 1.0) < 0.005) smooth = 1.0;
    }

    public static double factor() {
        return smooth;
    }

    /** @return true kalau scroll dipakai untuk zoom (event dibatalkan) */
    public static boolean onScroll(double dy) {
        if (!isActive() || dy == 0) return false;
        double max = PutxzConfig.get().zoomMax;
        level = Math.max(1.0, Math.min(max, level + Math.signum(dy) * 0.25));
        return true;
    }
}
