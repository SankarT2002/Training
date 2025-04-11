package onlineshopingsystem;


abstract class Product {
	private String productID;
	private String productName;
	private double price;
	private int stock;
	
	
	public Product(String productID, String productName, double price, int stock) {
		this.productID = productID;
		this.productName = productName;
		this.price = price;
		this.stock = stock;
	}
	public Product() {
		
	}
	
	public String getProductID() {
		return productID;
	}
	
	public String getProductName() {
		return productName;
	}
	
	public double getPrice() {
		return price;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
}
	
	 class Electronics extends Product {
		 static int max=100;
		 static int ecount=0;
		 private static Product []electronics=new Product[max];

		public Electronics(String productID, String productName, double price, int stock) {
			super(productID, productName, price, stock);
		}
		
		public static void addelectronics(Electronics product) {
			if(ecount>100) {
				System.out.println("New items cannot be added");
			}
			
			electronics[ecount] =product;
			ecount++;
			
			System.out.println("Electronics item added Sucessfully");
		}
		
		public static Product getProductByid(String productID) {
			for (int i = 0; i <ecount; i++) {
				if(electronics[i]!=null && electronics[i].getProductID().equals(productID)) {
					return electronics[i];
				}
			}
			return null;
		}
		
		public static Product getProductByname(String productName) {
			for (int i = 0; i < ecount; i++) {
				if(electronics[i]!=null && electronics[i].getProductName().equalsIgnoreCase(productName)) {
					return electronics[i];
				}
				
			}
			return null;
		}
		 

	 }
	 
	 class Clothings extends Product {

		public Clothings(String productID, String productName, double price, int stock) {
			super(productID, productName, price, stock);
		}
		 static int max=100;
		static int ccount=0;
	    static Product [] clothings=new Product[max];
	 
		public static void addclothings(Clothings product)
		{
			
			if(ccount>100) {
				System.out.println("New items cannot be added");
			}
			
			clothings[ccount] = product;
			ccount++;
			System.out.println("Clothing item added Sucessfully");
		}
		
		public static Product getProductByid(String productID) {
			 for (int i = 0; i < ccount; i++) {
				if(clothings[i]!=null && clothings[i].getProductID().equals(productID)) {
					return clothings[i];
				}
			}
			 return null;
		}
		
		public static Product getProductByname(String productName) {
			for (int i = 0; i < ccount; i++) {
				if(clothings[i]!=null && clothings[i].getProductName().equalsIgnoreCase(productName)) {
					return clothings[i];
					
				}
				
			}
			return null;
			
		}
		 
		

	 }	


