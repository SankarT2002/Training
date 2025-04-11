package com.Training.Application;

 class CreditCard extends Payment{
	
public CreditCard(double amount) {
		super(amount);
		
	}


@Override
public void pay() {
System.out.println("-----Credit Card Payment-----");
	
	System.out.println("Processing Fee: 2%");
	
	double charge=getamount()*0.02;
	double totalamount=getamount()+charge;
	
	System.out.println("Amount to be paid: "+totalamount);
	
	System.out.println("-----Payment Successfully done using credit card-----");
	
	System.out.println();
	}
}
