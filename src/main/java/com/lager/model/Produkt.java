package com.lager.model;

public class Produkt {
	
	private int id;
	private String name;
	private String beschreibung;
	private double preis;
	private int bestand;
	private int mindestbestand;
	private int kategorieId;
	private int lieferantId;
	private String kategorieName;
	private String lieferantName;
	
	
	public Produkt(int id, String name, String beschreibung, double preis, int bestand, int mindestbestand, int kategorieId, int lieferantId, String kategorieName, String lieferantName) {
		this.id = id;
		this.name = name;
		this.beschreibung = beschreibung;
		this.preis = preis;
		this.bestand = bestand;
		this.mindestbestand = mindestbestand;
		this.kategorieId = kategorieId;
		this.lieferantId = lieferantId;
		this.kategorieName = kategorieName;
		this.lieferantName = lieferantName;
	}
	
	public Produkt( String name, String beschreibung, double preis, int bestand, int mindestbestand, int kategorieId, int lieferantId, String kategorieName, String lieferantName) {
		
		this.name = name;
		this.beschreibung = beschreibung;
		this.preis = preis;
		this.bestand = bestand;
		this.mindestbestand = mindestbestand;
		this.kategorieId = kategorieId;
		this.lieferantId = lieferantId;
		this.kategorieName = kategorieName;
		this.lieferantName = lieferantName;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getBeschreibung() {
		return beschreibung;
	}
	
	public double getPreis() {
		return preis;
	}
	
	public int getBestand() {
		return bestand;
	}
	
	public int getMindestbestand() {
		return mindestbestand;
	}
	
	public int getKategorieId() {
		return kategorieId;
	}
	
	public int getLieferantId() {
		return lieferantId;
	}
	
	public String getKategorieName() {
		return kategorieName;
	}
	
	public String getLieferantName() {
		return lieferantName;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setBeschreibung(String beschreibung) {
		this.beschreibung = beschreibung;
	}
	
	public void setPreis(double preis) {
		this.preis = preis;
	}
	
	public void setBestand(int bestand) {
		this.bestand = bestand;
	}
	
	public void setMindestbestand(int mindestbestand) {
		this.mindestbestand = mindestbestand;
	}
	
	public void setKategorieId(int kategorieId) {
		this.kategorieId = kategorieId;
	}
	
	public void setLieferantId(int lieferantId) {
		this.lieferantId = lieferantId;
	}
	
	public void setKategorieName(String kategorieName) {
		this.kategorieName = kategorieName;
	}
	
	public void setLieferantName(String lieferantName) {
		this.lieferantName = lieferantName;
	}
	
	@Override
	public String toString() {
	    return name;
	}
	
	public boolean istUnterMindestbestand() {
	    return bestand < mindestbestand;
	}

}

















