package com.lager.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.lager.db.DatabaseConnection;
import com.lager.model.LagerBewegung;

public class LagerBewegungDAO {
	
	public boolean hinzufuegen(LagerBewegung lb) {
	    String sql = "INSERT INTO lager_bewegung \n"
	    		+ "  (produkt_id, menge, typ, datum, bemerkung) \n"
	    		+ "  VALUES (?, ?, ?, ?, ?)";
	    try {
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setInt(1, lb.getProduktId());
	        stmt.setInt(2, lb.getMenge());
	        stmt.setString(3, lb.getTyp());
	        stmt.setTimestamp(4, Timestamp.valueOf(lb.getDatum()));
	        stmt.setString(5, lb.getBemerkung());
	        stmt.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	        return false;
	    }
	}
	
	public List<LagerBewegung> alleLagerBewegungen() {
	    List<LagerBewegung> liste = new ArrayList<>();
	    String sql = "SELECT lb.*, p.name as produkt_name\n"
	    		+ "  FROM lager_bewegung lb\n"
	    		+ "  JOIN produkt p ON lb.produkt_id = p.id\n"
	    		+ "  ORDER BY lb.datum DESC";
	    try {
	        Connection conn = DatabaseConnection.getConnection();
	        Statement stmt = conn.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	        	LagerBewegung lb = new LagerBewegung(
	                    rs.getInt("id"),
	                    rs.getInt("produkt_id"),
	                    rs.getInt("menge"),
	                    rs.getString("typ"),
	                    rs.getTimestamp("datum").toLocalDateTime(),
	                    rs.getString("bemerkung"),
	                    rs.getString("produkt_name")
	                );
	                liste.add(lb);
	        }
	    } catch (SQLException e) {
	        System.out.println("Fehler: " + e.getMessage());
	    }
	    return liste;
	}
	

}
