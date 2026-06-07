package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import POJOClasses.createOrderResp;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.testDataBuild;
import resources.utils;

public class stepDefinition extends utils {
	testDataBuild data = new testDataBuild();
	RequestSpecification Loginreq;
	createOrderResp response;
	ResponseSpecification respSpec;
	Response res;
	String resp;
	public static String tokenId;
	public static String value;
	public static String userId;

	@Given("Login API Payload with email {string} and password {string}")
	public void login_api_payload_with_email_and_password(String username, String password) throws IOException {

		Loginreq = given().spec(loginAPIRequestSpecification()).body(data.addLoginData(username, password));

	}

	@When("user calls {string} API with {string} https request")
	public void user_calls_api_with_https_request(String resource, String httpMethod) {
		APIResources pathParameter = APIResources.valueOf(resource);
		pathParameter.getResource();
		respSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if (httpMethod.equalsIgnoreCase("POST")) {
			res = Loginreq.when().post(pathParameter.getResource()).then().extract().response();

		} else if (httpMethod.equalsIgnoreCase("GET")) {
			res = Loginreq.when().get(pathParameter.getResource()).then().extract().response();

		} else if (httpMethod.equalsIgnoreCase("DELETE")) {
			res = Loginreq.when().delete(pathParameter.getResource()).then().extract().response();

		}
	}

	@Then("the API call is success with status code {int}")
	public void the_api_call_is_success_with_status_code(Integer int1) {
		assertEquals(int1.intValue(), res.getStatusCode());
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String value) {
		assertEquals(getJsonPath(res, key), value);

	}

	@Then("extract {string} and {string} from response")
	public void extract_and_from_response(String tokenKey, String userKey) {
		tokenId = getJsonPath(res, tokenKey);
		userId = getJsonPath(res, userKey);
		System.out.println("token generated is :" + tokenId);
		System.out.println("userId generated is :" + userId);

	}

	@Given("Add Product API Payload with productName {string} category {string} subCategory {string} price {string} description {string} image {string}")
	public void add_product_api_payload(String productName, String category, String subCategory, String price,
			String description, String image) throws IOException {
		// Build request spec dynamically with values from feature file
		Loginreq = given().spec(addProductReqSpec(productName, category, subCategory, price, description, image));
	}

	@Then("extract {string} from response")
	public void extract_from_response(String key) {
		value = getJsonPath(res, key);
		System.out.println(key + "generated is :" + value);
		if (key.equalsIgnoreCase("productId")) {
			String generatedProductId = value;
		} else if (key.equalsIgnoreCase("productOrderId")) {
			// store orderId for delete order scenario
			createOrderResp OrderIdinResp = res.as(createOrderResp.class);
			value = OrderIdinResp.getProductOrderId().get(0);

		}
	}

	@Given("Create Order API Payload with country {string} productOrderedId {string}")
	public void create_order_api_payload_with_country_product_ordered_id(String countryName, String orderkey)
			throws IOException {

		Loginreq = given().spec(createOrderReqSpec()).body(data.orderData(countryName, orderkey));

	}

	@Given("Delete Order API is ready")
	public void delete_order_api_is_ready() throws IOException {
		Loginreq = given().spec(deleteOrderReqSpec()).pathParam("productOrderId", value);
	}
}
