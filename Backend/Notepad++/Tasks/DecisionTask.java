import java.util.*;
class DecisionTask{
	public static void main(String[]args){
		System.out.println("ConditionaloperatorTasks");
	}
}

class DecisionTask1{
	public static void main(String[]args){
	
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
	}
	
}

class DecisionTask2{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Student's mark: ");
	int mark=sc.nextInt();
	
	if(mark>=90 && mark<=100){
		System.out.println("Grade:A");
	}
	else if(mark<90 && mark>=80){
		System.out.println("Grade:B");
	}
	else if(mark<80 && mark>=70){
		System.out.println("Grade:C");
	}
	else if(mark<70 && mark>=60){
		System.out.println("Grade:D");
	}
	else{
		System.out.println("Re-appear");
	}		
}
}

class DecisionTask3{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("week day in number: ");
	int day=sc.nextInt();
	
	switch(day){
		case 1:
		System.out.println("Monday");
		break;
		
		case 2:
		System.out.println("Tuesday");
		break;
		
		case 3:
		System.out.println("Wednesday");
		break;
		
		case 4:
		System.out.println("Thursday");
		break;
		
		case 5:
		System.out.println("Friday");
		break;
		
		case 6:
		System.out.println("Saturday");
		break;
		
		case 7:
		System.out.println("Sunday");
		
	}
	}
}

class DecisionTask4{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Initial total price: ");
	double amount=sc.nextDouble();
	double totalamount=0;
	double discount=0;
	
	if(amount<500){
		System.out.println("No Discount ,Totalamount= "+amount);
		
	}
	else if(amount>500 && amount<=1000){
		discount=amount*0.10;
		
	}
	else if(amount>1000 && amount<=2500){
		discount=amount*0.25;
	}
	else{
		discount=amount*0.40;
	}
	totalamount=amount-discount;
	System.out.println("Final Price after discount: "+totalamount);
	}
}

class DecisionTask5{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("People's age: ");
	int age=sc.nextInt();
	
	if(age<=12){
		System.out.println("Children");
	}
	else if(age>12 &&age<=19){
		System.out.println("Teenager");
	}
	else if(age>20 &&age<=65){
		System.out.println("Adult");
	}
	else {
		System.out.println("Senior Citizen");
	}
	}
}

class DecisionTask6{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Select your option 1-addition,2-subraction,3-Multiplication,4-divison: ");
	int option=sc.nextInt();
	System.out.println("Enter the numbers: ");
	double a=sc.nextDouble();
	double b=sc.nextDouble();
	double result=0;
	
	switch(option){
		case 1:
		result=a+b;
		break;
		
		case 2:
		result=a-b;
		break;
		
		case 3:
		result=a*b;
		break;
		
		case 4:
		result=a/b;
		
		default:
		System.out.println("Enter a valid option");
	}
	System.out.println("Your output: "+result);
	}
}

class DecisionTask7{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("People's age: ");
	int age=sc.nextInt();
	
	if(age>=18){
		System.out.println("Eligible to vote");
	}
	else{
		System.out.println("Not eligible to vote");
	}
	}
}

class DecisionTask8{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the three sides of a triangle: ");
	
	double a=sc.nextDouble();
	double b=sc.nextDouble();
	double c=sc.nextDouble();
	
	if((a==b) && (b==c)){
		System.out.println("Equilateral Triangle");
	}
	
	else if(a==b || b==c || c==a){
		System.out.println("Isosceles Triangle");
	}
	else{
		System.out.println("Scalene Triangle");
	}
	}
}

class DecisionTask9{
	public static void main(String[]args){
		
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
		System.out.println("Choose a valid option!!");
	}
	
	}
}


class DecisionTask10{
	public static void main(String[]args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the month(in number): ");
	int month=sc.nextInt();
	
	if(month==12 || month<=2){
		System.out.println("Winter");
	}
	else if(month>2 && month<=5){
		System.out.println("Spring");
	}
	else if(month>5 && month<=8){
		System.out.println("Summer");
	}
	else{
		System.out.println("Autumn");
	}
	}
}

