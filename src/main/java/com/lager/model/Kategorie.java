package com.lager.model;

public class Kategorie {
	
	private int id;
	private String name;
	private String beschreibung;
	
	//Konstruktor
	public Kategorie(int id, String name, String beschreibung) {
		this.id = id;
		this.name = name;
		this.beschreibung = beschreibung;
	}
	
	//Zweite Konstruktor um neuen Produkte hinzuzufügen
	public Kategorie(String name, String beschreibung) {
	    this.name = name;
	    this.beschreibung = beschreibung;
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
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setBeschreibung(String beschreibung) {
		this.beschreibung = beschreibung;
	}
	
	@Override
	public String toString() {
	    return name;
	}

}
