package com.wipro.automation.api;
import com.wipro.automation.Config;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
public class ShopApi {
 private RequestSpecification request(){return given().spec(new RequestSpecBuilder().setBaseUri(Config.get("api.url")).setContentType("application/json").build());}
 public Response products(){return request().get("/products");}
 public Response product(int id){return request().get("/products/{id}",id);}
 public Response search(String q){return request().queryParam("q",q).get("/products/search");}
 public Response categories(){return request().get("/products/categories");}
 public Response login(String user,String password){return request().body(java.util.Map.of("username",user,"password",password)).post("/auth/login");}
 public Response me(String token){return request().auth().oauth2(token).get("/auth/me");}
 public Response carts(){return request().get("/carts");}
 public Response cart(int id){return request().get("/carts/{id}",id);}
 public Response add(){return request().body(java.util.Map.of("userId",1,"products",java.util.List.of(java.util.Map.of("id",1,"quantity",1)))).post("/carts/add");}
 public Response update(){return request().body(java.util.Map.of("merge",true,"products",java.util.List.of(java.util.Map.of("id",1,"quantity",2)))).put("/carts/1");}
 public Response delete(){return request().delete("/carts/1");}
}
