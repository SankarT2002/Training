package com.Training.ArithmeticOperations;

public class ArithmeticOperations {
	public static void main(String[] args) {
		add(10.00,20.00);
		subract(30,20);
	}
	
	public static double add (double a,double b) {
		double c=a+b;
		System.out.println(c);
		return c;
	}
	public static double subract(double a,double b) {
		double c=a-b;
		System.out.println(c);
		return c;
	}
	
	
}
