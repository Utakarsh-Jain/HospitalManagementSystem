package com.example.hms.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for AuthRequest DTO covering constructors, getters/setters, and validation rules
class AuthRequestTest {

    private static Validator validator;

    // Initialize Jakarta Bean Validator once before running all test cases
    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    // Tests creating AuthRequest using the parameterized constructor
    @Test
    void shouldCreateAuthRequestWithParameterizedConstructor() {
        AuthRequest request = new AuthRequest("Utakarsh Jain", "utakarsh@example.com", "Secret@123");

        assertEquals("Utakarsh Jain", request.getName());
        assertEquals("utakarsh@example.com", request.getEmail());
        assertEquals("Secret@123", request.getPassword());
    }

    // Tests creating AuthRequest with default constructor and setting fields via setters
    @Test
    void shouldSetAndGetFieldsUsingNoArgsConstructor() {
        AuthRequest request = new AuthRequest();
        request.setName("Admin User");
        request.setEmail("admin@example.com");
        request.setPassword("Admin@123");

        assertEquals("Admin User", request.getName());
        assertEquals("admin@example.com", request.getEmail());
        assertEquals("Admin@123", request.getPassword());
    }

    // Tests that a completely valid AuthRequest passes validation with no violations
    @Test
    void shouldPassValidationForValidAuthRequest() {
        AuthRequest request = new AuthRequest("Rahul Kumar", "rahul@example.com", "Pass@123");

        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    // Tests that validation passes when optional name field is null (e.g., during login)
    @Test
    void shouldPassValidationWhenNameIsNull() {
        AuthRequest request = new AuthRequest(null, "login@example.com", "Login@123");

        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    // Tests that a blank email triggers the @NotBlank validation constraint
    @Test
    void shouldFailValidationWhenEmailIsBlank() {
        AuthRequest request = new AuthRequest("Test User", "   ", "Pass@123");

        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Email is required")));
    }

    // Tests that an improperly formatted email triggers the @Email validation constraint
    @Test
    void shouldFailValidationWhenEmailIsInvalid() {
        AuthRequest request = new AuthRequest("Test User", "invalid-email-format", "Pass@123");

        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertEquals(1, violations.size());
        assertEquals("Enter a valid email address", violations.iterator().next().getMessage());
    }

    // Tests that a blank or null password triggers the @NotBlank validation constraint
    @Test
    void shouldFailValidationWhenPasswordIsBlank() {
        AuthRequest request = new AuthRequest("Test User", "user@example.com", "");

        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertEquals(1, violations.size());
        assertEquals("Password is required", violations.iterator().next().getMessage());
    }
}
