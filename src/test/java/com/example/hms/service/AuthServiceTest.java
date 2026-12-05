package com.example.hms.service;

import com.example.hms.dto.AuthRequest;
import com.example.hms.entity.Role;
import com.example.hms.entity.User;
import com.example.hms.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Project Name : Hospital Management System
 * Module       : AuthService Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the AuthService class.
 * Uses a mocked UserRepository so that the registration
 * business logic can be verified without a real database.
 */

class AuthServiceTest {

    // Builds a reusable registration request for the tests
    private AuthRequest createRequest() {

        return new AuthRequest(
                "New User",
                "new.user@example.com",
                "plainPassword"
        );
    }

    // Test that a new user is registered and a success message is returned
    @Test
    void shouldRegisterUserSuccessfully() {

        // Create a mock repository that reports the email as not registered
        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.existsByEmail("new.user@example.com")).thenReturn(false);

        AuthService authService = new AuthService(userRepository);

        // Register the user
        String result = authService.registerUser(createRequest());

        // Verify the success message and that save was called once
        assertEquals("User registered successfully", result);
        verify(userRepository, times(1)).save(any(User.class));
    }

    // Test that registering an existing email throws an exception
    @Test
    void shouldThrowExceptionWhenEmailAlreadyRegistered() {

        // Create a mock repository that reports the email as already registered
        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.existsByEmail("new.user@example.com")).thenReturn(true);

        AuthService authService = new AuthService(userRepository);

        // Attempt to register the duplicate user
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> authService.registerUser(createRequest())
        );

        // Verify the exception message and that nothing was saved
        assertEquals("Email is already registered", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }

    // Test that the registered user receives the default USER role
    @Test
    void shouldAssignDefaultUserRole() {

        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.existsByEmail("new.user@example.com")).thenReturn(false);

        AuthService authService = new AuthService(userRepository);
        authService.registerUser(createRequest());

        // Capture the user that was passed to the repository
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());

        // A newly registered user must always get the USER role
        assertEquals(Role.USER, captor.getValue().getRole());
    }

    // Test that the password is encrypted before it is saved
    @Test
    void shouldEncryptPasswordBeforeSaving() {

        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.existsByEmail("new.user@example.com")).thenReturn(false);

        AuthService authService = new AuthService(userRepository);
        authService.registerUser(createRequest());

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());

        User savedUser = captor.getValue();

        // The stored password must not be the plain text password
        assertNotEquals("plainPassword", savedUser.getPassword());

        // The stored password must be a valid BCrypt hash of the original
        assertTrue(new BCryptPasswordEncoder()
                .matches("plainPassword", savedUser.getPassword()));
    }

    // Test that the name and email are copied from the request to the entity
    @Test
    void shouldSaveNameAndEmailFromRequest() {

        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.existsByEmail("new.user@example.com")).thenReturn(false);

        AuthService authService = new AuthService(userRepository);
        authService.registerUser(createRequest());

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());

        User savedUser = captor.getValue();

        // Verify that the request values were transferred to the entity
        assertEquals("New User", savedUser.getName());
        assertEquals("new.user@example.com", savedUser.getEmail());
    }

    // Test that the email existence check happens before saving
    @Test
    void shouldCheckEmailExistenceBeforeSaving() {

        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.existsByEmail("new.user@example.com")).thenReturn(false);

        AuthService authService = new AuthService(userRepository);
        authService.registerUser(createRequest());

        // The duplicate check must be performed exactly once
        verify(userRepository, times(1))
                .existsByEmail("new.user@example.com");
    }
}
