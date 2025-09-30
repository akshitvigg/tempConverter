package com.akshit.tempconverter.ui;

import java.awt.Color;
import java.awt.Font;

public final class Theme {
    public enum Mode { LIGHT, DARK }

    private static Mode currentMode = Mode.LIGHT;

    public static Mode getMode() {
        return currentMode;
    }

    public static void toggle() {
        currentMode = (currentMode == Mode.LIGHT) ? Mode.DARK : Mode.LIGHT;
    }

    public static Color bg() {
        return currentMode == Mode.LIGHT ? new Color(0xF5F7FA) : new Color(0x121212);
    }

    public static Color card() {
        return currentMode == Mode.LIGHT ? Color.WHITE : new Color(0x1E1E1E);
    }

    public static Color textPrimary() {
        return currentMode == Mode.LIGHT ? new Color(0x111827) : new Color(0xE5E7EB);
    }

    public static Color textSecondary() {
        return currentMode == Mode.LIGHT ? new Color(0x4B5563) : new Color(0x9CA3AF);
    }

    public static Color accent() {
        return new Color(0x2563EB); // blue-600
    }

    public static Color accentHover() {
        return new Color(0x1D4ED8); // blue-700
    }

    public static Color danger() {
        return new Color(0xDC2626); // red-600
    }

    public static Color border() {
        return currentMode == Mode.LIGHT ? new Color(0xE5E7EB) : new Color(0x374151);
    }

    public static Font titleFont(Font base) {
        return base.deriveFont(Font.BOLD, 20f);
    }

    private Theme() {}
}


