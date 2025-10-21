package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	
	@Before("@DeletePlace")
	public void beforeScenario() throws IOException
	{
		// execute this code only when place_id is null
		// write a code that will give you place_id
		
		stepDefinition sd=new stepDefinition();
		
		if(stepDefinition.place_id==null)
		{
		sd.add_place_payload_with("Naidu", "Telugu", "US");
		sd.user_calls_with_http_request("AddPlaceAPI", "POST");
		sd.verify_place_id_created_maps_to_using("Naidu", "getPlaceAPI");
	}

}
}
