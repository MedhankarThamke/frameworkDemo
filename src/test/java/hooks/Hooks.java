

package hooks;

import java.io.IOException;
import java.util.Properties;

import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BaseClass {

    // Keep track of last active module so we know when to reinitialize the report.
    private static String lastActiveModule = "";

    @Before
    public void startBrowser(Scenario scenario) throws IOException {
        // Determine active module from tags
        String activeModule = "hotel";
        for (String tag : scenario.getSourceTagNames()){
            if(tag.equalsIgnoreCase("@TicketBooking")){
                activeModule = "ticket";
                break;
            }
        }

        // Programmatically set the activeModule BEFORE loading config
        if (prop == null) prop = new Properties();
        prop.setProperty("activeModule", activeModule);

        // Now load rest of config
        loadConfig();

        if (!activeModule.equalsIgnoreCase(lastActiveModule)) {
            if(extent != null) {
                flushExtentReport();
                extent = null;
            }
            initExtentReport();
            lastActiveModule = activeModule;
        }

        extentTest = extent.createTest(scenario.getName());
        launchBrowser();
        System.out.println("Starting " + activeModule.toUpperCase() + " Test...");
    }

    
    @After
    public void closeBrowser(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotPath = takeScreenshot(scenario.getName().replace(" ", "_"));
            try {
                extentTest.fail("Scenario failed").addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println("Screenshot captured: " + screenshotPath);
        } else {
            extentTest.pass("Scenario passed");
        }
        tearDown();
        System.out.println("Test completed, browser closed.");
      
    }
}

