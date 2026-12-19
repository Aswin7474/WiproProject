package com.wipro.automation.steps;
import com.wipro.automation.mobile.MobileShop;
import io.cucumber.java.en.*;
public class MobileSteps {
 private final MobileShop shop=new MobileShop();
 @io.cucumber.java.Before("@mobile") public void start() throws Exception {shop.start();}
 @io.cucumber.java.After("@mobile") public void stop(io.cucumber.java.Scenario s){
 try{if(s.isFailed())s.attach(shop.screenshot(),"image/png","failure");} finally{shop.close();}
 }
 @Then("mobile screen displays {string}") public void display(String text){shop.text(text);}
 @When("I tap mobile text {string}") public void tap(String text){shop.tap(text);}
}
