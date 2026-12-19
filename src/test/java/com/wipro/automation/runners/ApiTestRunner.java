package com.wipro.automation.runners;
import io.cucumber.testng.*;
@CucumberOptions(features="src/test/resources/features", glue="com.wipro.automation", tags="@api", plugin={"pretty","com.wipro.automation.report.ExtentPlugin","html:target/cucumber-api.html"})
public class ApiTestRunner extends AbstractTestNGCucumberTests {}
