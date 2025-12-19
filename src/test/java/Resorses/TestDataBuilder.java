package Resorses;

import java.util.ArrayList;
import java.util.List;

import POJO.GoogleApiAddPlace;
import POJO.LocationGoogleApiAddPlace;

public class TestDataBuilder {
	public GoogleApiAddPlace addPlacePayload(String name, String address, String language) {
		GoogleApiAddPlace google = new GoogleApiAddPlace();

        // FIX: Properly instantiate location object
        LocationGoogleApiAddPlace location = new LocationGoogleApiAddPlace();
        location.setLat(-38.383494);
        location.setLng(33.427362);

        google.setLocation(location);
        google.setAccuracy(50);
        google.setName(name);
        google.setPhone_number("(+91) 983 893 3937");
        google.setAddress(address);

        List<String> types = new ArrayList<>();
        types.add("shoe park");
        types.add("shop");
        google.setTypes(types);

        google.setWebsite("http://google.com");
        google.setLanguage(language);
        
        return google;
	}
	public String deletePlacePayload(String place_id) {
		return "{\"place_id\":\""+place_id+"\"}";
	}
}
