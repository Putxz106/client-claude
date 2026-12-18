package com.putxz.client;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class PutxzHud implements HudElement {
    private static final int RED = 0x99FF0000;
    private static final int GREEN = 0x9900CC00;

    @Override
    public void render(GuiGraphics g, DeltaTracker delta) {
        EntityKinds.resetBudget(); // sekali per frame

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer p = mc.player;
        if (p == null || mc.options.hideGui) return;
        PutxzConfig cfg = PutxzConfig.get();
        int w = mc.getWindow().getGuiScaledWidth();
        int h = mc.getWindow().getGuiScaledHeight();

        if (cfg.shieldIndicator) {
            for (int i = 0; i < 9; i++) {
                tint(g, p, p.getInventory().getItem(i), w / 2 - 90 + i * 20 + 2, h - 19);
            }
            int ox = p.getMainArm() == HumanoidArm.RIGHT ? w / 2 - 91 - 26 : w / 2 + 91 + 10;
            tint(g, p, p.getOffhandItem(), ox, h - 19);

            ItemStack main = p.getMainHandItem();
            ItemStack off = p.getOffhandItem();
            ItemStack held = main.is(Items.SHIELD) ? main : (off.is(Items.SHIELD) ? off : ItemStack.EMPTY);
            if (!held.isEmpty()) {
                boolean cd = p.getCooldowns().isOnCooldown(held);
                g.fill(w / 2 + 8, h / 2 - 3, w / 2 + 14, h / 2 + 3, cd ? 0xFFFF2020 : 0xFF20DD20);
            }
        }

        int carts = MinecartScanner.getCount();
        if (cfg.minecartCounter && carts >= 0) {
            g.drawCenteredString(mc.font, "Minecart: " + carts, w / 2, h / 2 - 30, 0xFFFFD54F);
        }
    }

    private void tint(GuiGraphics g, LocalPlayer p, ItemStack s, int x, int y) {
        if (s.isEmpty() || !s.is(Items.SHIELD)) return;
        boolean cd = p.getCooldowns().isOnCooldown(s);
        g.fill(x, y, x + 16, y + 16, cd ? RED : GREEN);
    }
}
