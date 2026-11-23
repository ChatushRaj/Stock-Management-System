/*
 * Copyright (c) 2026 Chatush Raj Thotamsetty. All rights reserved.
 * Not licensed for reuse - see LICENSE in the repository root.
 */
package MainFiles;

import java.awt.BasicStroke;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.Icon;

/**
 * A small set of flat, single-color vector icons drawn directly with
 * Graphics2D. This avoids depending on any external icon pack or network
 * asset while still giving every screen recognizable, professional icons
 * instead of plain text-only buttons.
 *
 * @author Chatush Raj
 */
public final class AppIcons {

    private AppIcons() {
        // utility class
    }

    private interface Painter {
        void paint(Graphics2D g, int size);
    }

    private static Icon icon(int size, java.awt.Color color, Painter painter) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.translate(x, y);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                painter.paint(g2, size);
                g2.dispose();
            }
            @Override public int getIconWidth() { return size; }
            @Override public int getIconHeight() { return size; }
        };
    }

    public static Icon search(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            int r = (int) (s * 0.32);
            g.drawOval(2, 2, r, r);
            g.drawLine(2 + (int) (r * 0.85), 2 + (int) (r * 0.85), s - 3, s - 3);
        });
    }

    public static Icon cart(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            Path2D p = new Path2D.Double();
            p.moveTo(s * 0.10, s * 0.15);
            p.lineTo(s * 0.22, s * 0.15);
            p.lineTo(s * 0.34, s * 0.62);
            p.lineTo(s * 0.82, s * 0.62);
            p.lineTo(s * 0.92, s * 0.30);
            p.lineTo(s * 0.28, s * 0.30);
            g.draw(p);
            g.fill(new Ellipse2D.Double(s * 0.36, s * 0.75, s * 0.12, s * 0.12));
            g.fill(new Ellipse2D.Double(s * 0.72, s * 0.75, s * 0.12, s * 0.12));
        });
    }

    public static Icon addPlus(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.drawLine(s / 2, (int) (s * 0.18), s / 2, (int) (s * 0.82));
            g.drawLine((int) (s * 0.18), s / 2, (int) (s * 0.82), s / 2);
        });
    }

    public static Icon back(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.drawLine((int) (s * 0.68), (int) (s * 0.18), (int) (s * 0.30), s / 2);
            g.drawLine((int) (s * 0.30), s / 2, (int) (s * 0.68), (int) (s * 0.82));
        });
    }

    public static Icon logout(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.draw(new RoundRectangle2D.Double(s * 0.16, s * 0.14, s * 0.4, s * 0.72, 4, 4));
            g.drawLine((int) (s * 0.40), s / 2, (int) (s * 0.88), s / 2);
            g.drawLine((int) (s * 0.68), (int) (s * 0.32), (int) (s * 0.88), s / 2);
            g.drawLine((int) (s * 0.68), (int) (s * 0.68), (int) (s * 0.88), s / 2);
        });
    }

    public static Icon inventoryBox(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.draw(new RoundRectangle2D.Double(s * 0.14, s * 0.30, s * 0.72, s * 0.56, 3, 3));
            g.drawLine((int) (s * 0.14), (int) (s * 0.46), (int) (s * 0.86), (int) (s * 0.46));
            g.drawLine(s / 2, (int) (s * 0.30), s / 2, (int) (s * 0.86));
            g.drawLine((int) (s * 0.30), (int) (s * 0.30), s / 2, (int) (s * 0.14));
            g.drawLine((int) (s * 0.70), (int) (s * 0.30), s / 2, (int) (s * 0.14));
        });
    }

    public static Icon purchase(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.draw(new RoundRectangle2D.Double(s * 0.20, s * 0.10, s * 0.60, s * 0.78, 4, 4));
            g.drawLine((int) (s * 0.34), (int) (s * 0.34), (int) (s * 0.66), (int) (s * 0.34));
            g.drawLine((int) (s * 0.34), (int) (s * 0.50), (int) (s * 0.66), (int) (s * 0.50));
            g.drawLine((int) (s * 0.34), (int) (s * 0.66), (int) (s * 0.54), (int) (s * 0.66));
        });
    }

    public static Icon returnArrow(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            Path2D p = new Path2D.Double();
            p.moveTo(s * 0.80, s * 0.30);
            p.curveTo(s * 0.80, s * 0.15, s * 0.55, s * 0.10, s * 0.35, s * 0.20);
            p.curveTo(s * 0.18, s * 0.28, s * 0.14, s * 0.55, s * 0.25, s * 0.70);
            g.draw(p);
            g.drawLine((int) (s * 0.25), (int) (s * 0.70), (int) (s * 0.10), (int) (s * 0.62));
            g.drawLine((int) (s * 0.25), (int) (s * 0.70), (int) (s * 0.28), (int) (s * 0.52));
        });
    }

    public static Icon trackChart(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.drawLine((int) (s * 0.15), (int) (s * 0.85), (int) (s * 0.85), (int) (s * 0.85));
            g.drawLine((int) (s * 0.15), (int) (s * 0.85), (int) (s * 0.15), (int) (s * 0.15));
            Path2D p = new Path2D.Double();
            p.moveTo(s * 0.25, s * 0.65);
            p.lineTo(s * 0.42, s * 0.45);
            p.lineTo(s * 0.58, s * 0.58);
            p.lineTo(s * 0.80, s * 0.25);
            g.draw(p);
        });
    }

    public static Icon home(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            Path2D p = new Path2D.Double();
            p.moveTo(s * 0.14, s * 0.50);
            p.lineTo(s * 0.50, s * 0.16);
            p.lineTo(s * 0.86, s * 0.50);
            g.draw(p);
            g.draw(new java.awt.geom.Rectangle2D.Double(s * 0.26, s * 0.50, s * 0.48, s * 0.36));
        });
    }

    public static Icon approveCheck(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.draw(new Ellipse2D.Double(s * 0.10, s * 0.10, s * 0.80, s * 0.80));
            g.drawLine((int) (s * 0.30), (int) (s * 0.52), (int) (s * 0.44), (int) (s * 0.66));
            g.drawLine((int) (s * 0.44), (int) (s * 0.66), (int) (s * 0.72), (int) (s * 0.34));
        });
    }

    public static Icon user(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.draw(new Ellipse2D.Double(s * 0.32, s * 0.14, s * 0.36, s * 0.36));
            Path2D p = new Path2D.Double();
            p.moveTo(s * 0.16, s * 0.86);
            p.curveTo(s * 0.16, s * 0.62, s * 0.32, s * 0.54, s * 0.50, s * 0.54);
            p.curveTo(s * 0.68, s * 0.54, s * 0.84, s * 0.62, s * 0.84, s * 0.86);
            g.draw(p);
        });
    }

    public static Icon lock(int size, java.awt.Color color) {
        return icon(size, color, (g, s) -> {
            g.draw(new RoundRectangle2D.Double(s * 0.20, s * 0.46, s * 0.60, s * 0.42, 4, 4));
            Path2D p = new Path2D.Double();
            p.moveTo(s * 0.30, s * 0.46);
            p.lineTo(s * 0.30, s * 0.32);
            p.curveTo(s * 0.30, s * 0.14, s * 0.70, s * 0.14, s * 0.70, s * 0.32);
            p.lineTo(s * 0.70, s * 0.46);
            g.draw(p);
        });
    }
}
