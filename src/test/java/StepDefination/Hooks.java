package StepDefination;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	@Before
	public void beforeScenario() throws IOException {
		StepDefination StepDefinationObj=new StepDefination();
		if(StepDefination.place_id==null) {
			StepDefinationObj.user_gives_payload_with("Hook1", "Hook2", "Hook3");
			StepDefinationObj.user_hits_with_http_request("addPlaceApi", "POST");
			StepDefinationObj.user_verify_place_id_created_to_using("Hook1", "getPlaceApi");
		}
	}
}
