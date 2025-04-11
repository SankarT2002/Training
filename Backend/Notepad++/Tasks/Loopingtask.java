import java.util.*;

class Loopingtask{
	public static void main(String[]args){
		System.out.println("Looping Tasks");
	}
}

class Loopingtask1{
	public static void main(String[]args){
		int i=1;
		//for(int i=1;i<=100;i++){
			while(i<=100){
			System.out.println(i);
			i++;
		}
	}
}

class Loopingtask2{
	public static void main(String[]args){
		int i=1;
		int sum=0;
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
			while(i<=n){
			sum=sum+i;
			i++;
		}System.out.println("sum: "+sum);
	}
}

class Loopingtask3{
	public static void main(String[]args){
		int fact=1;
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		while(n>=1){
			fact=fact*n;
			n--;
		}
		System.out.println("Factorial : "+fact);
	}
}

class Loopingtask4{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n=sc.nextInt();
		int rev=0;
		while(n>0){
			int num=n%10;
			rev=rev*10+num;
			n=n/10;
			
	}
	System.out.println("reversed number: "+rev);
	}
}


class Loopingtask5{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the digit: ");
		int n=sc.nextInt();
		int count=0;
		if(n>0){
		while(n>0){
			n=n/10;
			count=count+1;
		}
		}
		else{
			count=1;
		}
		System.out.println("no of digits: "+count);
	}
}

class Loopingtask6{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n=sc.nextInt();
		int original=n;
		int rev=0;
		while(n>0){
			int num=n%10;
			rev=rev*10+num;
			n=n/10;
		}
		System.out.println("reversed number: "+rev);
		if(original==rev){
			System.out.println("palindrome Number");
		}
		else{
			System.out.println("Not a palindrome Number");
		}
	}
}

class Loopingtask7{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number of terms: ");
		int n=sc.nextInt();
		int fib=0;
		int fib1=0;
		int fib2=1;
		System.out.print(fib1+" ,"+fib2);
		int i=3;
		while(i<=n){
		fib=fib1+fib2;
		System.out.print(","+fib);
		fib1=fib2;
		fib2=fib;
		i++;
		}
	}
}

class Loopingtask8{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n=sc.nextInt();
		System.out.println("Enter the power: ");
		int power=sc.nextInt();
		int ans=0;
		for(int i=1;i<=power;i++){
			ans=n*n;
	}
		 System.out.println(power + " power of " + n + ": " + ans);
	}
}

class Loopingtask9{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number to check for prime: ");
		int n=sc.nextInt();
		if(n<=1){
			System.out.println(n+" is not a prime number");
		}
		int count=0;
		for(int i=2;i<n;i++){
			if(n%i==0){
				count=count+1;
			}
		}
		if(count>0){
			System.out.println(n+" is not a prime number");
		}
		else{
			System.out.println(n+" is a prime number");
		}
	}
}
		