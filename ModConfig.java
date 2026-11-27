package com.itemscaler;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("itemscaler.json");

    public static ModConfig INSTANCE = new ModConfig();

    // Item boyutu (X = genişlik, Y = yükseklik, Z = uzunluk)
    public float itemScaleX = 1.0f;
    public float itemScaleY = 1.0f;
    public float itemScaleZ = 1.0f;

    // Crosshair
    public boolean customCrosshair = false;
    public int crosshairLength = 5;
    public int crosshairThickness = 1;
    public int crosshairGap = 2;
    public boolean crosshairDot = false;
    public boolean crosshairOutline = true;
    public int crosshairColor = 0xFFFFFFFF; // ARGB

    // Vuruş (hasar) rengi - vanilla: 0xB2FF0000
    public int hitColor = 0xB2FF0000; // ARGB

    public static void load() {
        try {
            if (Files.exists(PATH)) {
                try (Reader r = Files.newBufferedReader(PATH)) {
                    ModConfig loaded = GSON.fromJson(r, ModConfig.class);
                    if (loaded != null) INSTANCE = loaded;
                }
            }
        } catch (Exception e) {
            ItemScalerClient.LOGGER.error("Config okunamadı", e);
        }
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(PATH.getParent());
            try (Writer w = Files.newBufferedWriter(PATH)) {
                GSON.toJson(INSTANCE, w);
            }
        } catch (Exception e) {
            ItemScalerClient.LOGGER.error("Config kaydedilemedi", e);
        }
    }

    public static void reset() {
        INSTANCE = new ModConfig();
        save();
    }

    // ARGB renk yardımcıları (shift: A=24, R=16, G=8, B=0)
    public static int getChannel(int color, int shift) {
        return (color >> shift) & 0xFF;
    }

    public static int setChannel(int color, int shift, int value) {
        value = Math.max(0, Math.min(255, value));
        return (color & ~(0xFF << shift)) | (value << shift);
    }
}
