package com.Training.Cabbooking;

public class Payments {
	double amount;

	public Payments(double amount) {
		this.amount = amount;
	}
	public void pay(double amount) {

		System.out.println("Error" + amount);
	}

}

class Gpay extends Payments {

	public Gpay(double amount) {
		super(amount);
	}

	public void pay(double amount) {

		System.out.println("Gpay done sucessfully " + amount);
	}
}

class Phonepe extends Payments {

	public Phonepe(double amount) {
		super(amount);
		// TODO Auto-generated constructor stub
	}

	public void pay(double amount) {

		System.out.println("Phonepe done sucessfully " + amount);

	}
}

class CashonDelivery extends Payments {
	public CashonDelivery(double amount) {
		super(amount);
		// TODO Auto-generated constructor stub
	}

	public void pay(double amount) {

		System.out.println("Cash On Delivery done sucessfully " + amount);

	}
}