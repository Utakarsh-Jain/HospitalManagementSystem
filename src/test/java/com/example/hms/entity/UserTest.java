package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Hospital Management System
 * Module       : User Entity Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the User entity.
 * Verifies the builder, constructors, getters and setters
 * available through Lombok.
 */

class UserTest {

    // Test that the builder creates a User with all fields populated
    @Test
    void shouldCreateUserUsingBuilder() {

        // Build a sample user using the Lombok builder
        User user = User.builder()
                .id(1L)
                .name("Admin User")
                .email("admin@example.com")
                .password("encodedPassword")
                .role(Role.ADMIN)
                .build();

        // Verify every field was assigned as expected
        assertEquals(1L, user.getId());
        assertEquals("Admin User", user.getName());
        assertEquals("admin@example.com", user.getEmail());
        assertEquals("encodedPassword", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    // Test that the all-arguments constructor assigns all fields correctly
    @Test
    void shouldCreateUserUsingAllArgsConstructor() {

        // Create the entity using the generated all-arguments constructor
        User user = new User(
                2L,
                "Test User",
                "test@example.com",
                "encodedPassword123",
                Role.USER
        );

        // Verify every field was assigned as expected
        assertEquals(2L, user.getId());
        assertEquals("Test User", user.getName());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("encodedPassword123", user.getPassword());
        assertEquals(Role.USER, user.getRole());
    }

    // Test that the no-arguments constructor creates an empty entity
    @Test
    void shouldCreateEmptyUserUsingNoArgsConstructor() {

        // Create the entity without any values
        User user = new User();

        // A newly created entity must not be null and its fields must be empty
        assertNotNull(user);
        assertNull(user.getId());
        assertNull(user.getName());
        assertNull(user.getEmail());
        assertNull(user.getPassword());
        assertNull(user.getRole());
    }

    // Test updating the user's personal details using setters
    @Test
    void shouldUpdatePersonalDetailsUsingSetters() {

        User user = new User();

        // Update the name and email
        user.setName("Updated User");
        user.setEmail("updated@example.com");

        // Verify that the updated values are returned
        assertEquals("Updated User", user.getName());
        assertEquals("updated@example.com", user.getEmail());
    }

    // Test updating the password and role using setters
    @Test
    void shouldUpdatePasswordAndRoleUsingSetters() {

        User user = new User();

        // Update the identifier, password and role
        user.setId(10L);
        user.setPassword("newEncodedPassword");
        user.setRole(Role.ADMIN);

        // Verify that the updated values are returned
        assertEquals(10L, user.getId());
        assertEquals("newEncodedPassword", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    // Test that existing field values can be overwritten
    @Test
    void shouldOverwriteExistingFieldValues() {

        User user = User.builder()
                .name("Old Name")
                .email("old@example.com")
                .password("oldPassword")
                .role(Role.USER)
                .build();

        // Overwrite the previous values
        user.setName("New Name");
        user.setEmail("new@example.com");
        user.setPassword("newPassword");
        user.setRole(Role.ADMIN);

        // Verify that the updated values are returned
        assertEquals("New Name", user.getName());
        assertEquals("new@example.com", user.getEmail());
        assertEquals("newPassword", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }
}
