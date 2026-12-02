package com.example.hms.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for AuthResponse DTO covering constructors, getters, setters, and token handling
class AuthResponseTest {

    // Tests that the default constructor initializes token as null
    @Test
    void shouldCreateAuthResponseWithNoArgsConstructor() {
        AuthResponse response = new AuthResponse();

        assertNull(response.getToken());
    }

    // Tests creating AuthResponse using the parameterized constructor
    @Test
    void shouldCreateAuthResponseWithParameterizedConstructor() {
        AuthResponse response = new AuthResponse("sample-jwt-token");

        assertEquals("sample-jwt-token", response.getToken());
    }

    // Tests setting and retrieving the token using setter and getter
    @Test
    void shouldSetAndGetToken() {
        AuthResponse response = new AuthResponse();
        response.setToken("new-jwt-token");

        assertEquals("new-jwt-token", response.getToken());
    }

    // Tests updating an already assigned token value
    @Test
    void shouldUpdateExistingToken() {
        AuthResponse response = new AuthResponse("initial-token");
        response.setToken("refreshed-token");

        assertEquals("refreshed-token", response.getToken());
    }

    // Tests clearing the token by setting it to null
    @Test
    void shouldAllowSettingTokenToNull() {
        AuthResponse response = new AuthResponse("active-token");
        response.setToken(null);

        assertNull(response.getToken());
    }

    // Tests storing an empty string as the token value
    @Test
    void shouldAcceptEmptyTokenString() {
        AuthResponse response = new AuthResponse("");

        assertEquals("", response.getToken());
        assertTrue(response.getToken().isEmpty());
    }

    // Tests storing a realistic three-part JWT token string without modification
    @Test
    void shouldStoreRealisticJwtFormatToken() {
        String jwt = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ1c2VyQGV4YW1wbGUuY29tIn0.signature123";
        AuthResponse response = new AuthResponse(jwt);

        assertEquals(jwt, response.getToken());
        assertEquals(3, response.getToken().split("\\.").length);
    }
}
