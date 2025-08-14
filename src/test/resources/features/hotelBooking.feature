@HotelBooking
Feature: Hotel Booking Functionality

  Scenario Outline: Verify First Name field is mandatory
    Given Open Hotel Booking form
    When I fill all required fields from Excel row "<rowNumber>" except First Name
    And Submit hotel booking form
    Then error message should be displayed for first name

    Examples:
      | rowNumber |
      | 1         |
      

  Scenario Outline: Check-in and Check-out fields accept only valid dates
    Given Open Hotel Booking form
    When I fill all fields from Excel row "<rowNumber>" and fill check-in and check-out with invalid dates
    And Submit hotel booking form
    Then error message should be displayed for invalid dates

    Examples:
      | rowNumber |
      | 2         |

  Scenario Outline: Verify successful hotel booking
    Given Open Hotel Booking form
    When I fill all fields from Excel row "<rowNumber>"
    And Submit hotel booking form
    Then I should see the hotel booking success message

    Examples:
      | rowNumber |
      | 3         |


  Scenario Outline: Verify phone number field accepts only digits
    Given Open Hotel Booking form
    When I fill all fields from Excel row "<rowNumber>" I enter alphabets in the phone number field from Excel row 
    And Submit hotel booking form
    Then error message should be displayed for invalid phone number

    Examples:
      | rowNumber |
      | 4         |
      

