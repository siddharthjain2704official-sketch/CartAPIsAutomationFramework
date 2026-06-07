package resources;

import java.util.ArrayList;
import java.util.List;

import POJOClasses.LoginAPIReq;
import POJOClasses.OrdersReq;
import POJOClasses.createOrderReq;
import stepDefinitions.stepDefinition;

public class testDataBuild {
	public LoginAPIReq addLoginData(String username, String password) {
		LoginAPIReq l = new LoginAPIReq();
		l.setUserEmail("sunny.sid@gmail.com");
		l.setUserPassword("Mobile@123");
		return l;

	}
	
	public  OrdersReq orderData(String country, String ProdOrderId) {
		createOrderReq cor = new createOrderReq();
		cor.setCountry("India");
		cor.setProductOrderedId(stepDefinition.value);
	    List <createOrderReq> orders = new ArrayList<>();
	    orders.add(cor);
	    OrdersReq or = new OrdersReq();
	    or.setOrders(orders);
		return or;
		
	}


}
