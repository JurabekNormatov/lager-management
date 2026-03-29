package com.lager.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.lager.db.DatabaseConnection;
import com.lager.model.Produkt;

public class ProduktDAO {

    public boolean hinzufuegen(Produkt p) {
        String sql = "INSERT INTO produkt (name, beschreibung, preis, bestand, " +
                     "mindestbestand, kategorie_id, lieferant_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getName());
            stmt.setString(2, p.getBeschreibung());
            stmt.setDouble(3, p.getPreis());
            stmt.setInt(4, p.getBestand());
            stmt.setInt(5, p.getMindestbestand());
            stmt.setInt(6, p.getKategorieId());
            stmt.setInt(7, p.getLieferantId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    public List<Produkt> alleProdukte() {
        List<Produkt> liste = new ArrayList<>();
        String sql = "SELECT p.*, k.name as kategorie_name, l.name as lieferant_name " +
                     "FROM produkt p " +
                     "LEFT JOIN kategorie k ON p.kategorie_id = k.id " +
                     "LEFT JOIN lieferant l ON p.lieferant_id = l.id";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Produkt p = new Produkt(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("beschreibung"),
                    rs.getDouble("preis"),
                    rs.getInt("bestand"),
                    rs.getInt("mindestbestand"),
                    rs.getInt("kategorie_id"),
                    rs.getInt("lieferant_id"),
                    rs.getString("kategorie_name"),
                    rs.getString("lieferant_name")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return liste;
    }

    public boolean aktualisieren(Produkt p) {
        String sql = "UPDATE produkt SET name=?, beschreibung=?, preis=?, " +
                     "bestand=?, mindestbestand=?, kategorie_id=?, lieferant_id=? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getName());
            stmt.setString(2, p.getBeschreibung());
            stmt.setDouble(3, p.getPreis());
            stmt.setInt(4, p.getBestand());
            stmt.setInt(5, p.getMindestbestand());
            stmt.setInt(6, p.getKategorieId());
            stmt.setInt(7, p.getLieferantId());
            stmt.setInt(8, p.getId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    public boolean loeschen(int id) {
        String sql = "DELETE FROM produkt WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    public boolean einlagern(int produktId, int menge) {
        String sql = "UPDATE produkt SET bestand = bestand + ? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, menge);
            stmt.setInt(2, produktId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    public boolean auslagern(int produktId, int menge) {
        String sql = "UPDATE produkt SET bestand = bestand - ? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, menge);
            stmt.setInt(2, produktId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    public List<Produkt> untermindestbestand() {
        List<Produkt> liste = new ArrayList<>();
        String sql = "SELECT p.*, k.name as kategorie_name, l.name as lieferant_name " +
                     "FROM produkt p " +
                     "LEFT JOIN kategorie k ON p.kategorie_id = k.id " +
                     "LEFT JOIN lieferant l ON p.lieferant_id = l.id " +
                     "WHERE p.bestand < p.mindestbestand";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Produkt p = new Produkt(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("beschreibung"),
                    rs.getDouble("preis"),
                    rs.getInt("bestand"),
                    rs.getInt("mindestbestand"),
                    rs.getInt("kategorie_id"),
                    rs.getInt("lieferant_id"),
                    rs.getString("kategorie_name"),
                    rs.getString("lieferant_name")
                );
                liste.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return liste;
    }
}