package com.ApiEndPoints;

// Pet swagger user module
// Here we are going to store only URL

// Create User:  https://petstore.swagger.io/v2/user
// Get User:     https://petstore.swagger.io/v2/user/{username}
// Update User:  https://petstore.swagger.io/v2/user/{username}
// Delete User:  https://petstore.swagger.io/v2/user/{username}

public class Routes {	
	public static String baseUrl= "https://petstore.swagger.io/v2"; // Common Part
	
	public static String postCall= baseUrl+"/user/";
	public static String getCall= baseUrl+"/user/{username}";
	public static String putCall= baseUrl+"/user/{username}";
	public static String deleteCall= baseUrl+"/user/{username}";
}
