package com.wipro.automation.web;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import com.wipro.automation.Config;
public class WebShop {
 private WebDriver driver;
 public void start(){
 ChromeOptions options=new ChromeOptions();
 if(Boolean.parseBoolean(Config.get("web.headless"))) options.addArguments("--headless=new");
 driver=new ChromeDriver(options);
 driver.get(Config.get("web.url"));
 }
 public WebElement element(By by){return new WebDriverWait(driver,Duration.ofSeconds(15)).until(ExpectedConditions.elementToBeClickable(by));}
 public void click(String id){element(By.id(id)).click();}
 public void fill(String id,String value){element(By.id(id)).sendKeys(value);}
 public void login(String user,String password){fill("user-name",user);fill("password",password);click("login-button");}
 public boolean visible(By by){return element(by).isDisplayed();}
 public void clickCart(){element(By.className("shopping_cart_link")).click();}
 public void close(){if(driver!=null){driver.quit();driver=null;}}
 public byte[] screenshot(){return ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);}
}
