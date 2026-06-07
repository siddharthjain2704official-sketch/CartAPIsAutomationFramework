package resources;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import stepDefinitions.stepDefinition;

public class utils {
	public static RequestSpecification LoginreqSpec;

	
	

	public RequestSpecification loginAPIRequestSpecification() throws IOException

	{
		if (LoginreqSpec == null) {
			PrintStream log = new PrintStream(new FileOutputStream("logging.txt", true));
			RequestSpecBuilder r = new RequestSpecBuilder();
			r.setBaseUri(getGlobalValues("baseUrl")).addQueryParam("key", "qaclick123").setContentType(ContentType.JSON)
					.addFilter(RequestLoggingFilter.logRequestTo(log))
					.addFilter(ResponseLoggingFilter.logResponseTo(log));
			LoginreqSpec = r.build();
			return LoginreqSpec;
		} else {
			return LoginreqSpec;
		}

	}

	public static String getGlobalValues(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\HP\\eclipse-workspace\\APIFrameworkDesign\\src\\test\\java\\resources\\global.properties");
		prop.load(fis);
		prop.getProperty(key);
		return prop.getProperty(key);
	}

	public String getJsonPath(Response response, String key) {
		String resp = response.asString();
		JsonPath js = new JsonPath(resp);
		return js.get(key).toString();

	}

	public RequestSpecification addProductReqSpec(String productName, String category, String subCategory, String price,
			String description, String image) throws IOException {
		PrintStream log = new PrintStream(new FileOutputStream("logging.txt", true));
		RequestSpecBuilder r = new RequestSpecBuilder();
		
		r.setBaseUri(getGlobalValues("baseUrl")).addHeader("Authorization", stepDefinition.tokenId) // token from login
				.addFormParam("productName", productName).addFormParam("productAddedBy", stepDefinition.userId) // userId
																												// from
																												// login
				.addFormParam("productCategory", category).addFormParam("productSubCategory", subCategory)
				.addFormParam("productPrice", price).addFormParam("productDescription", description)
				.addMultiPart("productImage", new File(image)).addFilter(RequestLoggingFilter.logRequestTo(log))
				.addFilter(ResponseLoggingFilter.logResponseTo(log));
		return r.build();
	}

	
	public RequestSpecification createOrderReqSpec() throws IOException {
		PrintStream log = new PrintStream(new FileOutputStream("logging.txt", true));
		RequestSpecBuilder r = new RequestSpecBuilder();
		
		return r.addHeader("Authorization", stepDefinition.tokenId).setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).addFilter(RequestLoggingFilter.logRequestTo(log)).addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
		
		
	}
	
	public RequestSpecification deleteOrderReqSpec() throws IOException {
		PrintStream log = new PrintStream(new FileOutputStream("logging.txt", true));
		RequestSpecBuilder r = new RequestSpecBuilder();
		return r.addHeader("Authorization", stepDefinition.tokenId).setBaseUri(getGlobalValues("baseUrl")).addFilter(RequestLoggingFilter.logRequestTo(log)).addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
		
		
	}
}
