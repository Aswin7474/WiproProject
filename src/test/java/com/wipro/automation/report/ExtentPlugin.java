package com.wipro.automation.report;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.util.Base64;
public class ExtentPlugin implements ConcurrentEventListener {
 private final ExtentReports reports=new ExtentReports();
 private final ThreadLocal<ExtentTest> current=new ThreadLocal<>();
 public ExtentPlugin(){reports.attachReporter(new ExtentSparkReporter("target/reports/extent.html"));}
 public void setEventPublisher(EventPublisher p){
 p.registerHandlerFor(TestCaseStarted.class,e -> current.set(reports.createTest(e.getTestCase().getName())));
 p.registerHandlerFor(TestStepFinished.class,e -> {
 if(e.getResult().getError()!=null) current.get().fail(e.getResult().getError());
 });
 p.registerHandlerFor(EmbedEvent.class,e -> {
 if("image/png".equals(e.getMediaType())) current.get().addScreenCaptureFromBase64String(Base64.getEncoder().encodeToString(e.getData()));
 });
 p.registerHandlerFor(TestCaseFinished.class,e -> {
 var t=current.get();
 switch(e.getResult().getStatus()){
 case PASSED -> t.pass("Passed");
 case SKIPPED -> t.skip("Skipped");
 default -> t.fail("Failed");
 }
 current.remove();
 });
 p.registerHandlerFor(TestRunFinished.class,e -> reports.flush());
 }
}
