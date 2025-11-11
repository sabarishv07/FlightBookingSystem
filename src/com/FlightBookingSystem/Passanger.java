package com.FlightBookingSystem;

public class Passanger {
	private int id;
	private String name;
	private String contact;
	 
	public Passanger(int id,String name,String contact) {
		this.id = id;
		this.name = name;
		this.contact = contact;
		
		
	}
	
	public int getID() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	public String getContact() {
		return contact;
	}

}