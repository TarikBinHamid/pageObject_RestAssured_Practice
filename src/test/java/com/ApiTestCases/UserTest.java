package com.ApiTestCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.ApiEndPoints.userEndPoints;
import com.ApiPayloads.user;
import com.github.javafaker.Faker;

import io.restassured.response.Response;

public class UserTest {
	
	Faker faker;
	user userPayload;
	
	@BeforeClass
	public void generateTestdata() {
		
		faker = new Faker();         // Providing memory
		userPayload = new user();    // Providing memory
		  
		userPayload.setId(faker.idNumber().hashCode());      // Generate Fake ID
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());		
	}
	
	@Test(priority=1)
	public void testCreateUser() {
		Response response = userEndPoints.createUser(userPayload);
		response.then().log().all();
		
		// Validation using assertion		
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("This is our create user method");		
	}
	@Test(priority=2)
	public void testGetUser() {
		Response response = userEndPoints.getUser(this.userPayload.getUsername());
		response.then().log().all();
		
		// Validation using assertion		
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("This is our  Get User method");		
	}
	@Test(priority=3)
	public void testupdateUser() {
		userPayload.setFirstName(faker.name().firstName());
		Response response = userEndPoints.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all();
		
		// Validation using assertion		
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("This is our  Update User method");		
	}
	@Test(priority=4)
	public void testDeleteUser() {
		Response response = userEndPoints.deleteUser(this.userPayload.getUsername());
		response.then().log().all();
		
		// Validation using assertion		
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("This is our Delete User method");		
	}
	

	

}
