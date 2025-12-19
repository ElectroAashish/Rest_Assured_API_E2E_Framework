package Resorses;

public enum resorcesApi {
	addPlaceApi("/maps/api/place/add/json"),
	getPlaceApi("/maps/api/place/get/json"),
	updatePlaceApi("/maps/api/place/update/json"),
	deletePlaceApi("/maps/api/place/delete/json/");
	
	private String resorce;
	resorcesApi(String resorce){
		this.resorce=resorce;
	}
	public String getResorces() {
		return resorce;
	}
}
