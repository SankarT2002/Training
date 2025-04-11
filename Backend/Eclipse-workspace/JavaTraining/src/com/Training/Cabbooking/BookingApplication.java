package com.Training.Cabbooking;

import java.util.Scanner;

public class BookingApplication {
	static OlaCabService ola;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Your choice :");
		System.out.println("1-Bike");
		System.out.println("2-Auto");
		System.out.println("3-Car");
		System.out.println("4-Exit the Application");
		
		int cabChoice=sc.nextInt();
		boolean flag=true;
		
		
		
		while(flag==true) {
			switch(cabChoice) {
			case 1:{
				ola=new Bike();
				flag=false;
			}
			break;
			
			case 2:{
				ola=new Auto();
				flag=false;
			}
			break;
			
			case 3:{
				ola=new Car();
				flag=false;
			}
			break;
			
			case 4:{
				flag=false;
				System.out.println("Yor application closed");
				return;
			}
			//break;
			
			default :{
				 System.err.println("Choose your cab correctly!!!!");
		         System.out.println("Enter Your choice again:");
		         cabChoice = sc.nextInt(); // Fix: Re-read user input
		         break;
			}
			
			}
		}
		System.out.println("Enter a payment choice: ");
		
		
		System.out.println("1-Gpay");
		System.out.println("2-Phonepe");
		System.out.println("3-Cash On Delivery");
		System.out.println("4-Cancel");
		
		int paymentChoice=sc.nextInt();
		
		boolean payment=true;
		
		while(payment==true) {
		
		switch(paymentChoice) {
		case 1:{
			Payments p=new Gpay(ola.cash);
			p.pay(ola.cash);
			ola.bill();
			payment=false;
			break;
		}
		case 2:{
			Payments p=new Phonepe(ola.cash);
			p.pay(ola.cash);
			ola.bill();
			payment=false;
			break;
		}
		case 3:{
			Payments p=new CashonDelivery(ola.cash);
			p.pay(ola.cash);
			ola.bill();
			payment=false;
			break;
		}
		case 4:{
			System.out.println("Your payment cancelled!!");
			payment=false;
			break;
		}
		default :
		{
			System.err.println("Payment Started......payment mode not defined!!!");
			System.out.println("Enter Your choice again to pay:");
	        paymentChoice = sc.nextInt();
	        break;
		}
		}
	}
		
		
	sc.close();	
	}
	static {
		System.out.println("----------------------------------");
		System.out.println("Welcome to OLA cab Services!!!!");
		System.out.println("Enjoy and Have a safe journey!!!");
		System.out.println("----------------------------------");
	}

}
