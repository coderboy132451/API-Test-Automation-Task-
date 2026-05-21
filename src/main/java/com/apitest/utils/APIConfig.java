package com.apitest.utils;

/**
 * Configuration class for API endpoints and constants
 */
public class APIConfig {
    public static final String BASE_URL = "https://reqres.in";
    public static final String API_VERSION = "/api";
    
    // Endpoints
    public static final String USERS_ENDPOINT = "/users";
    public static final String USERS_LIST_ENDPOINT = "/users";

    // Collections / Records endpoint (for product collection)
    public static final String RECORDS_ENDPOINT = "/collections/products/records";
    public static final String PROJECT_ID = "23365";

    // API Key (provided by user) — used as Bearer token in Authorization header
    public static final String API_KEY = "pro_57cb9c2d9bda2745df35ad9aa3eb9a619d0113e9058ede3868ed70bd5b238463";
    
    // HTTP Status Codes
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_OK = 200;
    public static final int STATUS_NOT_FOUND = 404;
    
    // Default test data
    public static final String DEFAULT_USER_NAME = "Automation Tester";
    public static final String DEFAULT_USER_JOB = "QA Engineer";
}
