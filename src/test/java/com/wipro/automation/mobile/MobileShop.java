package com.wipro.automation.mobile;
import com.wipro.automation.Config;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.net.URI;
import java.time.Duration;
public class MobileShop {
 private AndroidDriver driver;
 public void start() throws Exception {
 String app=Config.get("mobile.app");
 if(app.isBlank()) throw new IllegalStateException("Set mobile.app to the APK absolute path");
 var options=new UiAutomator2Options().setDeviceName(Config.get("mobile.device")).setApp(app);
 driver=new AndroidDriver(URI.create(Config.get("mobile.url")).toURL(),options);
 }
 public WebElement text(String text){
 return new WebDriverWait(driver,Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOfElementLocated(AppiumText(text)));
 }
 private By AppiumText(String text){return io.appium.java_client.AppiumBy.androidUIAutomator("new UiSelector().text("+quote(text)+")");}
 private String quote(String s){return "\"" + s.replace("\\","\\\\").replace("\"","\\\"") + "\"";}
 public void tap(String text){text(text).click();}
 public byte[] screenshot(){return driver.getScreenshotAs(OutputType.BYTES);}
 public void close(){if(driver!=null){driver.quit();driver=null;}}

}
