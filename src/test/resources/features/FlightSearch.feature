Feature: Flight Search functionality

  Scenario:   Search for one-way flight and verify the fare
    Given the user is on the MMT homepage
    When the user dismisses the initial login modal
    And the user enters the departure city
    And the user enters the arrival city
    And the user selects the departure date
    And the user clicks on search
    Then the user should be navigated to the flight fare page
    And the user adds the Non Stop filter
    Then the flight fare should be visible for the first result
