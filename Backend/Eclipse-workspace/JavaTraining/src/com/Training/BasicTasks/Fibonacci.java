package com.Training.BasicTasks;
import java.util.*;

public class Fibonacci {
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number of terms: ");
		int n=sc.nextInt();
		int fib=0;
		int fib1=0;
		int fib2=1;
		System.out.print(fib1+","+fib2);
		int i=3;
		while(i<=n){
		fib=fib1+fib2;
		System.out.print(","+fib);
		fib1=fib2;
		fib2=fib;
		i++;
		}
		sc.close();
}
}
