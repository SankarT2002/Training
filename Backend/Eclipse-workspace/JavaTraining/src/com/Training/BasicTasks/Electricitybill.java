package com.Training.BasicTasks;
import java.util.*;

public class Electricitybill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Electricity consumed in units: ");
		double a=sc.nextFloat();
		double b=0.0;
		
		if(a>0 && a<=100){
			System.out.println("Free electricity");
		}
		else if(a>100 && a<=400){
			b=a*4.8;	
		}
		else if(a>400 && a<=500){
			b=a*6.45;
		}
		else{
			b=a*8.55;
		}
		System.out.println("Your electricity bill: "+b);
		sc.close();
	}

}
