package com.apitest.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * User model class for request/response mapping
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String name;
    private String job;
    private Integer id;
    private String createdAt;
    private String updatedAt;
}
