package com.ApiEndPoints;

import com.ApiPayloads.user;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class userEndPoints {
	
	public static Response createUser(user payload) {
		Response response=
				given()
					.accept(ContentType.JSON)
					.contentType(ContentType.JSON)					
					.body(payload)			
				.when()
					.post(Routes.postCall);
		return response;		
	}
	
	public static Response getUser(String userName) {
		Response response=
				given()
					.accept(ContentType.JSON)
					.contentType(ContentType.JSON)
					.pathParam("username", userName)
				.when()
					.get(Routes.getCall);
			return response;		
	}
	
	public static Response updateUser(String userName,user payload) {
		Response response=
				given()
					.accept(ContentType.JSON)
					.contentType(ContentType.JSON)
					.pathParam("username", userName)
					.body(payload)			
				.when()
					.put(Routes.putCall);
		return response;		
	}
	
	public static Response deleteUser(String userName) {
		Response response=
				given()
					.accept(ContentType.JSON)	
					.pathParam("username", userName)
				.when()
					.delete(Routes.deleteCall);
		return response;		
	}

}
