Feature: Google Map API's
@addPlaceApi
Scenario Outline: Validated addPlaceApi google map API with successfull reposne

      Given user gives addplacePayload with "<name>" , "<address>" , "<language>"
      When user hits "addPlaceApi" with "POST" http request method
      Then user verify success response with status code "200"
      And user verify "status" value in response body is "OK"
      And user verify "scope" value in response body is "APP"
      And user verify place_id created to "<name>" using "getPlaceApi"
      
 Examples:
 	| name | address | language |
 	| Yadav | Dhanera, Deri | Hindi |
 	| Aashish | Dhanera | English |
@deletePlaceApi	
Scenario: User verify deletePlaceApi google map API with successfull reposne

      Given user gives deletePlacePayload
      When user hits "deletePlaceApi" with "DELETE" http request method
      Then user verify success response with status code "200"
      And user verify "status" value in response body is "OK"
 	
 


       