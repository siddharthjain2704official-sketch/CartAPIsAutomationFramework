package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	@Before("@deleteOrder")
	public void beforeScenario() throws IOException {
		stepDefinition m = new stepDefinition();
		if (stepDefinition.tokenId == null) {
	        // Login
	        m.login_api_payload_with_email_and_password("sunny.sid@gmail.com", "Mobile@123");
	        m.user_calls_api_with_https_request("Login", "POST");
	        m.extract_and_from_response("token", "userId");

	        // Add Product
	        m.add_product_api_payload("Laptop", "Electronics", "Computers", "50000", "Gaming laptop", "C:\\Users\\HP\\Downloads\\jd_product_list.jpg");
	        m.user_calls_api_with_https_request("addProduct", "POST");
	        m.extract_from_response("productId");

	        // Create Order
	        m.create_order_api_payload_with_country_product_ordered_id("India", stepDefinition.value);
	        m.user_calls_api_with_https_request("createOrder", "POST");
	        m.extract_from_response("productOrderId");
		}
	}
}
