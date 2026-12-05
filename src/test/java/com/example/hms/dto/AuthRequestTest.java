package com.example.hms.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Hospital Management System
 * Module       : AuthRequest DTO Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the AuthRequest DTO.
 * Verifies constructors, getters and setters used while
 * receiving registration and login requests.
 */

class AuthRequestTest {

    // Test that the default constructor creates an empty object
    @Test
    void shouldCreateEmptyAuthRequestUsingDefaultConstructor() {

        // Create the DTO using the no-argument constructor
        AuthRequest request = new AuthRequest();

        // A newly created request must not be null and all fields must be empty
        assertNotNull(request);
        assertNull(request.getName());
        assertNull(request.getEmail());
        assertNull(request.getPassword());
    }

    // Test that the parameterized constructor assigns all fields correctly
    @Test
    void shouldCreateAuthRequestUsingParameterizedConstructor() {

        // Create the DTO with sample registration data
        AuthRequest request = new AuthRequest(
                "Utakarsh Jain",
                "utakarsh@example.com",
                "secret123"
        );

        // Verify every field was assigned as expected
        assertEquals("Utakarsh Jain", request.getName());
        assertEquals("utakarsh@example.com", request.getEmail());
        assertEquals("secret123", request.getPassword());
    }

    // Test the name getter and setter
    @Test
    void shouldSetAndGetName() {

        AuthRequest request = new AuthRequest();

        // Update the name using the setter
        request.setName("New User");

        // The getter must return the same value that was set
        assertEquals("New User", request.getName());
    }

    // Test the email getter and setter
    @Test
    void shouldSetAndGetEmail() {

        AuthRequest request = new AuthRequest();

        // Update the email using the setter
        request.setEmail("new.user@example.com");

        // The getter must return the same value that was set
        assertEquals("new.user@example.com", request.getEmail());
    }

    // Test the password getter and setter
    @Test
    void shouldSetAndGetPassword() {

        AuthRequest request = new AuthRequest();

        // Update the password using the setter
        request.setPassword("newPassword");

        // The getter must return the same value that was set
        assertEquals("newPassword", request.getPassword());
    }

    // Test that existing field values can be overwritten
    @Test
    void shouldOverwriteExistingFieldValues() {

        AuthRequest request = new AuthRequest(
                "Old Name",
                "old@example.com",
                "oldPassword"
        );

        // Overwrite all the values with new data
        request.setName("Updated Name");
        request.setEmail("updated@example.com");
        request.setPassword("updatedPassword");

        // Verify that the updated values are returned
        assertEquals("Updated Name", request.getName());
        assertEquals("updated@example.com", request.getEmail());
        assertEquals("updatedPassword", request.getPassword());
    }
}
