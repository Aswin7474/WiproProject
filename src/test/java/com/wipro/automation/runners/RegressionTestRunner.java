package com.wipro.automation.runners;
import io.cucumber.testng.*;
@CucumberOptions(features="src/test/resources/features", glue="com.wipro.automation", tags="@regression", plugin={"pretty","com.wipro.automation.report.ExtentPlugin","html:target/cucumber-regression.html"})
public class RegressionTestRunner extends AbstractTestNGCucumberTests {}
