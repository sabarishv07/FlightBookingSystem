package com.FlightBookingSystem;

public class Booking {
	private Passanger passenger;
	private Flight flight;
	private String date;
	public Booking(Passanger passanger,Flight flight,String date, Passanger passenger) {
		this.passenger=passenger;
		this.flight= flight;
		this.date=date;
		
		
	}
	public void display() {
		System.out.println("Passenger: "+passenger.getName()+ "("+passenger.getContact()+")");
		System.out.println("Flight: "+flight.getFlightno()+"-"+flight.getSource()+"to"+flight.getDestination());
		System.out.println("Date: "+date+"Rs."+flight.getprice());
		System.out.println("-----------------------------------------");
	}

}