package com.lager.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.lager.db.DatabaseConnection;
import com.lager.model.Kategorie;
import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;


public class KategorieDAO {
	
	public boolean hinzufuegen(Kategorie k) {
	    String sql = "INSERT INTO kategorie (name, beschreibung) VALUES (?, ?)";
	    try {
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, k.getName());
	        stmt.setString(2, k.getBeschreibung());
	        stmt.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	        return false;
	    }
	}
	
	public List<Kategorie> alleKategorien() {
	    List<Kategorie> liste = new ArrayList<>();
	    String sql = "SELECT * FROM kategorie";
	    try {
	        Connection conn = DatabaseConnection.getConnection();
	        Statement stmt = conn.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	            Kategorie k = new Kategorie(
	                rs.getInt("id"),
	                rs.getString("name"),
	                rs.getString("beschreibung")
	            );
	            liste.add(k);
	        }
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	    }
	    return liste;
	}
	
	public boolean aktualisieren(Kategorie k) {
		String sql = "UPDATE kategorie SET name=?, beschreibung=? WHERE id=?";
		try {
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, k.getName());
	        stmt.setString(2, k.getBeschreibung());
	        stmt.setInt(3, k.getId());
	        stmt.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	        return false;
	    }
	}
	
	public boolean loeschen(int id) {
		String sql = "DELETE FROM kategorie WHERE id=?";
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
}
