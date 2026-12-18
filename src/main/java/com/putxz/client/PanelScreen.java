package com.putxz.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class PanelScreen extends Screen {
    public PanelScreen() {
        super(Component.literal("PUTXZ CILENT"));
    }

    @Override
    protected void init() {
        PutxzConfig c = PutxzConfig.get();
        int x = this.width / 2 - 100;
        int y = this.height / 4;
        int step = 24;

        toggle(x, y, "FPS Boost (hapus efek)", () -> c.fpsBoost, v -> c.fpsBoost = v);
        toggle(x, y + step, "Indikator Shield", () -> c.shieldIndicator, v -> c.shieldIndicator = v);
        toggle(x, y + step * 2, "Anti-Lag Entity", () -> c.entityCull, v -> c.entityCull = v);
        toggle(x, y + step * 3, "Indikator Minecart", () -> c.minecartCounter, v -> c.minecartCounter = v);
        toggle(x, y + step * 4, "Zoom (tahan C)", () -> c.zoom, v -> c.zoom = v);

        this.addRenderableWidget(Button.builder(Component.literal("Selesai"), b -> this.onClose())
                .bounds(x, y + step * 5 + 6, 200, 20).build());
    }

    private void toggle(int x, int y, String label, BooleanSupplier get, Consumer<Boolean> set) {
        Button b = Button.builder(text(label, get.getAsBoolean()), btn -> {
            set.accept(!get.getAsBoolean());
            btn.setMessage(text(label, get.getAsBoolean()));
            PutxzConfig.get().save();
        }).bounds(x, y, 200, 20).build();
        this.addRenderableWidget(b);
    }

    private static Component text(String label, boolean on) {
        return Component.literal(label + ": " + (on ? "ON" : "OFF"))
                .withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(this.font, this.title, this.width / 2, this.height / 4 - 20, 0xFFFFFFFF);
    }

    @Override
    public void removed() {
        PutxzConfig.get().save();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
