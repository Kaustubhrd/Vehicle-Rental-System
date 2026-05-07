package com.linkcode.VehicleRentalSytem;
import java.util.List;
import java.util.Scanner;

import javax.mail.MessagingException;
import javax.mail.internet.AddressException;


public class VehicleMainService {
	
	static VehicleInventory inventory=new VehicleInventory();
	static Scanner sc= new Scanner(System.in);
	public static void main(String[] args) throws AddressException, MessagingException {
		
		intializeVehicle();
		boolean flag=true;
		while(flag) {
		System.out.println("WELCOME TO VEHCILE RENT SYSTEM");
		System.out.println("1.Admin");
		System.out.println("2.Customer");
		System.out.println("Enter choice:");
		int ch=sc.nextInt();
		switch(ch){
			case 1->showAdminMenu();
			case 2->showCustomerMenu();
			
			default-> System.out.println("Invalid choice"); 
		}
		
		
	
		}
		}
	
		public static void showCustomerMenu() throws AddressException, MessagingException {
		
		System.out.println("Enter your name:");
		sc.nextLine();
		String name=sc.nextLine();
		System.out.println("Enter your mobile no:");
		long mobile=sc.nextLong();
		
		System.out.println("Licescense Available(Yes/No)");
		String la=sc.next();
		boolean lavailable=la.equalsIgnoreCase("yes");
		
		Customer customer=	new Customer(name,mobile,lavailable);
		
		
		boolean flag=true;
		while(flag) {
		System.out.println("1. show avialable cars");
		System.out.println("2. show avialable bikes");
		System.out.println("3. show avialable buses");
		System.out.println("4. rent a vehicle");
		System.out.println("5. return all rented vehicle");
		System.out.println("6. view rented vehicles");
		System.out.println("Enter your choice:");
		int choice=sc.nextInt();
			switch(choice) {
		case 1->inventory.ShowAvailableVehicles(Car.class);
		case 2->inventory.ShowAvailableVehicles(Bike.class);
		case 3->inventory.ShowAvailableVehicles(Bus.class);
		case 4->{
			System.out.println("Enter vehicle id:");
			String id=sc.next();
			System.out.println("Enter no of days:");
			int day=sc.nextInt();
			Vehicle vehicle= FindVehicleById(id);//bike100
			
			if(vehicle!=null) {
				//cust100-rent
				customer.rentVehicle(vehicle,day);
			}else {
				System.out.println("Vehicle not found...");
			}
		}

		case 5->{
			System.out.printf("Enter Vehicle Id to return:");
			String id=sc.next();
			Vehicle vehicle=FindVehicleById(id);
			customer.returnAllvehicles(vehicle);
			
			
		}
		case 6-> {
			customer.viewRentedVehicles();
			
			
		}
		case 12->flag=false;
		default->System.out.println("Invlaid choice... Please enter a valid choice..");
			
			
		}
		}
		
	}

	private static Vehicle FindVehicleById(String id) {
		List<Vehicle> vehicles=inventory.getAllVehicles();
		
		for(Vehicle veh:vehicles) {
			//b001==b001
			if(veh.getVehicleId().equals(id)) {
				return veh;
			}
		}
		return null;
			 
			
		}

	public static void showAdminMenu() {
		boolean flag1=true;
		while(flag1) {
		System.out.println("Enter username:");
		String username=sc.next();
		System.out.println("Enter password:");
		String pass=sc.next();
		boolean flag=true;
		while(flag) {
		if(Admin.authenticate(username,pass)) {
		System.out.println("1. add vehicle");
		System.out.println("2. remove vehicle");
		System.out.println("3. send vehicle for maintenance");
		System.out.println("4. complete vehicle maintenance");
		System.out.println("5. show all vehicle info");
		
		System.out.println("6. exit");
		
		int choice=sc.nextInt();
		switch(choice) {
		case 1->{
			//add vehicle
			System.out.println("1.Car");
			System.out.println("2.Bike");
			System.out.println("3.Bus");
			System.out.println("Enter your choice:");
			int ch=sc.nextInt();
			System.out.println("Enter Vehicle ID:");
			String id=sc.next();
			System.out.println("Enter Rental Rate:");
			int rate=sc.nextInt();
			switch(ch) {
			case 1->{
				System.out.println("Enter no of seats:");
				int no=sc.nextInt();
				inventory.addVehicle(new Car(id,rate,no));
				}
			case 2->{
				System.out.println("Helmet Available?(Yes/no)");
				String ha=sc.next();
				boolean h=ha.equalsIgnoreCase("yes");
				inventory.addVehicle(new Bike(id,rate,h));
				}
			case 3->{
				System.out.println("Enter no of seats:");
				int no=sc.nextInt();
				inventory.addVehicle(new Bus(id,rate,no));
				}
			default->System.out.println("Invalid Choice...");
			}
			System.out.println("Vehicle Added Successfully");
			}
		
		
		case 2->{
			System.out.println("Enter Vehicle ID: ");
			String id=sc.next();
			Vehicle veh= FindVehicleById(id);
			inventory.removeVehicle(veh);
			System.out.println("Availabe Vehicles:");
			inventory.getAllVehicles().forEach(val->System.out.println(val.getVehicleId()));
		}
		case 3->{
			System.out.println("Enter Vehicle ID: ");
			String id=sc.next();
			Vehicle veh= FindVehicleById(id);
			veh.sendForMaintenance();
			
		}
		case 4->{
			System.out.println("Enter Vehicle ID: ");
			String id=sc.next();
			Vehicle veh= FindVehicleById(id);
			veh.completeMaintenance();
			
		}
		
		case 5->{
			System.out.println("Complete Vehicles List:");
			System.out.println("Vehicle-> Under Maintenance");
			inventory.getAllVehicles().forEach(val->System.out.println((val.getVehicleId())+"->"+(val.isUnderMaintenance())));
		}
		case 6->{return;
			}
		
		default->System.out.println("invalid input...");
		}
		}else {
			System.out.println("Incorrect Username or Password");
			flag =false;
		}
		}
		}
	}

	public static void intializeVehicle() {
		
		inventory.addVehicle(new Car("c001",5000,6));
		inventory.addVehicle(new Car("c002",8000,8));
		inventory.addVehicle(new Bike("b001",800,true));
		inventory.addVehicle(new Bike("b002",500,false));
		inventory.addVehicle(new Bus("BS001",15000,16));
		inventory.addVehicle(new Bus("BS002",20000,32));
		
	}
	
	
}
