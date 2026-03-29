package com.lager.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.lager.db.DatabaseConnection;
import com.lager.model.Lieferant;

public class LieferantDAO {
	
	public boolean hinzufuegen(Lieferant l) {
	    String sql = "INSERT INTO lieferant (name, email, telefon, adresse) VALUES (?, ?, ?, ?)";
	    try {
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, l.getName());
	        stmt.setString(2, l.getEmail());
	        stmt.setString(3, l.getTelefon());
	        stmt.setString(4, l.getAdresse());
	        stmt.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	        return false;
	    }
	}
	
	public List<Lieferant> alleLieferanten() {
	    List<Lieferant> liste = new ArrayList<>();
	    String sql = "SELECT * FROM lieferant";
	    try {
	        Connection conn = DatabaseConnection.getConnection();
	        Statement stmt = conn.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	        	Lieferant l = new Lieferant(
	                rs.getInt("id"),
	                rs.getString("name"),
	                rs.getString("email"),
	                rs.getString("telefon"),
	                rs.getString("adresse")
	            );
	            liste.add(l);
	        }
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	    }
	    return liste;
	}
	
	public boolean aktualisieren(Lieferant l) {
		String sql = "UPDATE lieferant SET name=?, email=?, telefon=?, adresse=? WHERE id=?";
		try {
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, l.getName());
	        stmt.setString(2, l.getEmail());
	        stmt.setString(3, l.getTelefon());
	        stmt.setString(4, l.getAdresse());
	        stmt.setInt(5, l.getId());
	        
	        
	        stmt.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	        return false;
	    }
	}
	
	public boolean loeschen(int id) {
		String sql = "DELETE FROM lieferant WHERE id=?";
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
