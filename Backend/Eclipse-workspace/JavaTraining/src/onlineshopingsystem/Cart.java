package onlineshopingsystem;

 class Cart {
	
	private Product product;
	private OrderStatus orderStatus;
	
	public Cart(Product product) {
		this.product = product;
		this.orderStatus=OrderStatus.PENDING;
	}
	
	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

	public Product getProduct() {
		return product;
	}
 }

	class ShoppingCart{
		private double totalPrice=0;
		private int cartmax=20;
		static int itemcount=0;
		
		private Cart[] cartitems=new Cart[cartmax];
		
		public  Product addToCartByProductName(String productName) throws OutofStockException{
			Product product=Electronics.getProductByname(productName);
			if(product==null) {
				 product=Clothings.getProductByname(productName);
			}
			if(product==null) {
				System.err.println("Product Not Found!!!");
				return null;
			}
			addToCart(product.getProductID());
			return product;
		}
			
			public  void  addToCart(String productID) throws OutofStockException{
				Product product=Electronics.getProductByid(productID);
				if(product==null) {
					product=Clothings.getProductByid(productID);
				}
				
				if(product==null) {
					System.err.println("Product Not Found!!!");
					return;
				}
			if(product.getStock()>0) {
				if(itemcount< cartmax) {
					cartitems[itemcount]=new Cart(product);
					itemcount++;
					totalPrice=totalPrice+product.getPrice();
					product.setStock(product.getStock()-1);
					System.out.println(product.getProductName()+" added to cart!!!!");
				}
				else {
					System.out.println("Stock is full!!!");
				}
			}
				else {
					throw new OutofStockException("Product is out os stock!!!");
			}
		}
			
			public void removeItems(String productID) {
				for (int i = 0; i < itemcount; i++) {
					if(cartitems[i]!=null && cartitems[i].getProduct().getProductID().equals(productID)) {
						totalPrice=totalPrice-cartitems[i].getProduct().getPrice();
					
						cartitems[i].getProduct().setStock(cartitems[i].getProduct().getStock()+1);
						for (int j = i; j < itemcount - 1; j++) {
			                cartitems[j] = cartitems[j + 1];
			            }
						cartitems[itemcount-1]=null;
						itemcount--;
					}
				}
				System.out.println("Product removed from cart!!!!");
				
			}
			
			public void viewCart() {
				if(itemcount==0) {
					System.out.println("Cart is full!!!!");
					return;
				}
				
				else {
					for (int i = 0; i < itemcount; i++) {
						System.out.println(cartitems[i].getProduct().getProductName()+" - $ "
					+cartitems[i].getProduct().getPrice());
					}
				}
				
				System.out.println("Total price for items in your cart: $-  "+totalPrice);
			}
			
			public double getTotalPrice() {
				return totalPrice;
			}
			public void updateStatus(OrderStatus newStatus ) {
				for (int i = 0; i < itemcount; i++) {
					cartitems[i].setOrderStatus(newStatus);
					
				}
				System.out.println("Order status updated to: " + newStatus);
				
			}
			
			public void deliverOrder() {
				updateStatus(OrderStatus.DELIVERED);
				System.out.println("Order has been Delivered");
				
			}
			
			
			
			
	}
