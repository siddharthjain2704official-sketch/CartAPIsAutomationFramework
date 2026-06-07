package resources;

public enum APIResources {
	Login ("/api/ecom/auth/login"),
	addProduct("/api/ecom/product/add-product"),
	createOrder("/api/ecom/order/create-order"),
	deleteOrder("/api/ecom/product/delete-product/{productOrderId}");

	private  String resource;
	
	APIResources(String resource){
		this.resource=resource;
	}
	 public String getResource() {
		 return resource;
	 }
}
