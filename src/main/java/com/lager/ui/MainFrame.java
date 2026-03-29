package com.lager.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {

    // Dunkles modernes Farbschema
    private static final Color BG_DARK     = new Color(30, 30, 46);
    private static final Color BG_CARD     = new Color(49, 50, 68);
    private static final Color ACCENT_BLUE = new Color(137, 180, 250);
    private static final Color TEXT_WHITE  = new Color(205, 214, 244);
    private static final Color TEXT_GRAY   = new Color(147, 153, 178);

    public MainFrame() {
        setTitle("Lagerverwaltung");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Hauptpanel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_DARK);
        mainPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        // Titel
        JPanel titelPanel = new JPanel(new BorderLayout());
        titelPanel.setBackground(BG_DARK);
        titelPanel.setBorder(new EmptyBorder(0, 0, 30, 0));

        JLabel emojiLabel = new JLabel("📦", SwingConstants.CENTER);
        emojiLabel.setFont(new Font("Arial", Font.PLAIN, 48));

        JLabel titelLabel = new JLabel("Lagerverwaltung", SwingConstants.CENTER);
        titelLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titelLabel.setForeground(ACCENT_BLUE);

        JLabel untertitelLabel = new JLabel("Verwalte dein Lager einfach und effizient", SwingConstants.CENTER);
        untertitelLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        untertitelLabel.setForeground(TEXT_GRAY);

        titelPanel.add(emojiLabel, BorderLayout.NORTH);
        titelPanel.add(titelLabel, BorderLayout.CENTER);
        titelPanel.add(untertitelLabel, BorderLayout.SOUTH);

        // Buttons Grid
        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        gridPanel.setBackground(BG_DARK);

        // Karten erstellen
        JPanel kategorieKarte  = erstelleKarte("📁", "Kategorien",  "Produktkategorien verwalten",  new Color(137, 180, 250));
        JPanel lieferantKarte  = erstelleKarte("🏢", "Lieferanten", "Lieferanten verwalten",         new Color(166, 227, 161));
        JPanel produktKarte    = erstelleKarte("📦", "Produkte",    "Lagerprodukte verwalten",       new Color(203, 166, 247));
        JPanel bewegungKarte   = erstelleKarte("📊", "Bewegungen",  "Ein- und Auslagerungen",        new Color(250, 179, 135));
        JPanel warnungKarte    = erstelleKarte("⚠️", "Warnungen",   "Produkte unter Mindestbestand", new Color(243, 139, 168));

        // Klick Aktionen
        kategorieKarte.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { new KategoriePanel().setVisible(true); }
        });
        lieferantKarte.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { new LieferantPanel().setVisible(true); }
        });
        produktKarte.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { new ProduktPanel().setVisible(true); }
        });
        bewegungKarte.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { new LagerBewegungPanel().setVisible(true); }
        });
        warnungKarte.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { new WarnungPanel().setVisible(true); }
        });

        gridPanel.add(kategorieKarte);
        gridPanel.add(lieferantKarte);
        gridPanel.add(produktKarte);
        gridPanel.add(bewegungKarte);
        gridPanel.add(warnungKarte);
        gridPanel.add(erstelleLeeresPanel());

        // Footer
        JLabel footer = new JLabel("© 2026 Lagerverwaltung — Jurabek Normatov", SwingConstants.CENTER);
        footer.setForeground(TEXT_GRAY);
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setBorder(new EmptyBorder(20, 0, 0, 0));

        mainPanel.add(titelPanel, BorderLayout.NORTH);
        mainPanel.add(gridPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel erstelleKarte(String emoji, String titel, String beschreibung, Color farbe) {
        JPanel karte = new JPanel(new BorderLayout());
        karte.setBackground(BG_CARD);
        karte.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(farbe, 2),
            new EmptyBorder(20, 20, 20, 20)
        ));
        karte.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel emojiLabel = new JLabel(emoji, SwingConstants.CENTER);
        emojiLabel.setFont(new Font("Arial", Font.PLAIN, 32));

        JLabel titelLabel = new JLabel(titel, SwingConstants.CENTER);
        titelLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titelLabel.setForeground(farbe);

        JLabel beschLabel = new JLabel(beschreibung, SwingConstants.CENTER);
        beschLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        beschLabel.setForeground(TEXT_GRAY);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(BG_CARD);
        textPanel.add(titelLabel);
        textPanel.add(beschLabel);

        karte.add(emojiLabel, BorderLayout.NORTH);
        karte.add(textPanel, BorderLayout.CENTER);

        // Hover Effekt
        karte.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                karte.setBackground(new Color(69, 71, 90));
                textPanel.setBackground(new Color(69, 71, 90));
            }
            public void mouseExited(MouseEvent e) {
                karte.setBackground(BG_CARD);
                textPanel.setBackground(BG_CARD);
            }
        });

        return karte;
    }

    private JPanel erstelleLeeresPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_DARK);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}