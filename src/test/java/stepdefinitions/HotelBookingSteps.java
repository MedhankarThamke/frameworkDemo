package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.HotelBookingPage;
import utility.ExcelUtil;

import org.testng.Assert;


public class HotelBookingSteps extends BaseClass {

    HotelBookingPage hotelBooking;

    @Given("Open Hotel Booking form")
    public void openForm() {
//        launchBrowser();
        hotelBooking = new HotelBookingPage(driver);
    }

    @When("I fill all fields from Excel row {string}")
    public void i_fill_all_fields_from_excel_row(String rowNumStr) throws Exception {
        int rowNum = Integer.parseInt(rowNumStr);

        // Load Excel data
        ExcelUtil.setExcelFile("src/test/resources/testdata/bookingdata.xlsx", "Sheet1");

        hotelBooking.setFirstName(ExcelUtil.getCellData(rowNum, 0));
        hotelBooking.setLastName(ExcelUtil.getCellData(rowNum, 1));
        hotelBooking.setEmail(ExcelUtil.getCellData(rowNum, 2));
        hotelBooking.setPhone(ExcelUtil.getCellData(rowNum, 3));
        hotelBooking.selectRoomType(ExcelUtil.getCellData(rowNum, 4));
        hotelBooking.setGuests(ExcelUtil.getCellData(rowNum, 5));
        hotelBooking.setCheckInDate(ExcelUtil.getCellData(rowNum, 6));
        hotelBooking.setCheckOutDate(ExcelUtil.getCellData(rowNum, 7));
        hotelBooking.setPrice(ExcelUtil.getCellData(rowNum, 8));
        hotelBooking.selectPickup(ExcelUtil.getCellData(rowNum, 9));
        hotelBooking.selectRating(ExcelUtil.getCellData(rowNum, 10));
        hotelBooking.selectLocation(ExcelUtil.getCellData(rowNum, 11));
        hotelBooking.enterMessage(ExcelUtil.getCellData(rowNum, 12));
        
    }
    
    //firstname
    @When("I fill all required fields from Excel row {string} except First Name")
    public void enterHotelBookingDetailsExceptFirstname(String rowNumStr) throws Exception {
    	int rowNum = Integer.parseInt(rowNumStr);
    	
    	// Load Excel data
    	ExcelUtil.setExcelFile("src/test/resources/testdata/bookingdata.xlsx", "Sheet1");
    	
    	hotelBooking.setFirstName(ExcelUtil.getCellData(rowNum, 0));
    	hotelBooking.setLastName(ExcelUtil.getCellData(rowNum, 1));
    	hotelBooking.setEmail(ExcelUtil.getCellData(rowNum, 2));
    	hotelBooking.setPhone(ExcelUtil.getCellData(rowNum, 3));
    	hotelBooking.selectRoomType(ExcelUtil.getCellData(rowNum, 4));
    	hotelBooking.setGuests(ExcelUtil.getCellData(rowNum, 5));
    	hotelBooking.setCheckInDate(ExcelUtil.getCellData(rowNum, 6));
    	hotelBooking.setCheckOutDate(ExcelUtil.getCellData(rowNum, 7));
    	hotelBooking.setPrice(ExcelUtil.getCellData(rowNum, 8));
    	hotelBooking.selectPickup(ExcelUtil.getCellData(rowNum, 9));
    	hotelBooking.selectRating(ExcelUtil.getCellData(rowNum, 10));
    	hotelBooking.selectLocation(ExcelUtil.getCellData(rowNum, 11));
    	hotelBooking.enterMessage(ExcelUtil.getCellData(rowNum, 12));
    	
    	Thread.sleep(4000); 
    	
    }
    
    //invalid dates
    @When("I fill all fields from Excel row {string} and fill check-in and check-out with invalid dates")
    public void i_fill_all_fields_from_excel_row_and_fill_check_in_and_check_out_with_invalid_dates(String rowNumStr) throws Exception {
    	int rowNum = Integer.parseInt(rowNumStr);
    	
    	// Load Excel data
    	ExcelUtil.setExcelFile("src/test/resources/testdata/bookingdata.xlsx", "Sheet1");
    	
    	hotelBooking.setFirstName(ExcelUtil.getCellData(rowNum, 0));
    	hotelBooking.setLastName(ExcelUtil.getCellData(rowNum, 1));
    	hotelBooking.setEmail(ExcelUtil.getCellData(rowNum, 2));
    	hotelBooking.setPhone(ExcelUtil.getCellData(rowNum, 3));
    	hotelBooking.selectRoomType(ExcelUtil.getCellData(rowNum, 4));
    	hotelBooking.setGuests(ExcelUtil.getCellData(rowNum, 5));
    	hotelBooking.setCheckInDate(ExcelUtil.getCellData(rowNum, 6));
    	hotelBooking.setCheckOutDate(ExcelUtil.getCellData(rowNum, 7));
    	hotelBooking.setPrice(ExcelUtil.getCellData(rowNum, 8));
    	hotelBooking.selectPickup(ExcelUtil.getCellData(rowNum, 9));
    	hotelBooking.selectRating(ExcelUtil.getCellData(rowNum, 10));
    	hotelBooking.selectLocation(ExcelUtil.getCellData(rowNum, 11));
    	hotelBooking.enterMessage(ExcelUtil.getCellData(rowNum, 12));
    	Thread.sleep(4000);
    	
    }

    @And("Submit hotel booking form")
    public void submitForm() {
        hotelBooking.submitForm();
    }
    
    //phone number
    @When("I fill all fields from Excel row {string} I enter alphabets in the phone number field from Excel row")
    public void i_fill_all_fields_from_excel_row_i_enter_alphabets_in_the_phone_number_field_from_excel_row(String rowNumStr) throws Exception {
    	int rowNum = Integer.parseInt(rowNumStr);
    	
    	// Load Excel data
    	ExcelUtil.setExcelFile("src/test/resources/testdata/bookingdata.xlsx", "Sheet1");
    	
    	hotelBooking.setFirstName(ExcelUtil.getCellData(rowNum, 0));
    	hotelBooking.setLastName(ExcelUtil.getCellData(rowNum, 1));
    	hotelBooking.setEmail(ExcelUtil.getCellData(rowNum, 2));
    	hotelBooking.setPhone(ExcelUtil.getCellData(rowNum, 3));
    	hotelBooking.selectRoomType(ExcelUtil.getCellData(rowNum, 4));
    	hotelBooking.setGuests(ExcelUtil.getCellData(rowNum, 5));
    	hotelBooking.setCheckInDate(ExcelUtil.getCellData(rowNum, 6));
    	hotelBooking.setCheckOutDate(ExcelUtil.getCellData(rowNum, 7));
    	hotelBooking.setPrice(ExcelUtil.getCellData(rowNum, 8));
    	hotelBooking.selectPickup(ExcelUtil.getCellData(rowNum, 9));
    	hotelBooking.selectRating(ExcelUtil.getCellData(rowNum, 10));
    	hotelBooking.selectLocation(ExcelUtil.getCellData(rowNum, 11));
    	hotelBooking.enterMessage(ExcelUtil.getCellData(rowNum, 12));
    	Thread.sleep(4000);
    	
    }
//    
//    @And("Submit hotel booking form")
//    public void submitForm() {
//    	hotelBooking.submitForm();
//    }

    //firstname
    @Then("error message should be displayed for first name")
    public void error_message_should_be_displayed_for_first_name() {
        // Write code here that turns the phrase above into concrete actions
    	Assert.assertTrue(hotelBooking.isFirstNamErrorMessageDisplayed(), "Booking success message not displayed");
    }
    
    //invalid dates
    @Then("error message should be displayed for invalid dates")
    public void error_message_should_be_displayed_for_invalid_dates() {
    	// Write code here that turns the phrase above into concrete actions
    	Assert.assertFalse(hotelBooking.isBookingSuccessDisplayed(), "Booking success message not displayed");
    }
    
    //phone number
    @Then("error message should be displayed for invalid phone number")
    public void error_message_should_be_displayed_for_invalid_phone_number() {
    	// Write code here that turns the phrase above into concrete actions
    	Assert.assertFalse(hotelBooking.isBookingSuccessDisplayed(), "Booking success message not displayed");
    }
    
    
    @Then("I should see the hotel booking success message")
    public void validateBookingSuccess() {
        // You can validate the success message here
//        System.out.println("Booking submitted successfully!");
    	
        Assert.assertTrue(hotelBooking.isBookingSuccessDisplayed(), "Booking success message not displayed");

    }
}
