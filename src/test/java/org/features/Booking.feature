Feature: Booking API

  @createAndGetBooking
  Scenario: Create and retrieve booking for a user
    Given the user has valid booking details
    When the user creates a booking
    Then the user verifies response status code should be 200
    And the response should contain a booking Id
    When the user retrieves booking details using the booking Id
    Then the user verifies response status code should be 200
    And the response should contain booking details

  @getAllBookings
  Scenario: Retrieve all bookings
    When ths user retrieves all the bookings
    Then the user verifies response status code should be 200
    And the response should contains list of booking Ids

  @updateBookings
  Scenario: create and update booking details for specific user
    Given the user has valid booking details
    When the user creates a booking
    Then the user verifies response status code should be 200
    And the response should contain a booking Id
    When the user has valid booking Id and user details to update
    When the user updates booking details for given booking ID
    Then the user verifies response status code should be 200
    And the response should reflect the updated booking details

  @partialUpdateBooking
  Scenario: create and partially update booking details
    Given the user has valid booking details
    When the user creates a booking
    Then the user verifies response status code should be 200
    And the response should contain a booking Id
    Given the user has partial booking details to update
    When the user partially updates booking details for given booking ID
    Then the user verifies response status code should be 200
    And the response should reflect partially updated booking details

  @DeleteBooking
  Scenario: Create and delete for a user
    Given the user has valid booking details
    When the user creates a booking
    Then the user verifies response status code should be 200
    And the response should contain a booking Id
    When the user has valid booking Id to delete
    When the user deletes booking for given booking ID
    Then the user verifies response status code should be 201
    When the user retrieves booking details using the booking Id
    And the user verifies response status code should be 404