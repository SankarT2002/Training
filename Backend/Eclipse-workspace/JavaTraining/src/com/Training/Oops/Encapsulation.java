package com.Training.Oops;

import java.util.Scanner;

class AccountDetails{
	private String username;
	private String Accountnumber;
	private double Balance;

	public AccountDetails() {

	}
	public AccountDetails(String username, String accountnumber,double balance) {
		this.username = username;
		this.Accountnumber = accountnumber;
		this.Balance=balance;
		
	}
	public String getUsername() {
		return username;
	}
	
	public String getAccountnumber() {
		return Accountnumber;
	}
	
	public double getBalance() { 
		return Balance;
	}
	
	public void setUsername(String name) {
		username=name;
	}
	
	public double credit(int credit) {
		Balance=Balance+credit;
		return Balance;
	}
	
	public double debit(int debit) {
		Balance=Balance-debit;
		return Balance;
	}
	
}


public class Encapsulation {
	
public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		int credit,debit,choice;
		
		
		
		AccountDetails ac=new AccountDetails("Sankar","10000578648924",50000);
		
		System.out.println(ac.getUsername());
		
		System.out.println(ac.getAccountnumber());
		
		System.out.println(ac.getBalance());
		
		
		ac.setUsername("Sankar Thangaraj");
		System.out.println(ac.getUsername());
		
		System.out.println("Enter Your choice (1-credit , 2-debit): ");
		choice=sc.nextInt();
		
		if(choice==1) {
			System.out.println("Enter the amount to be credited: ");
			credit =sc.nextInt();
			ac.credit(credit);
			System.out.println("Amount Credited");
			System.out.println("Your balance After Credit: "+ac.getBalance());
		}
		else if(choice==2) {
			System.out.println("Enter the amount to be debited: ");
			debit=sc.nextInt();
			ac.debit(debit);
			System.out.println("Amount Debited");
			System.out.println("Your balance After Debit: "+ac.getBalance());
		}
		else {
			System.out.println("Enter Your choice Correctly");
		}
		sc.close();
}

}
