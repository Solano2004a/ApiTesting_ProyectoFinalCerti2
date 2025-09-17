Feature: Booking endpoint

  Background: Booking endpoints should allow to get, put, post and delete


    Scenario: /booking should return all the booking ids
      Given I perform a GET call to the booking endpoint
      Then I verify that the status code is 200
      And I verify that the following fields are present in the root
        | status | data |
      And I verify that the following field is present inside "data[0]"
        | bookingid |


  Scenario: /employee/{id} should return an specific employee
        Given I perform a GET call to the booking endpoint with id "1"
        Then I verify that the status code is 200
        And I verify that the following fields are present in the root
          | status | data |
    And I verify that the following fields are present inside "data"
      | firstname | lastname | totalprice | depositpaid | bookingdates | additionalneeds |
#    And I verify that the field "data.employee_name" contains "Tiger Nixon"

        @run
      Scenario Outline: /create should create a new booking
        Given I perform a POST call to the create endpoint with the following data
          | <name> | <lastname> | <totalprice> | <depositpaid> | <checkin> | <checkout> | <additionalneeds> |
          Then I verify that the status code is 200
        And I verify that the field "data.firstname" contains "<name>"
        And I verify that the field "data.lastname" contains "<lastname>"
        And I verify that the field "data.totalprice" contains "<totalprice>"
          And I verify that the field "data.depositpaid" contains "<depositpaid>"
          And I verify that the field "data.checkin" contains "<checkin>"
          And I verify that the field "data.checkout" contains "<checkout>"
          And I verify that the field "data.additionalneeds" contains "<additionalneeds>"

          And I verify that the field "message" contains "Successfully! Record has been added."
          Examples:
            | name  | lastname | totalprice | depositpaid | checkin    | checkout   | additionalneeds |
            | Jorge | Lucas    | 3000       | true        | 2018-01-01 | 2019-01-01 | pineapples      |
            | Luis  | Sandoval | 4000       | true        | 2020-10-16 | 2023-05-14 | noNeeds         |



