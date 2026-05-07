package com.linkcode.VehicleRentalSytem;

public class PaymentGateway {
	
	public static boolean processPayment(double totalAmount) {
		
		System.out.println("Processing payment "+totalAmount+"$");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return true;
	}
}
