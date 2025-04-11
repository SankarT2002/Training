package com.Training.Cabbooking;

class OlaCabService {
	double cash;

	public OlaCabService() {

	}

	public OlaCabService(double cash) {
		this.cash = cash;
	}

	public void bill() {

		System.out.println("Your cab booked...enjoy your journey!!!!!");
	}
}

class Bike extends OlaCabService {
	public Bike() {
		super(150);
	}
	public void bill() {

		System.out.println("Your Bike booked...enjoy your journey!!!!!");
		System.out.println("Wear Helmet have a safe journey");
	}
}

class Auto extends OlaCabService {
	public Auto() {
		super(250);
	}
	public void bill() {

		System.out.println("Your Auto booked...enjoy your journey!!!!!");
		System.out.println("Have a safe journey");
	}
}

class Car extends OlaCabService {
	public Car() {
		super(400);
	}
	public void bill() {

		System.out.println("Your Car booked...enjoy your journey!!!!!");
		System.out.println("Have a safe journey");
	}
}
