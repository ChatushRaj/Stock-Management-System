/*
 * Copyright (c) 2026 Chatush Raj Thotamsetty. All rights reserved.
 * Not licensed for reuse - see LICENSE in the repository root.
 */
package MainFiles;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 * Centralized visual theme for the whole application.
 *
 * Rather than hand-editing the generated GroupLayout code inside every
 * screen's initComponents() (which NetBeans regenerates from the matching
 * .form file and would silently discard on the next GUI Builder save),
 * this class applies a consistent, modern color/typography palette at the
 * Swing UIManager level, plus a small helper to style JTables uniformly.
 * This keeps every screen visually consistent and NetBeans-safe.
 *
 * @author Chatush Raj
 */
public final class AppTheme {

    // --- Palette: a clean, professional slate-and-teal business look ---
    public static final Color PRIMARY_DARK   = new Color(0x1F2937); // slate navy (headers, nav)
    public static final Color PRIMARY        = new Color(0x2563EB); // accent blue (primary actions)
    public static final Color PRIMARY_HOVER  = new Color(0x1D4ED8);
    public static final Color ACCENT         = new Color(0x0EA5A4); // teal accent
    public static final Color SURFACE        = new Color(0xF8FAFC); // app background
    public static final Color CARD           = Color.WHITE;
    public static final Color BORDER         = new Color(0xE2E8F0);
    public static final Color TEXT_PRIMARY   = new Color(0x1E293B);
    public static final Color TEXT_MUTED     = new Color(0x64748B);
    public static final Color TABLE_STRIPE   = new Color(0xF1F5F9);
    public static final Color TABLE_HEADER_BG   = new Color(0xE2E8F0); // light slate header band
    public static final Color TABLE_HEADER_TEXT = new Color(0x0F172A); // near-black header text
    public static final Color TABLE_SELECTION = new Color(0xDBEAFE);
    public static final Color SUCCESS        = new Color(0x16A34A);
    public static final Color DANGER         = new Color(0xDC2626);

    private static final String BASE_FONT_NAME = "Segoe UI";
    private static boolean applied = false;

    private AppTheme() {
        // utility class
    }

    /**
     * Installs the Nimbus look-and-feel with a customized, professional
     * color/typography palette. Safe to call multiple times - only applies
     * once per JVM. Should be called once, before any window is created
     * (i.e. at the very start of the application's main method).
     */
    public static synchronized void apply() {
        if (applied) {
            return;
        }
        applied = true;

        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // Fall back silently to the platform default look and feel.
        }

        Font baseFont = pickAvailableFont(Font.PLAIN, 13);
        Font boldFont = pickAvailableFont(Font.BOLD, 13);

        // General surfaces
        UIManager.put("control", SURFACE);
        UIManager.put("nimbusBase", PRIMARY_DARK);
        UIManager.put("nimbusBlueGrey", new Color(0xCBD5E1));
        UIManager.put("nimbusFocus", PRIMARY);
        UIManager.put("nimbusSelectionBackground", PRIMARY);
        UIManager.put("nimbusSelectedText", Color.WHITE);
        UIManager.put("text", TEXT_PRIMARY);
        UIManager.put("textForeground", TEXT_PRIMARY);
        UIManager.put("info", CARD);

        // Buttons
        UIManager.put("Button.font", boldFont);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("nimbusOrange", PRIMARY); // Nimbus derives default button color from this key

        // Labels / text fields
        UIManager.put("Label.font", baseFont);
        UIManager.put("Label.foreground", TEXT_PRIMARY);
        UIManager.put("TextField.font", baseFont);
        UIManager.put("PasswordField.font", baseFont);
        UIManager.put("TextArea.font", baseFont);

        // Tables
        UIManager.put("Table.font", baseFont);
        UIManager.put("Table.gridColor", BORDER);
        UIManager.put("Table.selectionBackground", TABLE_SELECTION);
        UIManager.put("Table.selectionForeground", TEXT_PRIMARY);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("TableHeader.font", boldFont);
        UIManager.put("TableHeader.background", TABLE_HEADER_BG);
        UIManager.put("TableHeader.foreground", TABLE_HEADER_TEXT);

        // Scroll panes / panels
        UIManager.put("ScrollPane.background", SURFACE);
        UIManager.put("Panel.background", SURFACE);
    }

    private static Font pickAvailableFont(int style, int size) {
        String[] preferred = {BASE_FONT_NAME, "Arial", "SansSerif"};
        for (String name : preferred) {
            Font f = new Font(name, style, size);
            if (f.getFamily().equalsIgnoreCase(name) || name.equals("SansSerif")) {
                return f;
            }
        }
        return new Font(Font.SANS_SERIF, style, size);
    }

    /**
     * Applies consistent, modern styling to a results/data JTable: header
     * colors, row height, grid color, selection color, and alternating
     * row shading for readability. Call this once after initComponents()
     * in any screen that shows a JTable.
     */
    public static void styleTable(JTable table) {
        if (table == null) {
            return;
        }
        table.setRowHeight(26);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);
        table.setSelectionBackground(TABLE_SELECTION);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setIntercellSpacing(new java.awt.Dimension(0, 1));

        JTableHeader header = table.getTableHeader();
        if (header != null) {
            header.setBackground(TABLE_HEADER_BG);
            header.setForeground(TABLE_HEADER_TEXT);
            header.setFont(header.getFont().deriveFont(Font.BOLD));
            header.setPreferredSize(new java.awt.Dimension(header.getPreferredSize().width, 30));
            // Paint the header cells ourselves: some look-and-feels (Nimbus, Windows) ignore
            // setBackground on headers, which left white text on a light grey band.
            final Font headerFont = header.getFont();
            header.setDefaultRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                        boolean hasFocus, int row, int column) {
                    super.getTableCellRendererComponent(tbl, value, false, false, row, column);
                    setOpaque(true);
                    setBackground(TABLE_HEADER_BG);
                    setForeground(TABLE_HEADER_TEXT);
                    setFont(headerFont);
                    setHorizontalAlignment(LEFT);
                    setBorder(javax.swing.BorderFactory.createCompoundBorder(
                            javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 1, BORDER),
                            javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8)));
                    return this;
                }
            });
        }

        DefaultTableCellRenderer stripedRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? CARD : TABLE_STRIPE);
                    c.setForeground(TEXT_PRIMARY);
                } else {
                    c.setBackground(TABLE_SELECTION);
                    c.setForeground(TEXT_PRIMARY);
                }
                return c;
            }
        };

        for (int i = 0; i < table.getColumnModel().getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(stripedRenderer);
        }
    }

    /**
     * Styles a left-aligned, icon+text sidebar navigation button (flat,
     * transparent background, white text, hover highlight) - used for the
     * dashboard's ERP-style side navigation instead of a row of plain
     * colored buttons.
     */
    public static void styleSidebarButton(javax.swing.AbstractButton button) {
        if (button == null) {
            return;
        }
        button.setForeground(Color.WHITE);
        button.setFont(pickAvailableFont(Font.PLAIN, 14));
        button.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        button.setIconTextGap(12);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 20));
        button.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 46));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setOpaque(true);
                button.setContentAreaFilled(true);
                button.setBackground(new Color(0x334155));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setOpaque(false);
                button.setContentAreaFilled(false);
            }
        });
    }

    /**
     * Convenience: run styleTable after the component hierarchy has fully
     * laid out, which avoids header/column sizing races on some platforms.
     */
    public static void styleTableLater(JTable table) {
        SwingUtilities.invokeLater(() -> styleTable(table));
    }

    /**
     * Styles a primary-action button (e.g. dashboard navigation buttons,
     * "Login", "Add to Cart") with a flat, modern fill color, white text,
     * comfortable padding, and a subtle hover effect.
     */
    public static void styleActionButton(javax.swing.AbstractButton button) {
        if (button == null) {
            return;
        }
        button.setBackground(PRIMARY);
        button.setForeground(Color.WHITE);
        button.setFont(pickAvailableFont(Font.BOLD, Math.max(button.getFont().getSize(), 14)));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 22, 10, 22));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(PRIMARY_HOVER);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(PRIMARY);
            }
        });
    }

    /**
     * Styles a secondary/neutral button (e.g. "Back", "Clear") - same shape
     * language as styleActionButton but a muted, low-emphasis color so it
     * doesn't visually compete with the primary action on the same screen.
     */
    public static void styleSecondaryButton(javax.swing.AbstractButton button) {
        if (button == null) {
            return;
        }
        button.setBackground(new Color(0xE2E8F0));
        button.setForeground(TEXT_PRIMARY);
        button.setFont(pickAvailableFont(Font.BOLD, Math.max(button.getFont().getSize(), 14)));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 22, 10, 22));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(0xCBD5E1));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(0xE2E8F0));
            }
        });
    }

    /**
     * Styles a page/section heading label: bold, dark slate text, clean
     * sans-serif font - used for screen titles like "Search Product".
     */
    public static void styleHeading(javax.swing.JLabel label) {
        if (label == null) {
            return;
        }
        label.setFont(pickAvailableFont(Font.BOLD, Math.max(label.getFont().getSize(), 22)));
        label.setForeground(PRIMARY_DARK);
    }

    /**
     * Applies the app's surface background color to a container (panel,
     * content pane, frame) so every screen shares the same clean backdrop
     * instead of the mismatched bright colors some screens originally had.
     */
    public static void styleSurface(java.awt.Container container) {
        if (container == null) {
            return;
        }
        container.setBackground(SURFACE);
    }

    /**
     * A flat "card" panel with a soft rounded-rectangle background and a
     * thin border - the basic building block of the redesigned screens
     * (forms, tables, and summaries are all placed inside cards instead of
     * floating directly on the window background).
     */
    public static class RoundedPanel extends javax.swing.JPanel {
        private static final long serialVersionUID = 1L;
        private final int arc;

        public RoundedPanel() {
            this(16);
        }

        public RoundedPanel(int arc) {
            this.arc = arc;
            setOpaque(false);
            setBackground(CARD);
        }

        @Override
        protected void paintComponent(java.awt.Graphics g) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.setColor(BORDER);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * A thin colored accent panel, used for header/sidebar bands.
     */
    public static class AccentPanel extends javax.swing.JPanel {
        private static final long serialVersionUID = 1L;

        public AccentPanel(java.awt.Color color) {
            setBackground(color);
            setOpaque(true);
        }
    }

    /**
     * Fades a window in over ~180ms when shown, instead of it just
     * appearing instantly. Degrades gracefully (shows instantly, no error)
     * on platforms/situations where per-pixel window opacity isn't
     * supported.
     */
    public static void fadeIn(java.awt.Window window) {
        if (window == null) {
            return;
        }
        try {
            window.setOpacity(0f);
            final float[] opacity = {0f};
            javax.swing.Timer timer = new javax.swing.Timer(15, null);
            timer.addActionListener(e -> {
                opacity[0] += 0.12f;
                if (opacity[0] >= 1f) {
                    opacity[0] = 1f;
                    window.setOpacity(1f);
                    timer.stop();
                } else {
                    window.setOpacity(opacity[0]);
                }
            });
            timer.start();
        } catch (Exception ex) {
            // Per-pixel translucency isn't supported here (varies by platform/
            // window manager) - just show the window normally.
            window.setOpacity(1f);
        }
    }

    /**
     * Adds a soft "lift" hover effect to a card: border color deepens
     * slightly on mouse-over. Used for clickable dashboard cards.
     */
    public static void addHoverLift(javax.swing.JComponent card) {
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(TABLE_STRIPE);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(CARD);
            }
        });
    }
}
