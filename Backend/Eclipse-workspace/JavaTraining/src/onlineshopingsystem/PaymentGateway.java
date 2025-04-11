package onlineshopingsystem;

public interface PaymentGateway {
	
	public void processPayment(double totalPrice);
	
	public void refundPayment(double totalPrice);
}

class CreditCardPayment implements PaymentGateway{

	@Override
	public void processPayment(double totalPrice) {
		
		System.out.println(" Credit Card payment Succesful of $" + totalPrice);
	}

	@Override
	public void refundPayment(double totalPrice) {
		
		System.out.println("Refunded $" + totalPrice+ " to Credit Card");
	}
	
}

class UpiPayment implements PaymentGateway{

	@Override
	public void processPayment(double totalPrice) {
		
		System.out.println(" UPI payment Succesful of $" + totalPrice);
	}

	@Override
	public void refundPayment(double totalPrice) {
		
		System.out.println("Refunded $" + totalPrice + " to UPI Id");
	}
	
}

class CashonDelivery implements PaymentGateway{

	@Override
	public void processPayment(double totalPrice) {
		
		System.out.println(" CashonDelivery payment Succesful of $" + totalPrice);
	}

	@Override
	public void refundPayment(double totalPrice) {
		System.out.println("Refunded $" + totalPrice + " to Customer through delivery Guy");
		
	}
	
}
