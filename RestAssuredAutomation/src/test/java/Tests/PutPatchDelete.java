package Tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import io.restassured.http.ContentType;

public class PutPatchDelete {

	@Test
	public void testPutRequest() {
		
		JSONObject data = new JSONObject();
	        data.put("year",2019);
	        data.put("price",2049.99);
	        data.put("CPU model", "Intel Core i9");
	        data.put("Hard disk size", "1 TB");
	        data.put("color", "silver");
	
	    JSONObject payload = new JSONObject();
	        payload.put("name", "Apple MacBook Pro 1999");
	        payload.put("data", data);
	        System.out.println(payload);
	    String id = 
		given().
			baseUri("https://api.restful-api.dev").
			header("Content-Type","application/json").
			contentType(ContentType.JSON).accept(ContentType.JSON).
			body(payload.toString()).
		when().
			post("/objects").
		then().
			statusCode(200).log().all().
			extract().path("id");
			System.out.println(id);
			
			JSONObject data1 = new JSONObject();
	        data1.put("year",2019);
	        data1.put("price",2059.99);
	        data1.put("CPU model", "Intel Core i9");
	        data1.put("Hard disk size", "1 TB");
	        data1.put("color", "silver");
	
	    JSONObject payload1 = new JSONObject();
	        payload1.put("name", "Apple MacBook Pro 1999");
	        payload1.put("data", data1);
	        System.out.println(payload1);	   
		given().
			baseUri("https://api.restful-api.dev").
			header("Content-Type","application/json").
			contentType(ContentType.JSON).accept(ContentType.JSON).
			body(payload1.toString()).
		when().
			put("/objects/" + id).
		then().
			statusCode(200).log().all();
		
		}
}
