package com.lager.ui;

import com.lager.dao.KategorieDAO;
import com.lager.model.Kategorie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KategoriePanel extends JFrame {

    private KategorieDAO kategorieDAO = new KategorieDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public KategoriePanel() {
        setTitle("Kategorien Verwaltung");
        setSize(700, 500);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Name", "Beschreibung"};
        tabellenModel = new DefaultTableModel(spalten, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabelle = new JTable(tabellenModel);
        tabelle.setRowHeight(25);
        tabelle.setFont(new Font("Arial", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(tabelle);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton hinzufuegenBtn = new JButton("➕ Hinzufügen");
        JButton bearbeitenBtn  = new JButton("✏️ Bearbeiten");
        JButton loeschenBtn    = new JButton("🗑️ Löschen");

        hinzufuegenBtn.addActionListener(e -> kategorieHinzufuegen());
        bearbeitenBtn.addActionListener(e -> kategorieBearbeiten());
        loeschenBtn.addActionListener(e -> kategorieLoeschen());

        buttonPanel.add(hinzufuegenBtn);
        buttonPanel.add(bearbeitenBtn);
        buttonPanel.add(loeschenBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        tabelleLaden();
    }

    private void tabelleLaden() {
        tabellenModel.setRowCount(0);
        List<Kategorie> kategorien = kategorieDAO.alleKategorien();
        for (Kategorie k : kategorien) {
            tabellenModel.addRow(new Object[]{
                k.getId(), k.getName(), k.getBeschreibung()
            });
        }
    }

    private void kategorieHinzufuegen() {
        JTextField name = new JTextField();
        JTextField beschreibung = new JTextField();

        Object[] felder = {
            "Name:", name,
            "Beschreibung:", beschreibung
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Kategorie hinzufügen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Kategorie k = new Kategorie(name.getText(), beschreibung.getText());
            if (kategorieDAO.hinzufuegen(k)) {
                JOptionPane.showMessageDialog(this, "Kategorie erfolgreich hinzugefügt!");
                tabelleLaden();
            }
        }
    }

    private void kategorieBearbeiten() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte eine Kategorie auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        JTextField name = new JTextField(tabellenModel.getValueAt(zeile, 1).toString());
        JTextField beschreibung = new JTextField(tabellenModel.getValueAt(zeile, 2).toString());

        Object[] felder = {
            "Name:", name,
            "Beschreibung:", beschreibung
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Kategorie bearbeiten", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Kategorie k = new Kategorie(id, name.getText(), beschreibung.getText());
            if (kategorieDAO.aktualisieren(k)) {
                JOptionPane.showMessageDialog(this, "Kategorie erfolgreich aktualisiert!");
                tabelleLaden();
            }
        }
    }

    private void kategorieLoeschen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte eine Kategorie auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Möchten Sie '" + name + "' wirklich löschen?",
            "Löschen bestätigen", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (kategorieDAO.loeschen(id)) {
                JOptionPane.showMessageDialog(this, "Kategorie erfolgreich gelöscht!");
                tabelleLaden();
            }
        }
    }
}