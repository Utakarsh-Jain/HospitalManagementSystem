package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void shouldVerifyAvailableRoles() {

        assertEquals(2, Role.values().length);
        assertEquals(Role.ADMIN, Role.valueOf("ADMIN"));
        assertEquals(Role.USER, Role.valueOf("USER"));
    }

    @Test
    void shouldHaveAdminAndUserRoles() {

        assertTrue(java.util.Arrays.stream(Role.values()).anyMatch(r -> r == Role.ADMIN));
        assertTrue(java.util.Arrays.stream(Role.values()).anyMatch(r -> r == Role.USER));
    }
}
