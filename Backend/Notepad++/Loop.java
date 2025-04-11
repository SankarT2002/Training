
import java.util.*;
class Loop{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		do{
			System.out.println(a);
			a++;
		}
		while(a<=10);
		
		for(int i=1;i<=b;i++){
			System.out.println(i);
		}
	}
}