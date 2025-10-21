package resources;

import java.util.ArrayList;
import java.util.List;

import pojoclasses.AddPlace;

public class TestDataBuild {

	public AddPlace addPlacePayload(String name, String language, String address)
	{
		pojoclasses.AddPlace p = new pojoclasses.AddPlace();
		p.setAccuracy(50);
		p.setAddress(address);
		p.setLanguage(language);
		p.setName(name);
		p.setPhone_number("(+91) 983 893 3937");
		p.setWebsite("http://google.com");
		
		List<String> mylist=new ArrayList<>();
		mylist.add("shoe park");
		mylist.add("shop");
		p.setTypes(mylist);
		
		pojoclasses.Location loc=new pojoclasses.Location();
		loc.setLat(-38.383494);
		loc.setLng(33.427362);
		p.setLocation(loc);
		
		return p;
	}
	
	public String deletePlacePayload(String placeId)
	{
		return "{\r\n    \"place_id\":\""+placeId+"\"\r\n}";
	}
}
