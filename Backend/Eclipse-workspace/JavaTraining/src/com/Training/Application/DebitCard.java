package com.Training.Application;

 class DebitCard extends Payment {
	
	public DebitCard(double amount) {
		super(amount);
	}


	@Override
	
	public void pay() {
		System.out.println("-----Debit Card Payment-----");
		
		System.out.println(" NO Processing Fee");
		
		
		System.out.println("Amount to be paid: "+getamount());
		
		System.out.println("-----Payment Successfully done using Debit card-----");
		
		System.out.println();
	}

	
	}
