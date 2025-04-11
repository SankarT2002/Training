

class Prime{
	public static void primeNumbers(int num,int limit) {
		if(num>limit) {
			return;
		}
		if(isprime(num)) {
			System.out.println(num);
		}
		primeNumbers(num+1,limit);
	
}

	public static boolean isprime(int num) {
		if(num<2) {
			return false;
		}
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				return false;
			}
			
		}
		return true;
		
	}
}
public class PrimeNumbersRecurrsion {
	public static void main(String[] args) {
	Prime.primeNumbers(10,100);
	}
}
