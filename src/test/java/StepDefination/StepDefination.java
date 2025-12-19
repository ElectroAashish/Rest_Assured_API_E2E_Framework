package StepDefination;

import static io.restassured.RestAssured.*;
import Resorses.TestDataBuilder;
import Resorses.Utility;
import Resorses.resorcesApi;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import static org.junit.Assert.assertEquals;

import java.io.IOException;

import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class StepDefination extends Utility{

	RequestSpecification rq;
    ResponseSpecification rep;
    Response response1;
    Response response;
    public static String place_id;
    TestDataBuilder testData=new TestDataBuilder();
    @Given("user gives addplacePayload with {string} , {string} , {string}")
    public void user_gives_payload_with(String name, String address, String language) throws IOException {

        rq = given().log().all().spec(requestSpecification()).body(testData.addPlacePayload(name,address,language));

    }

    @When("user hits {string} with {string} http request method")
    public void user_hits_with_http_request(String resorce, String httpMethod) {
    	
    	resorcesApi APIresorces=resorcesApi.valueOf(resorce);
    	//APIresorces.getResorces();
    	if(httpMethod.equalsIgnoreCase("POST")) {
    		response1 = rq.when()
                    .post(APIresorces.getResorces());
    	}
    	else if(httpMethod.equalsIgnoreCase("GET")) {
    		response1 = rq.when()
                    .get(APIresorces.getResorces());
    	}
    	else if(httpMethod.equalsIgnoreCase("PUT")) {
    		response1 = rq.when()
                    .put(APIresorces.getResorces());		
    	}
    	else if(httpMethod.equalsIgnoreCase("DELETE")) {
    		response1 = rq.when()
                    .delete(APIresorces.getResorces());
    	}
        //response = rq.when().post(APIresorces.getResorces())
    	response = response1.then().log().all()
                .spec(responseSpecificationBuilder())
                .extract()
                .response();
    }

    @Then("user verify success response with status code {string}")
    public void user_verify_success_response_with_status_code(String statusCode) {

        assertEquals(String.valueOf(response.getStatusCode()), statusCode);
    }

    @Then("user verify {string} value in response body is {string}")
    public void user_verify_value_in_response_body_is(String keyValue, String expectedValue) {

        //JsonPath js = new JsonPath(response.asString());
        //assertEquals(js.getString(key), expectedValue);
    	assertEquals(getJsonPath(response,keyValue), expectedValue);
    }
    @Then("user verify place_id created to {string} using {string}")
    public void user_verify_place_id_created_to_using(String expectedName, String getPlaceApi) throws IOException {
    	place_id=getJsonPath(response,"place_id");
    	
    	rq = given().log().all().spec(requestSpecification()).queryParam("place_id", place_id);
    	user_hits_with_http_request(getPlaceApi,"GET");
    	String actualName=getJsonPath(response,"name");
    	assertEquals(actualName,expectedName);
    }
    @Given("user gives deletePlacePayload")
    public void user_gives_delete_place_payload() throws IOException {
    	rq = given().log().all().spec(requestSpecification()).body(testData.deletePlacePayload(place_id));

        //Response spec
        //rep = new ResponseSpecBuilder()
                //.expectStatusCode(200)
               // .expectContentType(ContentType.JSON)
               //.build();
    }
}
