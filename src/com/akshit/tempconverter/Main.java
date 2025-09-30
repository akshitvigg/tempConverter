package com.akshit.tempconverter;

import com.akshit.tempconverter.ui.TemperatureConverterFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        setSystemLookAndFeel();
        SwingUtilities.invokeLater(() -> {
            TemperatureConverterFrame frame = new TemperatureConverterFrame();
            frame.pack();
            frame.setVisible(true);
        });
    }

    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
    }
}


