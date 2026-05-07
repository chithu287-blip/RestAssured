package Tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import java.util.Map;

public class GetAndPost {

	@Test
	public void testGet() {
		baseURI = "https://api.restful-api.dev";
		given()
			.get("/objects").
		then().
			statusCode(200).log().all().
			//body("x[5].name",equalTo("Apple AirPods")).
			body("name", hasItems("Apple AirPods","Apple MacBook Pro 16"));
	}
	
	@Test
	public void testPost() {
		//Map<String,Object> map = new HashMap<String,Object>();
	//	map.put("name","Apple MacBook Pro 18" );
	//	JSONObject request = new JSONObject(map);	
		JSONObject data = new JSONObject();
        data.put("year",2019);
        data.put("price",2049.99);
        data.put("CPU model", "Intel Core i9");
        data.put("Hard disk size", "1 TB");
        data.put("color", "silver");

        JSONObject payload = new JSONObject();
        payload.put("name", "Apple MacBook Pro 17");
        payload.put("data", data);
        System.out.println(payload);
		
		baseURI = "https://api.restful-api.dev";
		given().
			//header or explicitly mention content type
			header("Content-Type","application/json").
			contentType(ContentType.JSON).accept(ContentType.JSON).
			body(payload.toJSONString()).
		when().
			post("/objects").
		then().
			statusCode(200).log().all();
	}
}
