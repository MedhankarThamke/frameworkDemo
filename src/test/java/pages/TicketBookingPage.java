package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TicketBookingPage {
    WebDriver driver;

    //constructor
    public TicketBookingPage(WebDriver driver) {
        this.driver = driver;
    }

    
    //actions
    public boolean isErrorMessageForFromDisplayed() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("fromError")));
        return driver.findElement(By.name("fromError")).isDisplayed();
    }
    public boolean isErrorMessageForToDisplayed() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("toError")));

    	return driver.findElement(By.name("toError")).isDisplayed();
    }
    public boolean isErrorMessageForPhoneNoDisplayed() {
    	return driver.findElement(By.id("phoneError")).isDisplayed();
    }

    
    public void setFrom(String from) {
        driver.findElement(By.id("from")).sendKeys(from);
    }

    public void setTo(String to) {
        driver.findElement(By.id("to")).sendKeys(to);
    }

    public void setBoarding(String boarding) {
        driver.findElement(By.id("boarding")).sendKeys(boarding);
    }

    public void setDropping(String dropping) {
        driver.findElement(By.id("dropping")).sendKeys(dropping);
    }

    public void setDate(String date) {
        driver.findElement(By.id("date")).sendKeys(date);
    }

    public void selectTime(String time) {
        new Select(driver.findElement(By.id("Time"))).selectByVisibleText(time);
    }

    public void selectBusType(String type) {
        new Select(driver.findElement(By.id("bus"))).selectByVisibleText(type);
    }

    public void setName(String name) {
        driver.findElement(By.id("name")).sendKeys(name);
    }

    public void setPhone(String phone) {
        driver.findElement(By.id("phone")).sendKeys(phone);
    }

    public void selectGender(String gender) {
        driver.findElement(By.id(gender.toLowerCase())).click(); // male/female/other
    }

    public void selectCountry(String country) {
        new Select(driver.findElement(By.id("country"))).selectByVisibleText(country);
    }

    public void setAddress(String address) {
        driver.findElement(By.id("address")).sendKeys(address);
    }

    public void submitForm() throws InterruptedException {
    	
//    	Thread.sleep(10000);
        driver.findElement(By.id("submit")).click();
    }

    public boolean isBookingSuccessDisplayed() {
        return driver.findElement(By.id("output1")).isDisplayed();
    }
}
