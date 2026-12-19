package com.wipro.automation.steps;
import com.wipro.automation.web.WebShop;
import com.wipro.automation.Config;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import static org.testng.Assert.*;
public class WebSteps {
 private final WebShop shop=new WebShop();
 @io.cucumber.java.Before("@web") public void start(){shop.start();}
 @io.cucumber.java.After("@web") public void stop(io.cucumber.java.Scenario s){
 try{if(s.isFailed()) s.attach(shop.screenshot(),"image/png","failure");} finally{shop.close();}
 }
 @When("I sign in as {string}")
 public void login(String user){shop.login(user.equals("valid")?Config.get("web.user"):user, user.equals("valid")?Config.get("web.password"):"invalid");}
 @Then("the inventory is displayed")
 public void inventory(){assertTrue(shop.visible(By.className("inventory_list")));}
 @Then("the login error is displayed")
 public void error(){assertTrue(shop.visible(By.cssSelector("[data-test=error]")));}
 @When("I add the backpack")
 public void add(){shop.click("add-to-cart-sauce-labs-backpack");}
 @Then("the cart contains a backpack")
 public void cart(){shop.clickCart(); assertTrue(shop.visible(By.id("remove-sauce-labs-backpack")));}
}
