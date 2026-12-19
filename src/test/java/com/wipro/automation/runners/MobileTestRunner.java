package com.wipro.automation.runners;
import io.cucumber.testng.*;
@CucumberOptions(features="src/test/resources/features", glue="com.wipro.automation", tags="@mobile", plugin={"pretty","com.wipro.automation.report.ExtentPlugin","html:target/cucumber-mobile.html"})
public class MobileTestRunner extends AbstractTestNGCucumberTests {}
