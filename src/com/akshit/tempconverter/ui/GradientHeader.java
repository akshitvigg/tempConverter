package com.akshit.tempconverter.ui;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class GradientHeader extends JPanel {
    private final JLabel titleLabel;

    public GradientHeader(String title) {
        setLayout(new BorderLayout());
        titleLabel = new JLabel(title, SwingConstants.LEFT);
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel, BorderLayout.WEST);
        setOpaque(false);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16));
    }

    public JLabel getTitleLabel() { return titleLabel; }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            Color c1 = Theme.accent();
            Color c2 = Theme.accentHover();
            GradientPaint gp = new GradientPaint(0, 0, c1, w, h, c2);
            g2.setPaint(gp);
            g2.fillRect(0, 0, w, h);
        } finally {
            g2.dispose();
        }
        super.paintComponent(g);
    }
}


