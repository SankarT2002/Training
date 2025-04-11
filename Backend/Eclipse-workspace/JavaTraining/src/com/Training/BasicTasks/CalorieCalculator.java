package com.Training.BasicTasks;
import java.util.*;

public class CalorieCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double Totalcalories=0;
		 System.out.println("Enter the no of items to calculate: ");
		 int n=sc.nextInt();
		 sc.nextLine();
		 
		 for(int i=1;i<=n;i++) {
			 System.out.println("Enter the "+i+" food item: "); 
			 String food=sc.nextLine();
	
			 
			 System.out.println("Enter the calories of "+food+": ");
			 double calories=sc.nextDouble();
			 sc.nextLine();
			 
			 Totalcalories=Totalcalories+calories;

			 
		 }
		 System.out.println("Total Calories: "+Totalcalories);
		 sc.close();
	}

}
