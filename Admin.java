package com.linkcode.VehicleRentalSytem;

public class Admin {
	
	private static final String ADMIN_USERNAME="admin";
	private static final String ADMIN_PASSWORD="admin@123";
	
	public static boolean authenticate(String username, String pass) {
		
		if(username.equals(ADMIN_USERNAME)&&pass.equals(ADMIN_PASSWORD)) {
			return true;
		}
		return false;
	}
}
