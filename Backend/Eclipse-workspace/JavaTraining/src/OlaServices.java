import java.util.Scanner;

class Olacab{
	double cost;
	
	public Olacab() {
		
	}
	
	public Olacab(double cost) {
		this.cost = cost;
	}
	
	public void bill() {
		
		System.out.println("Price : "+cost);
		
		System.out.println("Your cab booked...enjoy your journey!!!!!");
	}
	
}
class Bike extends Olacab{
	
	String book="Your bike has been booked";
	
	public Bike() {
		super(200);
	}
    double cost=200;
	
}
class Auto extends Olacab{
	
	String book="Your auto has been booked";
	
	public Auto() {
		super(350);
	}
	
}
class Car extends Olacab{
	
	String book="Your car has been booked";
	public Car() {
		super(500);
	}
	
}
public class OlaServices {

	static Olacab ola;
	public static void main(String[] args) {
		
		Scanner sc=new Scanner (System.in);
		
		
		System.out.println("Enter Your choice 1-Bike , 2-Auto ,3-Car");
		
		int choice =sc.nextInt();
		
		if(choice==1) {
			 ola=new Bike();
			
		}
		else if(choice==2) {
			 ola=new Auto();
			
		}
		else if(choice==3) {
			 ola=new Car();
			
		}
		else{
			System.err.println("Enter a valid choice and try again !!!");
		}
	
		if(ola instanceof Bike) {
			Bike b=(Bike)ola;
			b.bill();
		}
		
		else if(ola instanceof Auto) {
			Auto a=(Auto)ola;
			a.bill();
		}
		else if(ola instanceof Car) {
			Car c=(Car)ola;
			c.bill();
			
	}
		
	

		sc.close();
	}
	static {
		System.out.println("----------------------------------");
		System.out.println("Welcome to OLA cab Services!!!!");
		System.out.println("Enjoy and Have a safe journey!!!");
		System.out.println("----------------------------------");
	}

}
