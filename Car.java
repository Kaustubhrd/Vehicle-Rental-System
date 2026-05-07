package com.linkcode.VehicleRentalSytem;

public class Car extends Vehicle{
	
	private int noOfSeats;
	
		
	public Car(String id,double rate, int no) {
		super(id, rate);
		this.noOfSeats = no;
	}


	public void displayInfo() {
		
	}
	
}
