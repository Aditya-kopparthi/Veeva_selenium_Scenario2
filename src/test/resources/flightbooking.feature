Feature: Flight Booking

  Scenario: User searches and books cheapest flight

    Given User is on Travel Booking Hub page
    When User enters From city as "Mumbai"
    And User enters To city as "Delhi"
    And User selects Departure date as "02/28/2026"
    And User selects Travelers as "1 Traveler"
    And User clicks on Search Flights
    Then Flight results should be displayed
    When User selects the cheapest flight
    Then Booking should be successful
    And Payment
    And alert