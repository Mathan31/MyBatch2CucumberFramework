package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "./src/test/resources/features/",
		glue = {"steps","hooks"}, 
		dryRun = false,
		tags = "@Smoke", 
		plugin = {"pretty","json:target/reports/search.json","html:target/reports/search.html",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		)
/**
 * Framework Flow
 * ==============
 *  Test Runner --> PicoTestContext contructor will instatiate the browserfactory and invoke the new browser -->
 *  Feature --> Stepdefinition --> Pages and perform all the actions
 */

public class TestngRunner extends AbstractTestNGCucumberTests{

}
