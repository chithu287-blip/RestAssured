package Tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class ValidateJsonSchema {
	@Test
	public void JsonSchemaValidation() {
	
		baseURI = "https://api.restful-api.dev";
		given()
			.get("/objects").
		then().
			statusCode(200).log().all().
			//body("x[5].name",equalTo("Apple AirPods")).
			body("name", hasItems("Apple AirPods","Apple MacBook Pro 16")).
			assertThat().body(matchesJsonSchemaInClasspath("Schema.json")); 	
	}
}
