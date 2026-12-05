package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Hospital Management System
 * Module       : Role Entity Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the Role enum.
 * Verifies the available roles and the behaviour of the
 * enum constants used for access control.
 */

class RoleTest {

    // Test that exactly the expected number of roles is defined
    @Test
    void shouldContainExpectedNumberOfRoles() {

        // The system currently defines two roles: ADMIN and USER
        assertEquals(2, Role.values().length);
    }

    // Test that the ADMIN role can be resolved from its name
    @Test
    void shouldResolveAdminRoleFromName() {

        // Convert the string "ADMIN" into the matching enum constant
        Role role = Role.valueOf("ADMIN");

        // Verify the resolved role
        assertEquals(Role.ADMIN, role);
    }

    // Test that the USER role can be resolved from its name
    @Test
    void shouldResolveUserRoleFromName() {

        // Convert the string "USER" into the matching enum constant
        Role role = Role.valueOf("USER");

        // Verify the resolved role
        assertEquals(Role.USER, role);
    }

    // Test that the name method returns the constant name
    @Test
    void shouldReturnCorrectNames() {

        // The name method must return the exact constant name
        assertEquals("ADMIN", Role.ADMIN.name());
        assertEquals("USER", Role.USER.name());
    }

    // Test that the ordinal positions are stable
    @Test
    void shouldReturnCorrectOrdinalValues() {

        // The ordinal values depend on the declaration order
        assertEquals(0, Role.ADMIN.ordinal());
        assertEquals(1, Role.USER.ordinal());
    }

    // Test that an unknown role name throws an exception
    @Test
    void shouldThrowExceptionForUnknownRole() {

        // Resolving a role that does not exist must fail
        assertThrows(IllegalArgumentException.class, () -> Role.valueOf("UNKNOWN"));
    }
}
