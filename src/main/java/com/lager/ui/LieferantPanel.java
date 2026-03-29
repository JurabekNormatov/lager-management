package com.lager.ui;

import com.lager.dao.LieferantDAO;
import com.lager.model.Lieferant;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LieferantPanel extends JFrame {

    private LieferantDAO lieferantDAO = new LieferantDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public LieferantPanel() {
        setTitle("Lieferanten Verwaltung");
        setSize(800, 500);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Name", "Email", "Telefon", "Adresse"};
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

        hinzufuegenBtn.addActionListener(e -> lieferantHinzufuegen());
        bearbeitenBtn.addActionListener(e -> lieferantBearbeiten());
        loeschenBtn.addActionListener(e -> lieferantLoeschen());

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
        List<Lieferant> lieferanten = lieferantDAO.alleLieferanten();
        for (Lieferant l : lieferanten) {
            tabellenModel.addRow(new Object[]{
                l.getId(), l.getName(), l.getEmail(),
                l.getTelefon(), l.getAdresse()
            });
        }
    }

    private void lieferantHinzufuegen() {
        JTextField name     = new JTextField();
        JTextField email    = new JTextField();
        JTextField telefon  = new JTextField();
        JTextField adresse  = new JTextField();

        Object[] felder = {
            "Name:",    name,
            "Email:",   email,
            "Telefon:", telefon,
            "Adresse:", adresse
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Lieferant hinzufügen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Lieferant l = new Lieferant(
                name.getText(), email.getText(),
                telefon.getText(), adresse.getText()
            );
            if (lieferantDAO.hinzufuegen(l)) {
                JOptionPane.showMessageDialog(this, "Lieferant erfolgreich hinzugefügt!");
                tabelleLaden();
            }
        }
    }

    private void lieferantBearbeiten() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte einen Lieferanten auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        JTextField name    = new JTextField(tabellenModel.getValueAt(zeile, 1).toString());
        JTextField email   = new JTextField(tabellenModel.getValueAt(zeile, 2).toString());
        JTextField telefon = new JTextField(tabellenModel.getValueAt(zeile, 3).toString());
        JTextField adresse = new JTextField(tabellenModel.getValueAt(zeile, 4).toString());

        Object[] felder = {
            "Name:",    name,
            "Email:",   email,
            "Telefon:", telefon,
            "Adresse:", adresse
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Lieferant bearbeiten", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Lieferant l = new Lieferant(
                id, name.getText(), email.getText(),
                telefon.getText(), adresse.getText()
            );
            if (lieferantDAO.aktualisieren(l)) {
                JOptionPane.showMessageDialog(this, "Lieferant erfolgreich aktualisiert!");
                tabelleLaden();
            }
        }
    }

    private void lieferantLoeschen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte einen Lieferanten auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Möchten Sie '" + name + "' wirklich löschen?",
            "Löschen bestätigen", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (lieferantDAO.loeschen(id)) {
                JOptionPane.showMessageDialog(this, "Lieferant erfolgreich gelöscht!");
                tabelleLaden();
            }
        }
    }
}