package com.putxz.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Config sederhana (JSON) di folder config/putxzclient.json */
public final class PutxzConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("putxzclient.json");

    public boolean fpsBoost = true;          // hapus partikel/efek visual
    public boolean shieldIndicator = true;   // shield merah/hijau
    public boolean entityCull = true;        // anti-lag item/arrow/minecart/armor stand
    public boolean minecartCounter = true;   // indikator jumlah minecart di rail
    public boolean zoom = true;

    public double zoomDefault = 2.0;
    public double zoomMax = 5.0;
    public int cullDistance = 24;            // blok
    public int heavyEntityBudget = 200;      // max entity berat dirender per frame

    private static PutxzConfig instance;

    public static PutxzConfig get() {
        if (instance == null) instance = load();
        return instance;
    }

    private static PutxzConfig load() {
        try {
            if (Files.exists(FILE)) {
                PutxzConfig c = GSON.fromJson(Files.readString(FILE), PutxzConfig.class);
                if (c != null) return c;
            }
        } catch (Exception ignored) {
        }
        PutxzConfig c = new PutxzConfig();
        c.save();
        return c;
    }

    public void save() {
        try {
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException ignored) {
        }
    }
}
