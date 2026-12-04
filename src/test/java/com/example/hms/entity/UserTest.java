package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void shouldCreateUserSuccessfully() {

        User user = new User(
                1L,
                "Admin User",
                "admin@gmail.com",
                "encodedPassword",
                Role.ADMIN
        );

        assertEquals(1L, user.getId());
        assertEquals("Admin User", user.getName());
        assertEquals("admin@gmail.com", user.getEmail());
        assertEquals("encodedPassword", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    @Test
    void shouldUpdateUserDetails() {

        User user = new User();

        user.setName("Test User");
        user.setEmail("test@gmail.com");
        user.setPassword("newEncodedPassword");
        user.setRole(Role.USER);

        assertEquals("Test User", user.getName());
        assertEquals("test@gmail.com", user.getEmail());
        assertEquals("newEncodedPassword", user.getPassword());
        assertEquals(Role.USER, user.getRole());
    }
}
