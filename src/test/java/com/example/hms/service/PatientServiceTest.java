package com.example.hms.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Hospital Management System
 * Module       : PatientService Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the PatientService class.
 * The class is currently a placeholder, so these tests verify
 * that it can be created correctly until real logic is added.
 */

class PatientServiceTest {

    // Test that a PatientService instance can be created
    @Test
    void shouldCreatePatientServiceInstance() {

        // Instantiate the service using its default constructor
        PatientService patientService = new PatientService();

        // The created object must not be null
        assertNotNull(patientService);
    }

    // Test that two separately created services are different objects
    @Test
    void shouldCreateDistinctInstances() {

        // Create two independent service objects
        PatientService firstService = new PatientService();
        PatientService secondService = new PatientService();

        // They must be different instances in memory
        assertNotSame(firstService, secondService);
    }

    // Test that the created object is of the expected type
    @Test
    void shouldBeInstanceOfPatientService() {

        PatientService patientService = new PatientService();

        // Verify the object type using instanceof
        assertTrue(patientService instanceof PatientService);
    }

    // Test that the fully qualified class name is correct
    @Test
    void shouldHaveExpectedClassName() {

        // The class must live in the expected service package
        assertEquals(
                "com.example.hms.service.PatientService",
                PatientService.class.getName()
        );
    }

    // Test that the placeholder class does not declare business methods yet
    @Test
    void shouldNotDeclareBusinessMethodsYet() {

        // An empty placeholder class exposes no declared methods
        assertEquals(0, PatientService.class.getDeclaredMethods().length);
    }
}
