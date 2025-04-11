class ConditionalOperator{
	public static void main(String []args){
	int a=10;
	int b=50;
	int c=30;
	int min1=(a<b)?a:b;
	System.out.println("The minimum number is: "+min1);
	
	int max1=(a>b)?a:b;
	System.out.println("The maximum number is: "+max1);
	
	int min=(a<b)?(a<c?a:c):(b<c?b:c);
	System.out.println("The minimum number is: "+min);
	
	int max=(a>b)?(a>c?a:c):(b>c?b:c);	
	System.out.println("The maximum number is: "+max);
	
	int middle=(a+b+c)-(min+max);
	System.out.println("The middle number is: "+middle);
	
	}
}

