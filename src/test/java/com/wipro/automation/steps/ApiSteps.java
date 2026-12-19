package com.wipro.automation.steps;
import com.wipro.automation.api.ShopApi;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static org.testng.Assert.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
public class ApiSteps {
 private final ShopApi api=new ShopApi();
 private Response response;
 @When("API operation {string} is requested")
 public void request(String op){
 response=switch(op){
 case "products" -> api.products(); case "product" -> api.product(1);
 case "missing product" -> api.product(999999); case "search" -> api.search("phone");
 case "categories" -> api.categories(); case "carts" -> api.carts();
 case "cart" -> api.cart(1); case "add" -> api.add(); case "update" -> api.update();
 case "delete" -> api.delete(); case "invalid login" -> api.login("invalid","invalid");
 default -> throw new IllegalArgumentException(op);
 };
 }
 @Then("the API status is {int}")
 public void status(int code){assertEquals(response.statusCode(),code);}
 @And("the product schema is valid")
 public void schema(){response.then().body(matchesJsonSchemaInClasspath("schemas/product.json"));}
}
