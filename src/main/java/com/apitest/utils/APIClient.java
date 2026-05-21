package com.apitest.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * API Client wrapper class for making HTTP requests
 */
public class APIClient {
    
    public APIClient() {
        RestAssured.baseURI = APIConfig.BASE_URL;
    }
    
    /**
     * Get common request specification with default headers
     */
    public RequestSpecification getRequestSpec() {
        return given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
    }

    /**
     * Create a record in the products collection for the configured project
     */
    public Response createRecord(Object data) {
        return getRequestSpec()
                .header("Authorization", "Bearer " + APIConfig.API_KEY)
                .body(data)
                .post(APIConfig.API_VERSION + APIConfig.RECORDS_ENDPOINT + "?project_id=" + APIConfig.PROJECT_ID);
    }

    /**
     * Get a record by UUID
     */
    public Response getRecordById(String id) {
        return getRequestSpec()
                .header("Authorization", "Bearer " + APIConfig.API_KEY)
                .get(APIConfig.API_VERSION + APIConfig.RECORDS_ENDPOINT + "/" + id + "?project_id=" + APIConfig.PROJECT_ID);
    }

    /**
     * Update a record by UUID via PUT
     */
    public Response updateRecord(String id, Object data) {
        return getRequestSpec()
                .header("Authorization", "Bearer " + APIConfig.API_KEY)
                .body(data)
                .put(APIConfig.API_VERSION + APIConfig.RECORDS_ENDPOINT + "/" + id + "?project_id=" + APIConfig.PROJECT_ID);
    }
    
    /**
     * Create a user via POST request
     */
    public Response createUser(String name, String job) {
        String payload = String.format("{\"name\": \"%s\", \"job\": \"%s\"}", name, job);
        
        return getRequestSpec()
                .body(payload)
                .post(APIConfig.API_VERSION + APIConfig.USERS_ENDPOINT);
    }
    
    /**
     * Get user details by ID
     */
    public Response getUserById(int userId) {
        return getRequestSpec()
                .get(APIConfig.API_VERSION + APIConfig.USERS_ENDPOINT + "/" + userId);
    }
    
    /**
     * Update user details via PUT request
     */
    public Response updateUser(int userId, String name, String job) {
        String payload = String.format("{\"name\": \"%s\", \"job\": \"%s\"}", name, job);
        
        return getRequestSpec()
                .body(payload)
                .put(APIConfig.API_VERSION + APIConfig.USERS_ENDPOINT + "/" + userId);
    }
    
    /**
     * Delete user by ID
     */
    public Response deleteUser(int userId) {
        return getRequestSpec()
                .delete(APIConfig.API_VERSION + APIConfig.USERS_ENDPOINT + "/" + userId);
    }
}
