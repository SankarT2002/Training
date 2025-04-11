package com.Training.Application;

abstract class Payment   {

	 private double amount;
	 private String type;
	 
	 
	public Payment(double amount) {
		this.amount = amount;
	}
	
	public abstract void pay();
	 
	public double getamount() {
		return amount;
	}
	
	public String gettype() {
		return type;
	}
	 
	}
