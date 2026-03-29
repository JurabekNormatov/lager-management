package com.lager.model;

public class Lieferant {
	
	private int id;
	private String name;
	private String email;
	private String telefon;
	private String adresse;
	
	public Lieferant(int id, String name, String email, String telefon, String adresse) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.telefon = telefon;
		this.adresse = adresse;
				
	}
	
	public Lieferant( String name, String email, String telefon, String adresse) {
		
		this.name = name;
		this.email = email;
		this.telefon = telefon;
		this.adresse = adresse;
				
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getTelefon() {
		return telefon;
	}
	
	public String getAdresse() {
		return adresse;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}
	
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	
	@Override
	public String toString() {
	    return name;
	}

}
