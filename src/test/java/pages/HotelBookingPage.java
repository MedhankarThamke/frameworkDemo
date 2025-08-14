package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class HotelBookingPage {

    WebDriver driver;

    // Constructor
    public HotelBookingPage(WebDriver driver) {
        this.driver = driver;
    }

    //locator
    


    // Actions
    
    public boolean isFirstNamErrorMessageDisplayed() {
    	return driver.findElement(By.id("nameError")).isDisplayed();
    }
    
    public boolean isBookingSuccessDisplayed() {
        return driver.findElement(By.id("output1")).isDisplayed();
    }

    public void setFirstName(String fname) {
        driver.findElement(By.id("firstName")).sendKeys(fname);
    }

    public void setLastName(String lname) {
        driver.findElement(By.id("lastName")).sendKeys(lname);
    }

    public void setEmail(String email) {
        driver.findElement(By.id("email")).sendKeys(email);
    }

    public void setPhone(String phone) {
        driver.findElement(By.id("phone")).sendKeys(phone);
    }

    public void selectRoomType(String room) {
        WebElement dropdown = driver.findElement(By.name("Room Type"));
        new Select(dropdown).selectByVisibleText(room);
    }

    public void setGuests(String guestCount) {
        driver.findElement(By.id("guest")).sendKeys(guestCount);
    }

    public void setCheckInDate(String date) {
        driver.findElement(By.id("checkIn")).sendKeys(date);
    }

    public void setCheckOutDate(String date) {
        driver.findElement(By.id("checkOut")).sendKeys(date);
    }

    public void setPrice(String price) {
        // Handle slider by JavaScript if needed; for now send keys
        WebElement slider = driver.findElement(By.id("myRange"));
        slider.sendKeys(price); // Optional: implement JS executor for better control
    }

    public void selectPickup(String option) {
        if(option.equalsIgnoreCase("YES")) {
            driver.findElement(By.id("yes")).click();
        }
    }

    public void selectRating(String rating) {
        WebElement ratingDropdown = driver.findElement(By.id("rating"));
        new Select(ratingDropdown).selectByVisibleText(rating);
    }

    public void selectLocation(String location) {
        // Same ID as rating — find using name
        WebElement locationDropdown = driver.findElement(By.name("location"));
        new Select(locationDropdown).selectByVisibleText(location);
    }

    public void enterMessage(String message) {
        driver.findElement(By.id("message")).sendKeys(message);
    }

    public void submitForm() {
        driver.findElement(By.id("submit")).click();
    }
}

