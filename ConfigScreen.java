package com.itemscaler.gui;

import com.itemscaler.CrosshairRenderer;
import com.itemscaler.HitColor;
import com.itemscaler.ModConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.text.Text;

public class ConfigScreen extends Screen {
    private enum Tab { ITEM, CROSSHAIR, HIT }

    private static Tab tab = Tab.ITEM;
    private final Screen parent;

    private static final int ROW = 24;
    private static final int TOP = 60;

    public ConfigScreen(Screen parent) {
        super(Text.literal("Item Scaler Ayarları"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int cx = this.width / 2;

        // Sekmeler
        addTabButton("Item Boyutu", Tab.ITEM, cx - 155, 100);
        addTabButton("Crosshair", Tab.CROSSHAIR, cx - 50, 100);
        addTabButton("Vuruş Rengi", Tab.HIT, cx + 55, 100);

        switch (tab) {
            case ITEM -> initItemTab(cx);
            case CROSSHAIR -> initCrosshairTab(cx);
            case HIT -> initHitTab(cx);
        }

        // Alt butonlar
        addDrawableChild(ButtonWidget.builder(Text.literal("Bu Sekmeyi Sıfırla"), b -> {
            resetCurrentTab();
            clearAndInit();
        }).dimensions(cx - 155, this.height - 28, 150, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Bitti"), b -> close())
                .dimensions(cx + 5, this.height - 28, 150, 20).build());
    }

    private void addTabButton(String name, Tab target, int x, int w) {
        ButtonWidget btn = ButtonWidget.builder(Text.literal(name), b -> {
            tab = target;
            clearAndInit();
        }).dimensions(x, 30, w, 20).build();
        btn.active = tab != target;
        addDrawableChild(btn);
    }

    // ---------- Item ----------
    private void initItemTab(int cx) {
        ModConfig c = ModConfig.INSTANCE;
        int x = cx - 100;
        addDrawableChild(new ConfigSlider(x, TOP, 200, "Genişlik (X)", 0.1, 3.0, c.itemScaleX, false,
                v -> c.itemScaleX = (float) v));
        addDrawableChild(new ConfigSlider(x, TOP + ROW, 200, "Yükseklik (Y)", 0.1, 3.0, c.itemScaleY, false,
                v -> c.itemScaleY = (float) v));
        addDrawableChild(new ConfigSlider(x, TOP + ROW * 2, 200, "Uzunluk (Z)", 0.1, 3.0, c.itemScaleZ, false,
                v -> c.itemScaleZ = (float) v));
    }

    // ---------- Crosshair ----------
    private void initCrosshairTab(int cx) {
        ModConfig c = ModConfig.INSTANCE;
        int lx = cx - 155;
        int rx = cx + 5;
        int w = 150;

        addDrawableChild(CyclingButtonWidget.onOffBuilder(c.customCrosshair)
                .build(lx, TOP, w, 20, Text.literal("Özel Crosshair"), (b, v) -> c.customCrosshair = v));
        addDrawableChild(new ConfigSlider(lx, TOP + ROW, w, "Uzunluk", 0, 20, c.crosshairLength, true,
                v -> c.crosshairLength = (int) v));
        addDrawableChild(new ConfigSlider(lx, TOP + ROW * 2, w, "Kalınlık", 1, 6, c.crosshairThickness, true,
                v -> c.crosshairThickness = (int) v));
        addDrawableChild(new ConfigSlider(lx, TOP + ROW * 3, w, "Boşluk", 0, 15, c.crosshairGap, true,
                v -> c.crosshairGap = (int) v));
        addDrawableChild(CyclingButtonWidget.onOffBuilder(c.crosshairDot)
                .build(lx, TOP + ROW * 4, w, 20, Text.literal("Orta Nokta"), (b, v) -> c.crosshairDot = v));

        addDrawableChild(CyclingButtonWidget.onOffBuilder(c.crosshairOutline)
                .build(rx, TOP, w, 20, Text.literal("Kenarlık"), (b, v) -> c.crosshairOutline = v));
        addColorSliders(rx, TOP + ROW, w, c.crosshairColor, col -> c.crosshairColor = col,
                () -> c.crosshairColor);
    }

    // ---------- Vuruş rengi ----------
    private void initHitTab(int cx) {
        ModConfig c = ModConfig.INSTANCE;
        addColorSliders(cx - 100, TOP, 200, c.hitColor, col -> {
            c.hitColor = col;
            HitColor.apply();
        }, () -> c.hitColor);
    }

    private void addColorSliders(int x, int y, int w, int initial,
                                 java.util.function.IntConsumer set,
                                 java.util.function.IntSupplier get) {
        String[] names = {"Kırmızı", "Yeşil", "Mavi", "Opaklık"};
        int[] shifts = {16, 8, 0, 24};
        for (int i = 0; i < 4; i++) {
            int shift = shifts[i];
            addDrawableChild(new ConfigSlider(x, y + ROW * i, w, names[i], 0, 255,
                    ModConfig.getChannel(initial, shift), true,
                    v -> set.accept(ModConfig.setChannel(get.getAsInt(), shift, (int) v))));
        }
    }

    private void resetCurrentTab() {
        ModConfig c = ModConfig.INSTANCE;
        ModConfig d = new ModConfig();
        switch (tab) {
            case ITEM -> {
                c.itemScaleX = d.itemScaleX;
                c.itemScaleY = d.itemScaleY;
                c.itemScaleZ = d.itemScaleZ;
            }
            case CROSSHAIR -> {
                c.customCrosshair = d.customCrosshair;
                c.crosshairLength = d.crosshairLength;
                c.crosshairThickness = d.crosshairThickness;
                c.crosshairGap = d.crosshairGap;
                c.crosshairDot = d.crosshairDot;
                c.crosshairOutline = d.crosshairOutline;
                c.crosshairColor = d.crosshairColor;
            }
            case HIT -> {
                c.hitColor = d.hitColor;
                HitColor.apply();
            }
        }
        ModConfig.save();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int cx = this.width / 2;
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, cx, 12, 0xFFFFFF);

        ModConfig c = ModConfig.INSTANCE;
        switch (tab) {
            case ITEM -> context.drawCenteredTextWithShadow(this.textRenderer,
                    Text.literal("Eldeki itemin boyutunu ayarla (1.00 = normal)"),
                    cx, TOP + ROW * 3 + 10, 0xAAAAAA);
            case CROSSHAIR -> {
                int py = TOP + ROW * 5 + 30;
                context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Önizleme"),
                        cx, py - 25, 0xAAAAAA);
                context.fill(cx - 30, py - 15, cx + 30, py + 15, 0xFF404040);
                CrosshairRenderer.draw(context, cx, py);
            }
            case HIT -> {
                int py = TOP + ROW * 4 + 10;
                context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Önizleme"),
                        cx, py, 0xAAAAAA);
                context.fill(cx - 30, py + 12, cx + 30, py + 42, 0xFFFFFFFF);
                context.fill(cx - 30, py + 12, cx + 30, py + 42, c.hitColor);
            }
        }
    }

    @Override
    public void close() {
        ModConfig.save();
        if (this.client != null) this.client.setScreen(parent);
    }
}
