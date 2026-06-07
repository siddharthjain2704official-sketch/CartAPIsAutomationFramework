package CartAPIsTestCases;

import POJOClasses.LoginAPIReq;
import POJOClasses.OrdersReq;
import POJOClasses.createOrderReq;
import POJOClasses.createOrderResp;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CartAPIsTest {

	public static void main(String[] args) {
		//Login
		
		RequestSpecification LoginReqSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();
		LoginAPIReq req = new LoginAPIReq();
		req.setUserEmail("sunny.sid@gmail.com");
		req.setUserPassword("Mobile@123");
		String res = given().log().all().spec(LoginReqSpec).body(req)
		.when().post("/api/ecom/auth/login")
		.then().log().all().extract().response().asString();
		
		JsonPath js = new JsonPath(res);
		String token = js.get("token");
		String userId =js.get("userId");
		
		System.out.println(token);
		System.out.println(userId);
		
		
		//createProduct
		RequestSpecification CreateProdReqSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", token).build();
		String CreateProductResp =given().log().all().spec(CreateProdReqSpec).formParam("productName", "MilitaryCar7").formParam("productAddedBy", userId).formParam("productCategory", "fashion").formParam("productSubCategory", "paints").formParam("productPrice", "12345").formParam("productDescription", "Addias Originals").multiPart("productImage", new File("C:\\Users\\HP\\Downloads\\jd_product_list.jpg"))
		.when().post("/api/ecom/product/add-product").then().log().all().extract().response().asString();
		
		JsonPath js1 =new JsonPath(CreateProductResp);
		String productId =js1.get("productId");
		
		//CreateOrder
		RequestSpecification CreateOrderReqSpec = new RequestSpecBuilder().addHeader("Authorization", token).setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
		createOrderReq cor = new createOrderReq();
		cor.setCountry("India");
		cor.setProductOrderedId(productId);
	    List <createOrderReq> orders = new ArrayList<>();
	    orders.add(cor);
	    OrdersReq or = new OrdersReq();
	    or.setOrders(orders);
	    
	    createOrderResp resp =given().log().all().spec(CreateOrderReqSpec).body(or).when().post("api/ecom/order/create-order").then().log().all().extract().response().as(createOrderResp.class);
		String OrderId= resp.getProductOrderId().get(0);
		System.out.println("Order Id is :" + " " + OrderId);
		
		
		//DeleteOrder
		RequestSpecification deleteOrderReqSpec = new RequestSpecBuilder().addHeader("Authorization", token).setBaseUri("https://rahulshettyacademy.com").build();
		String delResp =given().log().all().spec(deleteOrderReqSpec).pathParam("OrderId", OrderId).when().delete("/api/ecom/product/delete-product/{OrderId}").then().extract().response().asString();
		System.out.println(delResp);
	}
}