package com.wipro.automation.steps;
import com.wipro.automation.mobile.MobileShop;
import io.cucumber.java.en.*;
import java.nio.file.*;
import java.util.UUID;

public class MobileSteps {
 private final MobileShop shop=new MobileShop();
 private boolean started;
 private void evidence(String name){
  try {
   Path dir=Path.of("target","mobile-screenshots");Files.createDirectories(dir);
   Files.write(dir.resolve(name+".png"),shop.screenshot());
  } catch(java.io.IOException e){throw new java.io.UncheckedIOException(e);}
 }
 @io.cucumber.java.Before("@mobile") public void start() throws Exception {shop.start();started=true;}
 @io.cucumber.java.After("@mobile") public void stop(io.cucumber.java.Scenario scenario) throws Exception {
  try {
   if(started){
    byte[] image=shop.screenshot();
    scenario.attach(image,"image/png","Android final screen");
    Path dir=Path.of("target","mobile-screenshots");Files.createDirectories(dir);
    Files.write(dir.resolve(UUID.randomUUID()+".png"),image);
   }
  } finally {shop.close();}
 }
 @Then("the Android catalog is displayed") public void catalog(){shop.find("productRV");}
 @When("I select the first Android product") public void select(){shop.tap("productIV");}
 @Then("the Android product details are displayed") public void details(){shop.find("productTV");shop.find("priceTV");evidence("product-details");}
 @When("I add the Android product to the cart") public void add(){shop.scrollTap("cartBt");}
 @When("I open the Android cart") public void cart(){shop.tap("cartRL");}
 @Then("the Android cart contains a product") public void checkCart(){shop.find("productRV");shop.find("titleTV");evidence("cart");}
 @When("I proceed to Android checkout") public void checkout(){shop.tap("cartBt");}
 @When("I submit the demo Android login") public void login(){
  shop.fill("nameET","bod@example.com");shop.fill("passwordET","10203040");shop.hideKeyboard();shop.scrollTap("loginBtn");
 }
 @When("I enter Android shipping details") public void shipping(){
  shop.fill("fullNameET","Demo User");shop.fill("address1ET","123 Demo Street");
  shop.fill("cityET","Austin");shop.fill("stateET","Texas");shop.fill("zipET","78701");
  shop.fill("countryET","United States");shop.hideKeyboard();shop.scrollTap("paymentBtn");
 }
 @When("I enter Android demo payment details") public void payment(){
  shop.fill("nameET","Demo User");shop.fill("cardNumberET","3258125675687891");
  shop.fill("expirationDateET","12/30");shop.fill("securityCodeET","123");
  shop.hideKeyboard();shop.scrollTap("paymentBtn");
 }
 @When("I place the Android demo order") public void place(){shop.scrollTap("paymentBtn");}
 @Then("Android order completion is displayed") public void complete(){shop.find("completeTV");evidence("order-complete");}
 @When("I continue Android shopping") public void continueShopping(){shop.scrollTap("shoopingBt");}
}
