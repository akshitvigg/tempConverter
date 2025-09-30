package com.akshit.tempconverter.ui;

import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class ThemedButton extends JButton {
    public enum Variant { PRIMARY, SECONDARY, DANGER }

    private final Variant variant;
    private boolean hovered = false;

    public ThemedButton(String text, Variant variant) {
        super(text);
        this.variant = variant;
        setOpaque(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        Font baseFont = UIManager.getFont("Label.font");
        if (baseFont != null) setFont(baseFont.deriveFont(14f));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
            @Override
            public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            int arc = Math.min(h, 36);

            Color bg;
            Color border;
            Color fg;

            switch (variant) {
                case PRIMARY -> {
                    bg = hovered ? Theme.accentHover() : Theme.accent();
                    border = bg.darker();
                    fg = Color.WHITE;
                }
                case DANGER -> {
                    bg = hovered ? Theme.danger().darker() : Theme.danger();
                    border = bg.darker();
                    fg = Color.WHITE;
                }
                default -> {
                    bg = hovered ? Theme.border() : Theme.card();
                    border = Theme.border();
                    fg = Theme.textPrimary();
                }
            }

            RoundRectangle2D r = new RoundRectangle2D.Float(0, 0, w - 1, h - 1, arc, arc);
            g2.setColor(bg);
            g2.fill(r);
            g2.setColor(border);
            g2.setStroke(new BasicStroke(1.2f));
            g2.draw(r);

            setForeground(fg);
            super.paintComponent(g);
        } finally {
            g2.dispose();
        }
    }
}


