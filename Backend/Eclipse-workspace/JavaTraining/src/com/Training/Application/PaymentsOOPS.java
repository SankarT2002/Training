package com.Training.Application;

import java.util.*;

public class PaymentsOOPS {
	static Payment p = null;

	public static void main(String[] args) {

		PaymentSummary summary = new PaymentSummary();
		Scanner sc = new Scanner(System.in);
		TransactionHistory t = new TransactionHistory();

		String paymentType = "";
		boolean flag = true;

		while (flag) {

			System.out.println("Enter Payment Method :");
			System.out.println("1 -for Credit Card");
			System.out.println("2 -for Debit Card");
			System.out.println("3- for UPI");
			System.out.println("4-Exit the Payment app and see summary of your transactions");

			int choice = sc.nextInt();

			if (choice == 4) {
				flag = false;

				summary.displaysummary();

				t.displaydetails();
				break;
			}

			System.out.println("Enter your name: ");
			String name = sc.next();
			sc.nextLine();

			System.out.println("Enter your user-ID: ");
			String UserID = sc.nextLine();

			System.out.println("Enter your amount: ");
			double amount = sc.nextDouble();

			switch (choice) {

			case 1: {
				paymentType = "Credit Card";
				p = new CreditCard(amount);
				p.pay();
				summary.creditcardsummary(amount);
				break;

			}
			case 2: {
				paymentType = "Debit Card";
				p = new DebitCard(amount);
				p.pay();
				summary.Debitsummary(amount);
				break;
			}

			case 3: {
				paymentType = "UPI";
				p = new Upi(amount);
				p.pay();
				summary.Upisummary(amount);
				break;
			}

			default: {
				System.err.println("Choose a valid option for payment...!!!");
				choice = sc.nextInt();
			}
		}
			t.add(name, UserID, paymentType, amount, summary.total());

		}
		sc.close();

	}

	static {

		System.out.println("----------------------------------");
		System.out.println("Welcome to my Payment Application");
		System.out.println("----------------------------------");
	}

}
