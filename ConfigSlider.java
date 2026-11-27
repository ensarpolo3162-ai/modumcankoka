package com.itemscaler.gui;

import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.function.DoubleConsumer;

public class ConfigSlider extends SliderWidget {
    private final String label;
    private final double min;
    private final double max;
    private final boolean integer;
    private final DoubleConsumer setter;

    public ConfigSlider(int x, int y, int width, String label, double min, double max,
                        double current, boolean integer, DoubleConsumer setter) {
        super(x, y, width, 20, Text.empty(), clamp((current - min) / (max - min)));
        this.label = label;
        this.min = min;
        this.max = max;
        this.integer = integer;
        this.setter = setter;
        updateMessage();
    }

    private static double clamp(double d) {
        return Math.max(0.0, Math.min(1.0, d));
    }

    private double realValue() {
        double v = min + (max - min) * value;
        return integer ? Math.round(v) : Math.round(v * 100.0) / 100.0;
    }

    @Override
    protected void updateMessage() {
        double v = realValue();
        String shown = integer ? String.valueOf((int) v) : String.format("%.2f", v);
        setMessage(Text.literal(label + ": " + shown));
    }

    @Override
    protected void applyValue() {
        setter.accept(realValue());
    }
}
