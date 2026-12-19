package com.wipro.automation.runners;
import io.cucumber.testng.*;
@CucumberOptions(features="src/test/resources/features", glue="com.wipro.automation", tags="@web", plugin={"pretty","com.wipro.automation.report.ExtentPlugin","html:target/cucumber-web.html"})
public class WebTestRunner extends AbstractTestNGCucumberTests {}
