class Patterns2{
	public static void main (String[]args){
		System.out.println("1=>.");
	int rows=4,columns=4,n=1,odd=5;
	for(int i=0;i<rows;i++){
		for(int j=0;j<=i;j++){
			System.out.print(n+" ");
			n++;
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("2=>.");
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=i;j++){
			System.out.print(j+" ");
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("3=>.");
	for(int i=0;i<odd;i++){
		for(int j=0;j<odd;j++){
			if(i==odd/2){
			System.out.print((j+1)+" ");
			}else if(j==odd/2){
			System.out.print((i+1)+" ");
			}
			
			else{
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("4=>.");
	for(int i=0;i<odd;i++){
		for(int j=0;j<odd;j++){
			if(j==odd/2){
			System.out.print("1 ");
			}else if(i==odd/2){
			System.out.print("2 ");
			}
			
			
			else{
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	System.out.println();
	
	
	System.out.println("5.solid triangle=>.");
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			if(i==1 || j==1 || i+j<=5){
			System.out.print("* ");
			}
			else{
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("6.solid triangle=>.");
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			if(i==rows || j==columns || i+j>=5){
			System.out.print("* ");
			}
			else{
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("7.Hollow triangle=>.");
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			if(i==1 || j==1 || i+j==5){
			System.out.print("* ");
			}
			else{
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("8.hollow triangle=>.");
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			if(i==rows || j==columns || i+j==5){
			System.out.print("* ");
			}
			else{
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	System.out.println();
	
	
	System.out.println("9.INVERTED PYRAMID=>.");
	int prow=7,pcolumn=7;
	for(int i=7;i>0;i--){
		for(int j=pcolumn;j>i;j--){
			System.out.print(" ");
		}
		for(int j=i;j>0;j--){
				System.out.print("* ");		
		}
		System.out.println();
	}
	
	System.out.println("10. PYRAMID=>.");
	for(int i=1;i<=prow;i++){
		for(int j=pcolumn;j>i;j--){
			System.out.print(" ");
		}
		for(int j=1;j<=i;j++){
				System.out.print("* ");		
		}
		System.out.println();
	}
}
}