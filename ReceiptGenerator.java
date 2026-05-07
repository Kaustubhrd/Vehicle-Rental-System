package com.linkcode.VehicleRentalSytem;

public class ReceiptGenerator {

	public static void generateReceipt(Customer customer, double totalAmount, Vehicle veh) {
			
		System.out.println("---------Receipt--------");
		System.out.println("Name :"+customer.getName());
		System.out.println("Mobile no:"+customer.getMobileno());
		System.out.println("Licesence Available:"+customer.isIslicescneceAvailable());
		System.out.println("Vehicle Id:"+veh.getVehicleId());
		System.out.println("Rented Days:"+veh.getRentedDays());
		System.out.println("Total Paid Amount"+totalAmount);
		System.out.println("-------------------------");
		
	}
}
