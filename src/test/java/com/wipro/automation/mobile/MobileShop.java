package com.wipro.automation.mobile;
import com.wipro.automation.Config;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.net.URI;
import java.time.Duration;

public class MobileShop {
 private AndroidDriver driver;
 private static final String PACKAGE="com.saucelabs.mydemoapp.android";
 public void start() throws Exception {
  String app=Config.get("mobile.app");
  if(app.isBlank()) throw new IllegalStateException("Set mobile.app to the APK absolute path");
  var options=new UiAutomator2Options().setDeviceName(Config.get("mobile.device")).setApp(app)
   .setAppPackage(PACKAGE).setAutoGrantPermissions(true);
  driver=new AndroidDriver(URI.create(Config.get("mobile.url")).toURL(),options);
 }
 private By locator(String id){return AppiumBy.id(PACKAGE+":id/"+id);}
 public WebElement find(String id){
  return new WebDriverWait(driver,Duration.ofSeconds(30))
   .until(ExpectedConditions.visibilityOfElementLocated(locator(id)));
 }
 private WebElement reveal(String id){
  var matches=driver.findElements(locator(id));
  if(!matches.isEmpty() && matches.get(0).isDisplayed()) return matches.get(0);
  driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().resourceId(\""+PACKAGE+":id/"+id+"\"))"));
  return find(id);
 }
 public void tap(String id){find(id).click();}
 public void fill(String id,String value){
  var field=reveal(id);field.click();field.clear();field.sendKeys(value);hideKeyboard();
 }
 public void scrollTap(String id){reveal(id).click();}
 public void hideKeyboard(){if(driver.isKeyboardShown())driver.hideKeyboard();}
 public byte[] screenshot(){return driver.getScreenshotAs(OutputType.BYTES);}
 public void close(){if(driver!=null){driver.quit();driver=null;}}
}