package com.lager.model;

import java.time.LocalDateTime;

public class LagerBewegung {
	
	private int id;
	private int produktId;
	private int menge;
	private String typ;
	private LocalDateTime datum;
	private String bemerkung;
	private String produktName;
	
	public LagerBewegung(int id, int produktId, int menge, String typ, LocalDateTime datum, String bemerkung, String produktName) {
		this.id = id;
		this.produktId = produktId;
		this.menge = menge;
		this.typ = typ;
		this.datum = datum;
		this.bemerkung = bemerkung;
		this.produktName = produktName;
	}
	
	public LagerBewegung( int produktId, int menge, String typ, LocalDateTime datum, String bemerkung, String produktName) {
		
		this.produktId = produktId;
		this.menge = menge;
		this.typ = typ;
		this.datum = datum;
		this.bemerkung = bemerkung;
		this.produktName = produktName;
	}
	
	public int getId() {
		return id;
	}
	
	public int getProduktId() {
		return produktId;
	}
	
	public int getMenge() {
		return menge;
	}
	
	public String getTyp() {
		return typ;
	}
	
	public LocalDateTime getDatum() {
		return datum;
	}
	
	public String getBemerkung() {
		return bemerkung;
	}
	
	public String getProduktName() {
		return produktName;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setProduktId(int produktId) {
		this.produktId = produktId;
	}
	
	public void setMenge(int menge) {
		this.menge = menge;
	}
	
	public void setTyp(String typ ) {
		this.typ = typ;
	}
	
	public void setDatum(LocalDateTime datum) {
		this.datum = datum;
	}
	
	public void setBemerkung(String bemerkung) {
		this.bemerkung = bemerkung;
	}
	
	public void setProduktName(String produktName) {
		this.produktName = produktName;
	}
	
	@Override
	public String toString() {
	    return produktName;
	}

}
