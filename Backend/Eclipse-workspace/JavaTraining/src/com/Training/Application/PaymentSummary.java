package com.Training.Application;

public class PaymentSummary {
	
	private double totalamount=0;
	private double totalCreditCardAmount = 0;
    private double totalCreditCardFee = 0;
    private double totalDebitCardAmount = 0;
    private double totalUpiAmount = 0;
    private double totalUpiCashback = 0;
    
    
    public void creditcardsummary(double amount) {
    	double fee=amount*0.02;
    	 totalCreditCardFee+=fee;
    	 totalCreditCardAmount+=amount;	
    }
    
    public void Debitsummary(double amount) {
        totalDebitCardAmount += amount;
    }

   
    public void Upisummary(double amount) {
        double cashback = amount * 0.01; 
        totalUpiAmount += amount;
        
        totalUpiCashback += cashback;

    }
    public double total() {
    	totalamount=(totalCreditCardAmount + totalCreditCardFee)+(totalUpiAmount - totalUpiCashback)+totalDebitCardAmount;
    	return totalamount;
    }
    
    public void displaysummary() {
        System.out.println("\n--- Payment Summary ---");
        System.out.println("Credit Card - Amount: " + totalCreditCardAmount + ", Fee: " + totalCreditCardFee + ", Total Paid: " + (totalCreditCardAmount + totalCreditCardFee));
        System.out.println("Debit Card - Amount: " + totalDebitCardAmount + ", Fee: 0, Total Paid: " + totalDebitCardAmount);
        System.out.println("UPI - Amount: " + totalUpiAmount + ", Cashback: " + totalUpiCashback + ", Total Paid: " + (totalUpiAmount - totalUpiCashback));
        System.out.println("Total payment:"+totalamount);
        System.out.println();
    }

}
