package com.example.hms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for User entity covering constructors, builder, getters/setters, and JPA annotations
class UserTest {

    // Tests that the default no-args constructor initializes all fields to null
    @Test
    void shouldCreateUserWithNoArgsConstructor() {
        User user = new User();

        assertNull(user.getId());
        assertNull(user.getName());
        assertNull(user.getEmail());
        assertNull(user.getPassword());
        assertNull(user.getRole());
    }

    // Tests creating a User instance using the all-arguments constructor
    @Test
    void shouldCreateUserWithAllArgsConstructor() {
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

    // Tests creating a User instance using Lombok's @Builder pattern
    @Test
    void shouldBuildUserUsingBuilder() {
        User user = User.builder()
                .id(2L)
                .name("Utakarsh Jain")
                .email("utakarsh@gmail.com")
                .password("bcryptHash123")
                .role(Role.USER)
                .build();

        assertEquals(2L, user.getId());
        assertEquals("Utakarsh Jain", user.getName());
        assertEquals("utakarsh@gmail.com", user.getEmail());
        assertEquals("bcryptHash123", user.getPassword());
        assertEquals(Role.USER, user.getRole());
    }

    // Tests setting and getting all User fields individually
    @Test
    void shouldSetAndGetAllUserFields() {
        User user = new User();
        user.setId(3L);
        user.setName("Test User");
        user.setEmail("test@gmail.com");
        user.setPassword("secretHash");
        user.setRole(Role.USER);

        assertEquals(3L, user.getId());
        assertEquals("Test User", user.getName());
        assertEquals("test@gmail.com", user.getEmail());
        assertEquals("secretHash", user.getPassword());
        assertEquals(Role.USER, user.getRole());
    }

    // Tests updating user credentials and promoting role from USER to ADMIN
    @Test
    void shouldUpdateUserPasswordAndRole() {
        User user = User.builder()
                .id(4L)
                .name("Rohan")
                .email("rohan@gmail.com")
                .password("oldHash")
                .role(Role.USER)
                .build();

        user.setPassword("newStrongHash");
        user.setRole(Role.ADMIN);

        assertEquals("newStrongHash", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    // Tests that User class is annotated with @Entity, @Table("users"), and identity @Id
    @Test
    void shouldHaveJpaEntityAndTableAnnotations() throws NoSuchFieldException {
        assertTrue(User.class.isAnnotationPresent(Entity.class));

        Table table = User.class.getAnnotation(Table.class);
        assertNotNull(table);
        assertEquals("users", table.name());

        Field idField = User.class.getDeclaredField("id");
        assertTrue(idField.isAnnotationPresent(Id.class));
        GeneratedValue generatedValue = idField.getAnnotation(GeneratedValue.class);
        assertNotNull(generatedValue);
        assertEquals(GenerationType.IDENTITY, generatedValue.strategy());
    }

    // Tests JPA column uniqueness on email and STRING enum mapping on role
    @Test
    void shouldHaveEmailUniqueAndRoleEnumStringMapping() throws NoSuchFieldException {
        Field emailField = User.class.getDeclaredField("email");
        Column emailColumn = emailField.getAnnotation(Column.class);
        assertNotNull(emailColumn);
        assertTrue(emailColumn.unique());
        assertFalse(emailColumn.nullable());
        assertEquals(150, emailColumn.length());

        Field roleField = User.class.getDeclaredField("role");
        Enumerated enumerated = roleField.getAnnotation(Enumerated.class);
        assertNotNull(enumerated);
        assertEquals(EnumType.STRING, enumerated.value());
    }
}
