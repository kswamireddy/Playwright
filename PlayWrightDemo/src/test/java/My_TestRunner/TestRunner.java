package My_TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features = "C:/Users/Swami Reddy/eclipse-workspace/PlayWrightDemo/PlayWrightDemo/src/resources/test/opencart.feature", glue = {
		"OpencartLoginTest" }, plugin = { "pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json",
/* "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" */ })

public class TestRunner {

}
