package com.Training.BasicTasks;

import java.util.Scanner;

public class SiandCi {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Principal Amount: ");
		int principal=sc.nextInt();
		System.out.println("Rate of intrest: ");
		int rof=sc.nextInt();
		double rate=rof/100.0;
		System.out.println("no of Months: ");
		int time=sc.nextInt();
		
		double year=time/12.0;
		
		 double SI=(principal*rate*year)/100;
		 
		 double CI = principal * Math.pow(1 + rate, year) - principal;
		 
		 System.out.println("Simple Intrest: "+SI);
		 System.out.println("Compound Intrest: "+CI);
		 
		 sc.close();
	}

}
