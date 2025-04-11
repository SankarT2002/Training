package com.Training.BasicTasks;

import java.util.Scanner;

public class Strikerate {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number of runs: ");
		int runs=sc.nextInt();
		
		System.out.println("Enter the Number of balls faced: ");
		int balls=sc.nextInt();
		
		
		
		double strikerate=((double)runs/balls*100);
		
		System.out.println("Strike Rate of the batsman is: "+strikerate);
		sc.close();

	}

}
