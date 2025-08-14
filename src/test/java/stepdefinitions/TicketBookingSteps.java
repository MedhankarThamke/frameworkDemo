package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.TicketBookingPage;
import utility.ExcelUtil;
import org.testng.Assert;

public class TicketBookingSteps extends BaseClass {

	TicketBookingPage ticketPage;

	@Given("Open Ticket Booking form")
	public void openTicketForm() {
//        launchBrowser();
		ticketPage = new TicketBookingPage(driver);
	}

	@When("I fill all fields from Excel row {string} to ticket form")
	public void fillForm(String rowNumStr) throws Exception {
		int row = Integer.parseInt(rowNumStr);
		ExcelUtil.setExcelFile("src/test/resources/testdata/ticketbooking.xlsx", "Sheet1");
		

		ticketPage.setFrom(ExcelUtil.getCellData(row, 0));
		ticketPage.setTo(ExcelUtil.getCellData(row, 1));
		ticketPage.setBoarding(ExcelUtil.getCellData(row, 2));
		ticketPage.setDropping(ExcelUtil.getCellData(row, 3));
		ticketPage.setDate(ExcelUtil.getCellData(row, 4));
		ticketPage.selectTime(ExcelUtil.getCellData(row, 5));
		ticketPage.selectBusType(ExcelUtil.getCellData(row, 6));
		ticketPage.setName(ExcelUtil.getCellData(row, 7));
		ticketPage.setPhone(ExcelUtil.getCellData(row, 8));
		ticketPage.selectGender(ExcelUtil.getCellData(row, 9));
		ticketPage.selectCountry(ExcelUtil.getCellData(row, 10));
		ticketPage.setAddress(ExcelUtil.getCellData(row, 11));
		
	}
	
	//From field
	@When("I fill all required fields from Excel row {string} except From field")
	public void i_fill_all_required_fields_from_excel_row_except_from_field(String rowNumStr) throws Exception {
		int row = Integer.parseInt(rowNumStr);
		ExcelUtil.setExcelFile("src/test/resources/testdata/ticketbooking.xlsx", "Sheet1");
		
		
		ticketPage.setFrom(ExcelUtil.getCellData(row, 0));
		ticketPage.setTo(ExcelUtil.getCellData(row, 1));
		ticketPage.setBoarding(ExcelUtil.getCellData(row, 2));
		ticketPage.setDropping(ExcelUtil.getCellData(row, 3));
		ticketPage.setDate(ExcelUtil.getCellData(row, 4));
		ticketPage.selectTime(ExcelUtil.getCellData(row, 5));
		ticketPage.selectBusType(ExcelUtil.getCellData(row, 6));
		ticketPage.setName(ExcelUtil.getCellData(row, 7));
		ticketPage.setPhone(ExcelUtil.getCellData(row, 8));
		ticketPage.selectGender(ExcelUtil.getCellData(row, 9));
		ticketPage.selectCountry(ExcelUtil.getCellData(row, 10));
		ticketPage.setAddress(ExcelUtil.getCellData(row, 11));
		
	}

	//To field
	@When("I fill all required fields from Excel row {string} except To field")
	public void i_fill_all_required_fields_from_excel_row_except_to_field(String rowNumStr) throws Exception {
		int row = Integer.parseInt(rowNumStr);
		ExcelUtil.setExcelFile("src/test/resources/testdata/ticketbooking.xlsx", "Sheet1");
		
		
		ticketPage.setFrom(ExcelUtil.getCellData(row, 0));
		ticketPage.setTo(ExcelUtil.getCellData(row, 1));
		ticketPage.setBoarding(ExcelUtil.getCellData(row, 2));
		ticketPage.setDropping(ExcelUtil.getCellData(row, 3));
		ticketPage.setDate(ExcelUtil.getCellData(row, 4));
		ticketPage.selectTime(ExcelUtil.getCellData(row, 5));
		ticketPage.selectBusType(ExcelUtil.getCellData(row, 6));
		ticketPage.setName(ExcelUtil.getCellData(row, 7));
		ticketPage.setPhone(ExcelUtil.getCellData(row, 8));
		ticketPage.selectGender(ExcelUtil.getCellData(row, 9));
		ticketPage.selectCountry(ExcelUtil.getCellData(row, 10));
		ticketPage.setAddress(ExcelUtil.getCellData(row, 11));
		
	}
	//phone no
	@When("I enter alphabets in phone number from Excel row {string}")
	public void i_enter_alphabets_in_phone_number_from_excel_row(String rowNumStr) throws Exception {
		int row = Integer.parseInt(rowNumStr);
		ExcelUtil.setExcelFile("src/test/resources/testdata/ticketbooking.xlsx", "Sheet1");
		
		
		ticketPage.setFrom(ExcelUtil.getCellData(row, 0));
		ticketPage.setTo(ExcelUtil.getCellData(row, 1));
		ticketPage.setBoarding(ExcelUtil.getCellData(row, 2));
		ticketPage.setDropping(ExcelUtil.getCellData(row, 3));
		ticketPage.setDate(ExcelUtil.getCellData(row, 4));
		ticketPage.selectTime(ExcelUtil.getCellData(row, 5));
		ticketPage.selectBusType(ExcelUtil.getCellData(row, 6));
		ticketPage.setName(ExcelUtil.getCellData(row, 7));
		ticketPage.setPhone(ExcelUtil.getCellData(row, 8));
		ticketPage.selectGender(ExcelUtil.getCellData(row, 9));
		ticketPage.selectCountry(ExcelUtil.getCellData(row, 10));
		ticketPage.setAddress(ExcelUtil.getCellData(row, 11));
		
	}
	
	//from
	@Then("Verify error message for missing From field")
	public void verify_error_message_for_missing_from_field() {
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertTrue(ticketPage.isErrorMessageForFromDisplayed(), "Form is submitted without error");
	}

	//to
	@Then("Verify error message for missing To field")
	public void verify_error_message_for_missing_to_field() {
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertTrue(ticketPage.isErrorMessageForToDisplayed(), "Form is submitted without error");
	}
	
	//phone numbervalidation
	@Then("Verify phone number validation message")
	public void verify_phone_number_validation_message() {
	    // Write code here that turns the phrase above into concrete actions
		boolean isErrorDisplayed = ticketPage.isErrorMessageForPhoneNoDisplayed();
	    Assert.assertTrue(isErrorDisplayed, "Validation error for phone number was not displayed!");
	    logger.debug("Phone number error message visible: " + isErrorDisplayed);

	}
	@And("Submit ticket booking form")
	public void submitForm() throws InterruptedException {
		
		ticketPage.submitForm();
	}

	@Then("Verify ticket booking success")
	public void verifySuccess() {
		Assert.assertTrue(ticketPage.isBookingSuccessDisplayed(), "Success message not shown.");
	}
}
