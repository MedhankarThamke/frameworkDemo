package base;

import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static WebDriver driver;
    public static Properties prop;
    public static Logger logger = LogManager.getLogger(BaseClass.class);

    public static ExtentReports extent;
    public static ExtentTest extentTest;

    
    public static void initExtentReport() throws IOException {
        // Ensure properties are loaded before accessing them.
        if (prop == null) {
            throw new IllegalStateException("Properties not loaded. Call loadConfig() first.");
        }
        
        if (extent == null) {
//            String activeModule = prop.getProperty("activeModule");
//            String timestamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmm").format(new java.util.Date());
            String reportDir = "target/ExtentReport/";
//            String reportPath = reportDir + "ExtentReport_" + activeModule + "_" + timestamp + ".html";
        	String moduleName = System.getProperty("moduleName", "UnknownModule");
        	String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        	String reportPath = System.getProperty("user.dir") + "/ExtentReports/" + moduleName + "_" + timestamp + ".html";

        	ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            // Ensure the report directory exists.
            File dir = new File(reportDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            File config = new File("src/test/resources/extent-config.xml");
            if (config.exists()) {
                reporter.loadXMLConfig(config);
            }

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
    }


    // Flush Extent Report (Call once after all tests are done)
    public static void flushExtentReport() {
        if (extent != null) {
            extent.flush();
        }
    }

    // Load properties from config file
    public void loadConfig() {
        try {
            if (prop == null) {
                prop = new Properties();
            }
            FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");
            Properties loadedProp = new Properties();
            loadedProp.load(fis);

            // Merge loaded properties into existing 'prop'
            for (String key : loadedProp.stringPropertyNames()) {
                // Don’t overwrite if already set (like activeModule from Hooks)
                if (!prop.containsKey(key)) {
                    prop.setProperty(key, loadedProp.getProperty(key));
                }
            }

            logger.info("Configuration file loaded successfully.");
        } catch (IOException e) {
            logger.error("Failed to load config file: " + e.getMessage());
        }
    }

    
    public void launchBrowser() {
        // Use lastActiveModule from Hooks instead of reading from config again
        String activeModule = prop.getProperty("activeModule");
        String url = prop.getProperty(activeModule + ".url");
        
        String browser = prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
        	ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless"); // Run without UI
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(options);
            logger.info("Chrome browser launched.");
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            logger.info("Edge browser launched.");
        } else {
            logger.error("Unsupported browser specified in config file.");
        }

        driver.manage().window().maximize();
        driver.get(url);
        logger.info("Navigated to URL: " + url);
    }


    
    // Quit browser
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed.");
        }
    }

    // Take screenshot
    public String takeScreenshot(String screenshotName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        
        String destPath = "src/test/resources/screenshots/" + screenshotName + "_" + System.currentTimeMillis() + ".png";
        File destination = new File(destPath);
        try {
            FileUtils.copyFile(source, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return destPath;
    }
}