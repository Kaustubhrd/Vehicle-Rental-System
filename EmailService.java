package com.linkcode.VehicleRentalSytem;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailService {
	
	private static final String  sender_mail="deshmukhpraj4111@gmail.com";
	private static final String  sender_pass="yowt bsne pdow etwu";
	//shahinmomin010@gmail.com
	public static void sendBookingConfirmation(Customer customer, String recievermail, double totalAmount,String vehid) throws AddressException, MessagingException {
		String title="Vehicle Booking Confirmation";
		String body="Hello "+customer.getName()+","+"you have successfully booked vehicle with vehicle id:"+vehid+" and Total Amount is: "+totalAmount;
		
		
		
		 Properties properties =new Properties();

		 properties.put("mail.smtp.auth", "true");
		 properties.put("mail.smtp.starttls.enable", "true");
		 properties.put("mail.smtp.host", "smtp.gmail.com");
		 properties.put("mail.smtp.port", "587");
		 //set up the session with email server


		 Session session=Session.getInstance(properties,new Authenticator() {
		 @Override
		 protected PasswordAuthentication getPasswordAuthentication() {
		 return new PasswordAuthentication(sender_mail, sender_pass);
		 }


		 });

		 Message message =new MimeMessage(session);
		 message.setFrom(new InternetAddress(sender_mail));
		 message.setRecipient(Message.RecipientType.TO, new InternetAddress(recievermail));
		 message.setSubject(title);
		 message.setText(body);
		 Transport.send(message);
		 System.out.println("Email send to "+customer.getName());


	}
}
