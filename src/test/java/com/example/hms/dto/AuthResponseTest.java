package com.example.hms.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Hospital Management System
 * Module       : AuthResponse DTO Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the AuthResponse DTO.
 * Verifies that the authentication token is stored and
 * retrieved correctly.
 */

class AuthResponseTest {

    // Test that the default constructor creates an empty response
    @Test
    void shouldCreateEmptyAuthResponseUsingDefaultConstructor() {

        // Create the DTO using the no-argument constructor
        AuthResponse response = new AuthResponse();

        // A newly created response must not be null and its token must be empty
        assertNotNull(response);
        assertNull(response.getToken());
    }

    // Test that the parameterized constructor assigns the token correctly
    @Test
    void shouldCreateAuthResponseUsingParameterizedConstructor() {

        // Create the DTO with a sample JWT token
        AuthResponse response = new AuthResponse("sample.jwt.token");

        // Verify the token was assigned as expected
        assertEquals("sample.jwt.token", response.getToken());
    }

    // Test the token getter and setter
    @Test
    void shouldSetAndGetToken() {

        AuthResponse response = new AuthResponse();

        // Update the token using the setter
        response.setToken("eyJhbGciOiJIUzI1NiJ9.payload.signature");

        // The getter must return the same value that was set
        assertEquals("eyJhbGciOiJIUzI1NiJ9.payload.signature", response.getToken());
    }

    // Test that an existing token can be replaced with a new one
    @Test
    void shouldOverwriteExistingToken() {

        AuthResponse response = new AuthResponse("old.token.value");

        // Replace the old token with a new token
        response.setToken("new.token.value");

        // Verify the new token is returned
        assertEquals("new.token.value", response.getToken());
    }

    // Test that the token can be explicitly set to null
    @Test
    void shouldAllowTokenToBeCleared() {

        AuthResponse response = new AuthResponse("temporary.token");

        // Clear the token value
        response.setToken(null);

        // Verify the token was cleared
        assertNull(response.getToken());
    }
}
