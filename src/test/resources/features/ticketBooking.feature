@TicketBooking
Feature: Ticket Booking Functionality

  Scenario Outline: From field is mandatory
    Given Open Ticket Booking form
    When I fill all required fields from Excel row "<rowNumber>" except From field
    And Submit ticket booking form
    Then Verify error message for missing From field

    Examples:
      | rowNumber |
      | 1         |
    

  Scenario Outline: To field is mandatory
    Given Open Ticket Booking form
    When I fill all required fields from Excel row "<rowNumber>" except To field
    And Submit ticket booking form
    Then Verify error message for missing To field

    Examples:
      | rowNumber |
      | 2         |
      

  Scenario Outline: Verify ticket booking with all valid details
    Given Open Ticket Booking form
    When I fill all fields from Excel row "<rowNumber>" to ticket form
    And Submit ticket booking form
    Then Verify ticket booking success

    Examples:
      | rowNumber |
      | 3         |
      

  Scenario Outline: Phone number accepts only digits
    Given Open Ticket Booking form
    When I enter alphabets in phone number from Excel row "<rowNumber>"
    And Submit ticket booking form
    Then Verify phone number validation message

    Examples:
      | rowNumber |
      | 4         |
     
