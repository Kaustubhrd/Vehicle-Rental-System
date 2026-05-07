package com.linkcode.VehicleRentalSytem;

import java.util.Scanner;

import javax.mail.MessagingException;
import javax.mail.internet.AddressException;

public class Vehicle {
	
	private String vehicleId;
	private double rentalRate;
	private boolean isAvailable;
	private int rentedDays;
	private boolean underMaintenance;
	
	public Vehicle(String vehicleId, double rentalRate) {
		super();
		this.vehicleId=vehicleId;
		this.rentalRate=rentalRate;
		this.isAvailable=true;
		this.underMaintenance=false;
		
	}
	
	public boolean rent(Customer customer, int day) throws AddressException, MessagingException {//cust100,3
		Scanner sc=new Scanner(System.in);
		if(isAvailable) {
			double totalAmount=day*rentalRate;
			
			if(PaymentGateway.processPayment(totalAmount)) {
				System.out.println("Payment Done:"+totalAmount);
				this.isAvailable=false;
				rentedDays=day;
			ReceiptGenerator.generateReceipt(customer,totalAmount,this);
				System.out.println("Enter your mail:");
				String mail=sc.next();
				EmailService.sendBookingConfirmation(customer,mail,totalAmount, mail);
				return true;
			}
			
			
		}
		return false;
	}
	
	public void returnvehicle(Customer customer) {
		this.isAvailable=true;
		
		
		
	}
	
	public void sendForMaintenance() {
		if(this.isAvailable) {
			this.isAvailable=false;
			this.underMaintenance=true;
		}
		else {
			System.out.println("Already Maintanace");
		}
		
	}
	
	public void completeMaintenance() {
		if(this.isUnderMaintenance()) {
			this.isAvailable=true;
			this.underMaintenance=false;
		}else {
			System.out.println("Already Available");
		}
	}
	
	public String getVehicleId() {
		return vehicleId;
	}

	public double getRentalRate() {
		return rentalRate;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public int getRentedDays() {
		return rentedDays;
	}

	public boolean isUnderMaintenance() {
		return underMaintenance;
	}
}
