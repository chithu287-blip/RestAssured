package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class ApiTest1 {

	@Test
	public void test_1() {
		Response response = get("https://dogapi.dog/api/v2/breeds");//https://reqres.in/api/test-suite/collections/users/records");
		System.out.println(response.getStatusCode());
		System.out.println(response.getTime());
		System.out.println(response.getBody().asString());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test
	public void test_2() {
		given().
			get("https://dogapi.dog/api/v2/breeds").
		then().
			statusCode(200).
			body("data[0].attributes.male_weight.max",equalTo(5))
			.log().all();
	}
}
