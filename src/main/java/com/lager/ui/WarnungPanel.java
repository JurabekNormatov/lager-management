package com.lager.ui;

import com.lager.dao.ProduktDAO;
import com.lager.model.Produkt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class WarnungPanel extends JFrame {

    private ProduktDAO produktDAO = new ProduktDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public WarnungPanel() {
        setTitle("⚠️ Warnungen — Produkte unter Mindestbestand");
        setSize(900, 500);
        setLocationRelativeTo(null);

        // Titel
        JLabel titelLabel = new JLabel("⚠️ Produkte unter Mindestbestand!", SwingConstants.CENTER);
        titelLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titelLabel.setForeground(new Color(231, 76, 60));
        titelLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        // Tabelle
        String[] spalten = {"ID", "Name", "Bestand", "Mindestbestand", "Fehlende Menge", "Kategorie", "Lieferant"};
        tabellenModel = new DefaultTableModel(spalten, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabelle = new JTable(tabellenModel);
        tabelle.setRowHeight(25);
        tabelle.setFont(new Font("Arial", Font.PLAIN, 13));

        // Warnzeilen rot färben
        tabelle.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    setBackground(new Color(255, 220, 220)); // hellrot
                    setForeground(Color.BLACK);
                }
                return this;
            }
        });

        JScrollPane scrollPane = new JScrollPane(tabelle);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton aktualisierenBtn = new JButton("🔄 Aktualisieren");
        aktualisierenBtn.addActionListener(e -> tabelleLaden());
        buttonPanel.add(aktualisierenBtn);

        setLayout(new BorderLayout());
        add(titelLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        tabelleLaden();
    }

    private void tabelleLaden() {
        tabellenModel.setRowCount(0);
        List<Produkt> produkte = produktDAO.untermindestbestand();
        for (Produkt p : produkte) {
            int fehlt = p.getMindestbestand() - p.getBestand();
            tabellenModel.addRow(new Object[]{
                p.getId(), p.getName(),
                p.getBestand(), p.getMindestbestand(),
                fehlt,
                p.getKategorieName(), p.getLieferantName()
            });
        }

        // Anzahl Warnungen im Titel anzeigen
        setTitle("⚠️ Warnungen — " + produkte.size() + " Produkte unter Mindestbestand!");
    }
}