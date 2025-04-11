package com.Training.Practice;

import java.util.Scanner;

interface Abstractionnn{
	
	public void pay();
	
	public void gpay();
	
	public void phonepe();
	
	
}

class PaymentsAbstraction implements Abstractionnn{

	@Override
	public void pay() {
	
		System.err.println("payment started but not defined!!!!");
	}

	@Override
	public void gpay() {
		System.out.println("GPay done successfully");
		
	}

	@Override
	public void phonepe() {
		System.out.println("Phonepe done successfully");
	}
	
}
public class AbstractionInterface {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your choice of payment: ");
		System.out.println("1.Phonepe");
		System.out.println("2.Gpay");
		
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1:
		{ 
			Abstractionnn p=new PaymentsAbstraction();
			p.phonepe();
			break;
		}
		
		case 2:{
			Abstractionnn p=new PaymentsAbstraction();
			p.gpay();
			break;
		}
		
		default :{
			Abstractionnn p=new PaymentsAbstraction();
			p.pay();
			break;
		}
		
		}
		sc.close();
	
	}
}
