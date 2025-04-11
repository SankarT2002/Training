package com.Training.BasicTasks;
import java.util.*;
public class LoanCalculator {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 
		 System.out.println("LOAN CALCULATOR");
		 System.out.println("Enter the principal ampount: ");
		 int principal=sc.nextInt();
		 
		 System.out.println("Enter the rate of interset: ");
		double rate=sc.nextDouble();
		double ratepm=rate/12/100;
		 
		 System.out.println("Enter the period: ");
		 int months=sc.nextInt();
		 
		 
		 double emi=(principal * ratepm * Math.pow(1 + ratepm, months)) /
                 (Math.pow(1 + ratepm, months) - 1);
		 
		 double totalamount=emi*months;
		 double interest=totalamount-principal;
		 
		 System.out.println("TotalAmount : "+totalamount);
		 System.out.println("Total Interset: "+interest);
		 
		 sc.close();
		 
	}

}
