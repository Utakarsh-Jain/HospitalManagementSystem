package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for Role enum verifying constants, lookup behavior, and enum metadata
class RoleTest {

    // Tests that the Role enum defines exactly two roles
    @Test
    void shouldContainExactlyTwoRoles() {
        Role[] roles = Role.values();

        assertEquals(2, roles.length);
    }

    // Tests that both ADMIN and USER constants are present in Role.values()
    @Test
    void shouldContainAdminAndUserConstants() {
        List<Role> roles = Arrays.asList(Role.values());

        assertTrue(roles.contains(Role.ADMIN));
        assertTrue(roles.contains(Role.USER));
    }

    // Tests resolving the ADMIN enum constant via Role.valueOf
    @Test
    void shouldResolveAdminUsingValueOf() {
        Role role = Role.valueOf("ADMIN");

        assertEquals(Role.ADMIN, role);
    }

    // Tests resolving the USER enum constant via Role.valueOf
    @Test
    void shouldResolveUserUsingValueOf() {
        Role role = Role.valueOf("USER");

        assertEquals(Role.USER, role);
    }

    // Tests that an invalid role string throws IllegalArgumentException
    @Test
    void shouldThrowExceptionForInvalidRoleName() {
        assertThrows(IllegalArgumentException.class, () -> Role.valueOf("DOCTOR"));
    }

    // Tests the exact enum names and ordinal positions of ADMIN and USER
    @Test
    void shouldReturnExpectedEnumNamesAndOrdinals() {
        assertEquals("ADMIN", Role.ADMIN.name());
        assertEquals(0, Role.ADMIN.ordinal());

        assertEquals("USER", Role.USER.name());
        assertEquals(1, Role.USER.ordinal());
    }

    // Tests enum comparison and switch-expression handling across all Role values
    @Test
    void shouldSupportComparisonAndSwitchMapping() {
        for (Role role : Role.values()) {
            String description = switch (role) {
                case ADMIN -> "Administrator";
                case USER -> "Standard User";
            };
            assertNotNull(description);
        }

        assertNotSame(Role.ADMIN, Role.USER);
        assertSame(Role.ADMIN, Role.valueOf("ADMIN"));
    }
}
