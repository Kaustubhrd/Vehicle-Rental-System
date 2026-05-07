package com.linkcode.VehicleRentalSytem;

import java.util.ArrayList;
import java.util.List;

public class VehicleInventory {
	
	private List<Vehicle> vehicles;
	
	public VehicleInventory() {
		
		vehicles= new ArrayList<Vehicle>();
	}
	
	public void addVehicle(Vehicle veh) {
		
		vehicles.add(veh);
	}
	
	public void removeVehicle(Vehicle veh) {
		vehicles.remove(veh);
		System.out.println("Vehicle Removed Successfully..");
	}
	
	public List<Vehicle> getAllVehicles() {
		
		return vehicles;
	}
	
	public void ShowAvailableVehicles(Class<?> type) {
		System.out.println("Avaiable "+type.getSimpleName()+"s:");
	//	[car100,car200,bike2100,bike200,bus100,bus200]
		for(Vehicle veh: vehicles) {
			
			if(type.isInstance(veh)&&veh.isAvailable()) {
				System.out.println(veh.getVehicleId());
			}
		}
		
	}
}
