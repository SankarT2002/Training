package com.Training.Application;

class TransactionHistory {
	String name;
	String userID;
	String paymentType;
	double amount;
	double total;

	public TransactionHistory() {
		// TODO Auto-generated constructor stub
	}

	public TransactionHistory(String name, String userID, String paymentType, double amount, double total) {
		this.name = name;
		this.userID = userID;
		this.paymentType = paymentType;
		this.amount = amount;
		this.total = total;
	}

	int max = 100;
	int count = 0;
	TransactionHistory[] summary = new TransactionHistory[max];

	public void add(String name, String userID, String paymentType, double amount, double total) {
		if (count < max) {
			 total=amount;
			
			if(paymentType.equals("Credit Card")) {
				total=total+amount*0.02;
			}
			else if(paymentType.equals("UPI")) {
				total=total-amount*0.01;
			}
			
			TransactionHistory t = new TransactionHistory(name, userID, paymentType, amount, total);
			summary[count] = t;
			count++;
		}

		else {
			System.out.println("Transaction history is full");
		}
	}

	public void displaydetails() {
		System.out.println("No.of Transactions: " + count);
		
		if (count == 0) {
			System.out.println("No Transaction history");
			return;
		}
		System.out.println("Transaction History: ");

		for (int i = 0; i < count; i++) {
			
			System.out.println("Name: " + summary[i].name + ", UserID: " + summary[i].userID + ", Payment Type- " + summary[i].paymentType + "Amount: "
					+ summary[i].amount + "Total paid: " + summary[i].total);
		}

	}

}
