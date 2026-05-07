package com.linkcode.VehicleRentalSytem;
import java.util.ArrayList;

import javax.mail.MessagingException;
import javax.mail.internet.AddressException;
public class Customer {
	
	
	private String name;
	private long mobileno;
	private boolean islicescneceAvailable;
	private ArrayList<Vehicle> rentedVehicles;
	
	public Customer(String name, long mobile, boolean lA) {
		this.name = name;
		this.mobileno = mobile;
		this.islicescneceAvailable = lA;
		rentedVehicles= new ArrayList<Vehicle>();
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getMobileno() {
		return mobileno;
	}

	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}

	public boolean isIslicescneceAvailable() {
		return islicescneceAvailable;
	}

	public void setIslicescneceAvailable(boolean islicescneceAvailable) {
		this.islicescneceAvailable = islicescneceAvailable;
	}

	public ArrayList<Vehicle> getRentedVehicles() {
		return rentedVehicles;
	}

	public void setRentedVehicles(ArrayList<Vehicle> rentedVehicles) {
		this.rentedVehicles = rentedVehicles;
	}

	public void rentVehicle(Vehicle vehicle, int day) throws AddressException, MessagingException {
		if(vehicle.rent(this,day)) {
			System.out.println("Vehicle Booked Sucessully with Vehicle Id-"+vehicle.getVehicleId());
			rentedVehicles.add(vehicle);
		}
	}
	
	public void returnAllvehicles(Vehicle vehicle) {
		vehicle.returnvehicle(this);
		rentedVehicles.remove(vehicle);
		System.out.println("Vehicle Returned Successfully");
	}
	
	public void viewRentedVehicles() {
		if(rentedVehicles.isEmpty()) {
			System.out.println("None Vehicle Rented...");
			
		}
		else {
		rentedVehicles.forEach(val->System.out.println("Vehicle ID:"+val.getVehicleId()));
		}
		
	}

}
