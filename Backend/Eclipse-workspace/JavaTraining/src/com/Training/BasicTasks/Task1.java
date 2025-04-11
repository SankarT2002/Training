package com.Training.BasicTasks;
import java.util.*;

public class Task1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your option(1-withdraw ,2-deposit): ");
		int option=sc.nextInt();
		int balance=10000;
		
		if(option==1){
			System.out.println("Enter amount to be Withdrawn: ");
			int withdrawamount=sc.nextInt();
			if(withdrawamount>balance){
				System.out.println("Insufficient Balance");
			}
			else{
				balance=balance-withdrawamount;
				System.out.println("Balance: "+balance);
				
			}
		}
		else if(option==2){
			System.out.println("Enter amount to be Deposited: ");
			int depositamount=sc.nextInt();
			
			balance=balance+depositamount;
			System.out.println("Balance: "+balance);
			
		}
		else{
			System.out.println("Your Balance is: "+balance);
		}
		sc.close();
		
	}
	
}

