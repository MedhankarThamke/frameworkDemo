package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
//	features = "src/test/resources/features/hotelBooking.feature",
//    features = "src/test/resources/features/ticketBooking.feature",
		
		features = {
			    "src/test/resources/features/hotelBooking.feature",
			    "src/test/resources/features/ticketBooking.feature"
			},

		glue = {"stepdefinitions", "hooks"},  // include hooks if you're using them
    plugin = {
        "pretty",
//        to generate cucumber report
        "html:target/ExtentReport/cucumberreport.html",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    monochrome = true,
    publish = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
