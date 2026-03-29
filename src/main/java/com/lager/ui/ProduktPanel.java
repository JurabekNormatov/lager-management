package com.lager.ui;

import com.lager.dao.KategorieDAO;
import com.lager.dao.LieferantDAO;
import com.lager.dao.ProduktDAO;
import com.lager.model.Kategorie;
import com.lager.model.Lieferant;
import com.lager.model.Produkt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProduktPanel extends JFrame {

    private ProduktDAO produktDAO     = new ProduktDAO();
    private KategorieDAO kategorieDAO = new KategorieDAO();
    private LieferantDAO lieferantDAO = new LieferantDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public ProduktPanel() {
        setTitle("Produkte Verwaltung");
        setSize(1000, 600);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Name", "Beschreibung", "Preis",
                            "Bestand", "Mindestbestand", "Kategorie", "Lieferant"};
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
        JButton einlagernBtn   = new JButton("📥 Einlagern");
        JButton auslagernBtn   = new JButton("📤 Auslagern");

        hinzufuegenBtn.addActionListener(e -> produktHinzufuegen());
        bearbeitenBtn.addActionListener(e -> produktBearbeiten());
        loeschenBtn.addActionListener(e -> produktLoeschen());
        einlagernBtn.addActionListener(e -> produktEinlagern());
        auslagernBtn.addActionListener(e -> produktAuslagern());

        buttonPanel.add(hinzufuegenBtn);
        buttonPanel.add(bearbeitenBtn);
        buttonPanel.add(loeschenBtn);
        buttonPanel.add(einlagernBtn);
        buttonPanel.add(auslagernBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        tabelleLaden();
    }

    private void tabelleLaden() {
        tabellenModel.setRowCount(0);
        List<Produkt> produkte = produktDAO.alleProdukte();
        for (Produkt p : produkte) {
            tabellenModel.addRow(new Object[]{
                p.getId(), p.getName(), p.getBeschreibung(),
                p.getPreis(), p.getBestand(), p.getMindestbestand(),
                p.getKategorieName(), p.getLieferantName()
            });
        }
    }

    private void produktHinzufuegen() {
        JTextField name          = new JTextField();
        JTextField beschreibung  = new JTextField();
        JTextField preis         = new JTextField();
        JTextField bestand       = new JTextField();
        JTextField mindestbestand = new JTextField();

        // Kategorie Dropdown
        List<Kategorie> kategorien = kategorieDAO.alleKategorien();
        JComboBox<Kategorie> kategorieBox = new JComboBox<>();
        for (Kategorie k : kategorien) kategorieBox.addItem(k);

        // Lieferant Dropdown
        List<Lieferant> lieferanten = lieferantDAO.alleLieferanten();
        JComboBox<Lieferant> lieferantBox = new JComboBox<>();
        for (Lieferant l : lieferanten) lieferantBox.addItem(l);

        Object[] felder = {
            "Name:", name,
            "Beschreibung:", beschreibung,
            "Preis:", preis,
            "Bestand:", bestand,
            "Mindestbestand:", mindestbestand,
            "Kategorie:", kategorieBox,
            "Lieferant:", lieferantBox
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Produkt hinzufügen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                Kategorie k = (Kategorie) kategorieBox.getSelectedItem();
                Lieferant l = (Lieferant) lieferantBox.getSelectedItem();
                Produkt p = new Produkt(
                    name.getText(),
                    beschreibung.getText(),
                    Double.parseDouble(preis.getText()),
                    Integer.parseInt(bestand.getText()),
                    Integer.parseInt(mindestbestand.getText()),
                    k.getId(),
                    l.getId(),
                    k.getName(),
                    l.getName()
                );
                if (produktDAO.hinzufuegen(p)) {
                    JOptionPane.showMessageDialog(this, "Produkt erfolgreich hinzugefügt!");
                    tabelleLaden();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Bitte gültige Zahlen eingeben!");
            }
        }
    }

    private void produktBearbeiten() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte ein Produkt auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        JTextField name = new JTextField(tabellenModel.getValueAt(zeile, 1).toString());
        JTextField beschreibung = new JTextField(tabellenModel.getValueAt(zeile, 2).toString());
        JTextField preis = new JTextField(tabellenModel.getValueAt(zeile, 3).toString());
        JTextField bestand = new JTextField(tabellenModel.getValueAt(zeile, 4).toString());
        JTextField mindestbestand = new JTextField(tabellenModel.getValueAt(zeile, 5).toString());

        List<Kategorie> kategorien = kategorieDAO.alleKategorien();
        JComboBox<Kategorie> kategorieBox = new JComboBox<>();
        for (Kategorie k : kategorien) kategorieBox.addItem(k);

        List<Lieferant> lieferanten = lieferantDAO.alleLieferanten();
        JComboBox<Lieferant> lieferantBox = new JComboBox<>();
        for (Lieferant l : lieferanten) lieferantBox.addItem(l);

        Object[] felder = {
            "Name:", name,
            "Beschreibung:", beschreibung,
            "Preis:", preis,
            "Bestand:", bestand,
            "Mindestbestand:", mindestbestand,
            "Kategorie:", kategorieBox,
            "Lieferant:", lieferantBox
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Produkt bearbeiten", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                Kategorie k = (Kategorie) kategorieBox.getSelectedItem();
                Lieferant l = (Lieferant) lieferantBox.getSelectedItem();
                Produkt p = new Produkt(
                    id,
                    name.getText(),
                    beschreibung.getText(),
                    Double.parseDouble(preis.getText()),
                    Integer.parseInt(bestand.getText()),
                    Integer.parseInt(mindestbestand.getText()),
                    k.getId(),
                    l.getId(),
                    k.getName(),
                    l.getName()
                );
                if (produktDAO.aktualisieren(p)) {
                    JOptionPane.showMessageDialog(this, "Produkt erfolgreich aktualisiert!");
                    tabelleLaden();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Bitte gültige Zahlen eingeben!");
            }
        }
    }

    private void produktLoeschen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte ein Produkt auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Möchten Sie '" + name + "' wirklich löschen?",
            "Löschen bestätigen", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (produktDAO.loeschen(id)) {
                JOptionPane.showMessageDialog(this, "Produkt erfolgreich gelöscht!");
                tabelleLaden();
            }
        }
    }

    private void produktEinlagern() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte ein Produkt auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1).toString();

        String eingabe = JOptionPane.showInputDialog(this,
            "Wie viele Stück einlagern?\nProdukt: " + name);

        if (eingabe != null) {
            try {
                int menge = Integer.parseInt(eingabe);
                if (produktDAO.einlagern(id, menge)) {
                    JOptionPane.showMessageDialog(this, menge + " Stück eingelagert!");
                    tabelleLaden();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Bitte eine gültige Zahl eingeben!");
            }
        }
    }

    private void produktAuslagern() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte ein Produkt auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1).toString();
        int aktuellerBestand = (int) tabellenModel.getValueAt(zeile, 4);

        String eingabe = JOptionPane.showInputDialog(this,
            "Wie viele Stück auslagern?\nProdukt: " + name +
            "\nAktueller Bestand: " + aktuellerBestand);

        if (eingabe != null) {
            try {
                int menge = Integer.parseInt(eingabe);
                if (menge > aktuellerBestand) {
                    JOptionPane.showMessageDialog(this,
                        "Fehler: Nicht genug Bestand!\nVerfügbar: " + aktuellerBestand);
                    return;
                }
                if (produktDAO.auslagern(id, menge)) {
                    JOptionPane.showMessageDialog(this, menge + " Stück ausgelagert!");
                    tabelleLaden();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Bitte eine gültige Zahl eingeben!");
            }
        }
    }
}