package onlineshopingsystem;

import java.util.Scanner;

public class OnlineShoppingSystem {
	static Product product;

	public static void main(String[] args)  {
		
		Scanner sc=new Scanner (System.in);
		
		Electronics.addelectronics(new Electronics("101-lap","Laptop",55000.0,2));
		
		Clothings.addclothings(new Clothings("110-shirt","shirt",1500,10));
		
		Electronics.addelectronics(new Electronics("102-mobile","Redmi Mobile",15000.0,8));
		
		
		boolean productsearch=true;
		
		System.out.println("1-Add to cart");
		System.out.println("2-Remove from cart");
		System.out.println("3-View Cart");
		System.out.println("4-Exit the cart and go for payment page");
		
		
		
		ShoppingCart cart=new ShoppingCart();
		
		while(productsearch) {
			System.out.println("Enter your option:");
			int productchoice=sc.nextInt();
			sc.nextLine();
			switch(productchoice) {
			case 1:{
				System.out.println("Enter the product to add in cart: ");
				String productName=sc.nextLine();
				
				try {
					cart.addToCartByProductName(productName);
				} catch (OutofStockException e) {
					e.printStackTrace();
				}
			}break;
			
			case 2:
				System.out.println("Enter the product to remove from cart: ");
				String productName=sc.nextLine();
				Product productToRemove;
				productToRemove = Electronics.getProductByname(productName);
				if(productToRemove==null) {
					productToRemove=Clothings.getProductByname(productName);
				}
				
				if(productToRemove!=null) {
					cart.removeItems(productToRemove.getProductID());
				}
				else {
					System.err.println("Product not found in cart to remove");
				}
					
				break;
			
			case 3:
				cart.viewCart();
				break;
			
			case 4:
				productsearch=false;
				break;
				
			default :
				System.out.println("Enter a valid option");
				productchoice=sc.nextInt();
			}
		}
		
		System.out.println("Enter your choice : ");
		System.out.println("1-complete Payment and place your order ");
		System.out.println("2-Cancel the order and get refund");
		
		int choiceoforder=sc.nextInt();
		
		if(choiceoforder==1) {
			System.out.println("Enter a Payment Option");
			System.out.println("1-Credit Card Payment");
			System.out.println("2-UPI Payment");
			System.out.println("3-Cash on Delivery");
			System.out.println("4-Exit Payment");
			int paymentChoice=sc.nextInt();
			
			
			
			boolean payment=true;
			while(payment) {
				switch(paymentChoice) {
				case 1:
					CreditCardPayment cp=new CreditCardPayment();
					cp.processPayment(cart.getTotalPrice());
					payment=false;
					break;
				
				
				case 2:
					UpiPayment up=new UpiPayment();
					up.processPayment(cart.getTotalPrice());
					payment=false;
					break;
				
				case 3:
					CashonDelivery cdp=new CashonDelivery();
					cdp.processPayment(cart.getTotalPrice());
					payment=false;
					break;
				
				case 4:
					System.out.println("You have selected the products and Now Proceeding to Payment");
					payment=false;
					break;
					
				default :
					System.err.println("Enter a valid option!!!");
					paymentChoice=sc.nextInt();
		}
	}
			cart.deliverOrder();
}
			else {
				System.out.println("Enter a refund Option");
				int refundChoice=sc.nextInt();
				
				System.out.println("1-Credit Card Refund");
				System.out.println("2-UPI Refund");
				System.out.println("3-Cash on Delivery Refund");
				System.out.println("4-Exit Payment");
				
				boolean refund=true;
				while(refund) {
					switch(refundChoice) {
					case 1:
						CreditCardPayment cp=new CreditCardPayment();
						cp.refundPayment(cart.getTotalPrice());
						refund=false;
						break;
					
					
					case 2:
						UpiPayment up=new UpiPayment();
						up.refundPayment(cart.getTotalPrice());
						refund=false;
						break;
					
					case 3:
						CashonDelivery cdp=new CashonDelivery();
						cdp.refundPayment(cart.getTotalPrice());
						refund=false;
						break;
					
					case 4:
						System.out.println("You cancelled the payments");
						refund=false;
						break;
						
					default :
						System.err.println("Enter a valid option!!!");
						refundChoice=sc.nextInt();
				
			}
		 }
     }
}
		static{
			System.out.println("--------------------------------");
			System.out.println("Welcome To Our Online Shopping");
			System.out.println("Enjoy your shopping!!!!!");
			System.out.println("--------------------------------");

	}	
}
