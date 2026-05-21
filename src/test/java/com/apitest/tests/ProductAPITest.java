package com.apitest.tests;

import com.apitest.utils.APIClient;
import com.apitest.utils.APIConfig;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.testng.Assert.*;

public class ProductAPITest {

    private APIClient apiClient;
    private String createdRecordId;

    @BeforeClass
    public void setup() {
        apiClient = new APIClient();
    }

    @Test(priority = 1, description = "Create a product record in the products collection")
    public void testCreateProductRecord() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", "newcheck");
        data.put("price", 9.99);
        data.put("category", "Electronics");
        data.put("in_stock", true);

        Map<String, Object> body = new HashMap<>();
        body.put("data", data);

        Response response = apiClient.createRecord(body);

        System.out.println("Create Response status: " + response.getStatusCode());
        System.out.println("Create Response body: " + response.getBody().asString());

        // Accept 200 or 201 as successful create
        int status = response.getStatusCode();
        assertTrue(status == 200 || status == 201, "Expected 200 or 201 for create, got " + status);

        // Try to extract id from response: check common locations
        String id = null;
        try {
            id = response.jsonPath().getString("data.id");
        } catch (Exception ignored) {}
        if (id == null) {
            try {
                id = response.jsonPath().getString("id");
            } catch (Exception ignored) {}
        }

        assertNotNull(id, "Created record id should not be null");
        createdRecordId = id;
        System.out.println("✓ Created record id: " + createdRecordId);
    }

    @Test(priority = 2, dependsOnMethods = "testCreateProductRecord", description = "Get the created product record by id")
    public void testGetProductRecord() {
        assertNotNull(createdRecordId, "createdRecordId must be set by create test");

        Response response = apiClient.getRecordById(createdRecordId);
        System.out.println("Get Response status: " + response.getStatusCode());
        System.out.println("Get Response body: " + response.getBody().asString());

        assertEquals(response.getStatusCode(), APIConfig.STATUS_OK, "Expected 200 for GET record");

        // Validate returned data contains expected fields
        String name = response.jsonPath().getString("data.data.name");
        Float price = null;
        try { price = response.jsonPath().getFloat("data.data.price"); } catch (Exception ignored) {}
        String category = response.jsonPath().getString("data.data.category");
        Object inStockObj = response.jsonPath().get("data.data.in_stock");
        Boolean inStock = null;
        if (inStockObj instanceof Boolean) {
            inStock = (Boolean) inStockObj;
        } else if (inStockObj != null) {
            inStock = Boolean.valueOf(String.valueOf(inStockObj));
        }

        assertEquals(name, "newcheck", "Name should match");
        assertNotNull(price, "Price should be present");
        assertEquals(category, "Electronics", "Category should match");
        assertTrue(Boolean.TRUE.equals(inStock), "in_stock should be true");

        System.out.println("✓ GET validations passed");
    }

    @Test(priority = 3, dependsOnMethods = "testGetProductRecord", description = "Update the created product record via PUT")
    public void testUpdateProductRecord() {
        assertNotNull(createdRecordId, "createdRecordId must be set by create test");

        Map<String, Object> data = new HashMap<>();
        data.put("name", "newcheck");
        data.put("price", 9.99);
        data.put("category", "Electronics");
        data.put("in_stock", true);

        Map<String, Object> body = new HashMap<>();
        body.put("data", data);

        Response response = apiClient.updateRecord(createdRecordId, body);

        System.out.println("Update Response status: " + response.getStatusCode());
        System.out.println("Update Response body: " + response.getBody().asString());

        int status = response.getStatusCode();
        assertTrue(status == 200 || status == 204 || status == 201, "Expected successful status for update, got " + status);

        // If body returned, validate it
        String name = null;
        try { name = response.jsonPath().getString("data.name"); } catch (Exception ignored) {}
        if (name != null) {
            assertEquals(name, "newcheck", "Updated name should match");
        }

        System.out.println("✓ Update step completed");
    }
}
