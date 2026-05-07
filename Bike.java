package com.linkcode.VehicleRentalSytem;

public class Bike extends Vehicle {
	
	private boolean isHelmetAvaiable;
	
	public Bike(String vehicleId, double rentalRate, boolean isHelmetAvaiable) {
		super(vehicleId, rentalRate);
		this.isHelmetAvaiable = isHelmetAvaiable;
	}
	
	public void displayInfo() {
		
	}

	

}
