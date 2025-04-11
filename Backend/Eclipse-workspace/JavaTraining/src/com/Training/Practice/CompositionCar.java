package com.Training.Practice;

import java.util.*;

class Car {
	String name;
	int seat;
	double price;
	Engine re;

	public Car() {

	}

	public Car(String name, int seat, double price, Engine re) {
		this.name = name;
		this.seat = seat;
		this.price = price;
		this.re=re;
	}
}

class Engine {
	int power;
	int cc;
	int hP;
	String fuelType;

	public Engine() {

	}

	public Engine(int power, int cc, int hP, String fuelType) {
		this.power = power;
		this.cc = cc;
		this.hP = hP;
		this.fuelType = fuelType;
	}

	public void start() {
		System.out.println("The car i ready to race");
	}
}

public class CompositionCar {
	public static void main(String[] args) {

	Engine re =new Engine(1000, 300, 2000, "petrol");

		Car BMW = new Car("BMW", 2, 1000000,re);

		System.out.println(BMW.name);
		System.out.println(BMW.price);
		System.out.println(BMW.seat);
		System.out.println(BMW.re.cc);
		System.out.println(BMW.re.hP);
		System.out.println(BMW.re.fuelType);
		System.out.println(BMW.re.power);
		BMW.re.start();
		
	}
}
