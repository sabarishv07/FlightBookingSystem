package com.FlightBookingSystem;

public class Flight {
	private String flightno;
	private String destination;
	private double price;
	
	public Flight(String flightno,String source,String destination,double price) {
		this.flightno=flightno;
		this.destination=destination;
		this.price = price;
	}
	public String getFlightno() {
		return flightno;
		
	}
	public String getSource() {
		return destination;
	}
	public String getDestination() {
		return destination;
	}
	
	 public double getprice() {
		 return price;
	 }
	 
	

}