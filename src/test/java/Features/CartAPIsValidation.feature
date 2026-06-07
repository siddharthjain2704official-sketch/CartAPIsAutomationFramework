Feature: Cart API Validation
  Validate the end-to-end cart workflow including login, 
  adding a product, creating an order, and deleting the order.

  @Login  @Regression
  Scenario: Verify user can login successfully
    Given Login API Payload with email "<email>" and password "<password>"
    When user calls "Login" API with "POST" https request
    Then the API call is success with status code 200
    And "message" in response body is "Login Successfully"
    And extract "token" and "userId" from response

  @Regression @AddProduct
  Scenario: Verify product can be added successfully
    Given Add Product API Payload with productName "Laptop" category "Electronics" subCategory "Computers" price "50000" description "Gaming laptop" image "C:\Users\HP\Downloads\jd_product_list.jpg"
    When user calls "addProduct" API with "POST" https request
    Then the API call is success with status code 201
    And "message" in response body is "Product Added Successfully"
    And extract "productId" from response
    
  @Regression @createOrder
  Scenario: Verify order can be placed successfully
    Given Create Order API Payload with country "<country>" productOrderedId "productId" 
    When user calls "createOrder" API with "POST" https request
    Then the API call is success with status code 201
    And "message" in response body is "Order Placed Successfully"
    And extract "productOrderId" from response
    
  @Regression @deleteOrder
Scenario: Verify order can be deleted successfully
  Given Delete Order API is ready
  When user calls "deleteOrder" API with "DELETE" https request
  Then the API call is success with status code 200
  And "message" in response body is "Product Deleted Successfully"

   
  
