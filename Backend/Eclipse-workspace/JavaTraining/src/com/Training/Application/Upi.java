package com.Training.Application;


 class Upi extends Payment {
	
	public Upi(double amount) {
		super(amount);
		
	}

	@Override
	public void pay() {
System.out.println("-----UPI Payment-----");
		
		System.out.println(" Cashback: 1%");
		
		double cashback=getamount()*0.01;
		
		
		System.out.println("Amount to be paid: "+getamount());
		System.out.println("Cashback Recieved: "+cashback);
		
		System.out.println("-----Payment Successfully done using UPI-----");
		
		System.out.println();
	}
		
	}
