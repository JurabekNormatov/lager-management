package com.lager.ui;

import com.lager.dao.LagerBewegungDAO;
import com.lager.model.LagerBewegung;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LagerBewegungPanel extends JFrame {

    private LagerBewegungDAO lagerBewegungDAO = new LagerBewegungDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public LagerBewegungPanel() {
        setTitle("Lagerbewegungen");
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Produkt", "Menge", "Typ", "Datum", "Bemerkung"};
        tabellenModel = new DefaultTableModel(spalten, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabelle = new JTable(tabellenModel);
        tabelle.setRowHeight(25);
        tabelle.setFont(new Font("Arial", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(tabelle);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton aktualisierenBtn = new JButton("🔄 Aktualisieren");
        aktualisierenBtn.addActionListener(e -> tabelleLaden());
        buttonPanel.add(aktualisierenBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        tabelleLaden();
    }

    private void tabelleLaden() {
        tabellenModel.setRowCount(0);
        List<LagerBewegung> bewegungen = lagerBewegungDAO.alleLagerBewegungen();
        for (LagerBewegung lb : bewegungen) {
            tabellenModel.addRow(new Object[]{
                lb.getId(), lb.getProduktName(),
                lb.getMenge(), lb.getTyp(),
                lb.getDatum(), lb.getBemerkung()
            });
        }
    }
}