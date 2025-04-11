class Patterns{
public static void main (String[] args){
	System.out.println("1=>.");
	int rows=4,columns=4;
	for(int i=0;i<rows;i++){
		for(int j=0;j<columns;j++){
			System.out.print("* ");
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("2=>.");
	for(int i=0;i<rows;i++){
		for(int j=0;j<columns;j++){
			System.out.print("1 ");
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("3=>.");
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			System.out.print(j+" ");
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("4=>.");
	for(int i=0;i<rows;i++){
		for(int j=columns;j>0;j--){
			System.out.print(j+" ");
		}
		System.out.println();
	}
	
	System.out.println();
	
	
	System.out.println("5=>.");
	for(int i=1;i<=rows;i++){
		if(i%2!=0){
		for(int j=1;j<=columns;j++){
			System.out.print(j+" ");
		
		}
		}
		else{
			for(int j=columns;j>0;j--){
				System.out.print(j+" ");	
		}
		}
		System.out.println();
		}
		System.out.println();
		
		System.out.println("6=>.");
		for(int i=1;i<=rows;i++){
			for(int j=1;j<=columns;j++){
			System.out.print(i+" ");
		}
		System.out.println();
	}
	System.out.println();
	
	System.out.println("7=>.");
	for(int i=rows;i>0;i--){
		for(int j=1;j<=columns;j++){
			System.out.print(i+" ");
		}
		System.out.println();
	}
	
	System.out.println();
	
	
	System.out.println("8=>.");
	int n=1;
	for(int i=0;i<rows;i++){
		for(int j=1;j<=columns;j++){
			if(j%2!=0){
			System.out.print("* ");
			}
		else{
			System.out.print((n++ )+" ");
		}
		}
		System.out.println();
	}
	
	System.out.println();
	
	
System.out.println("9=>.");
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			if(j%2!=0){
			System.out.print(i+" ");
			}
		else{
			System.out.print("* ");
		}
		}
		System.out.println();
	}
	
	System.out.println();
	
	
	System.out.println("10=>.");
	char a='A';
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			System.out.print((a++)+" ");
		}
		System.out.println();
	}
	
	System.out.println();
	
	System.out.println("11=>.");
	for(int i=1;i<=rows;i++){
		char alpha='A';
		for(int j=1;j<=columns;j++){
			System.out.print((alpha++)+" ");
		}
		System.out.println();
	}
	
	System.out.println();
	
	
	System.out.println("12=>.");
	int num=1;char al='A';
	for(int i=1;i<=rows;i++){
		for(int j=1;j<=columns;j++){
			if(j%2!=0){
				System.out.print((num++)+" ");
			}
			else{
				System.out.print((al++)+" ");
			}
		}
		System.out.println();
	}
}
}