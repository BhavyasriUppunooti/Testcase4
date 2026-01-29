package com.example.UpdateEmployees;
	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	import org.testng.annotations.Test;

	public class UpdateEmployees {

	    @Test
	    public void TC_EMP_PUT_01_UpdateExistingEmployee() {

	        // Base URI
	        baseURI = "http://localhost:8080";

	        // Request body
	        String requestBody = "{\n" +
	                "  \"id\": 1,\n" +
	                "  \"name\": \"Ravi Kumar\",\n" +
	                "  \"salary\": 28000\n" +
	                "}";

	        // PUT request
	        given()
	            .header("Content-Type", "application/json")
	            .body(requestBody)
	        .when()
	            .put("/employees/1")
	        .then()
	            .statusCode(200)
	            .body("name", equalTo("Ravi Kumar"))
	            .body("salary", equalTo(28000));

	        System.out.println("Employee updated successfully");
	    }
	}