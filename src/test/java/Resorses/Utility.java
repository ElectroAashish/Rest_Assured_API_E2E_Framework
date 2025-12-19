package Resorses;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Utility {
	public static RequestSpecification rq;
	public static ResponseSpecification rep;
	public RequestSpecification requestSpecification() throws IOException {
		
		if(rq==null) {
		FileOutputStream fileOutput=new FileOutputStream("logging.txt");
		PrintStream log=new PrintStream(fileOutput);
		rq = new RequestSpecBuilder()
                .setBaseUri(getGlobalProp("BaseUrl"))
                .addQueryParam("key", "qaclick123")
                .addFilter(RequestLoggingFilter.logRequestTo(log))
                .addFilter(ResponseLoggingFilter.logResponseTo(log))
                .setContentType(ContentType.JSON)
                .build();
		}
		return rq;
	}
	public ResponseSpecification responseSpecificationBuilder() {
		rep = new ResponseSpecBuilder()
	               .expectStatusCode(200)
	               .expectContentType(ContentType.JSON)
	               .build();
		return rep;
	}
	public static String getGlobalProp(String key) throws IOException {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("D:\\JAVA_Aashish\\API_BDD_Framework\\src\\test\\java\\Resorses\\Global.properties");
		prop.load(fis);
		return prop.getProperty(key);
	}
	
	public String getJsonPath(Response response,String key) {
		String resp=response.asString();
		JsonPath js=new JsonPath(resp);
		return js.getString(key);
	}
}
