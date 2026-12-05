package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Hospital Management System
 * Module       : Patient Entity Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the Patient entity.
 * Verifies the builder, constructors, getters and setters
 * available through Lombok.
 */

class PatientTest {

    // Test that the builder creates a Patient with all fields populated
    @Test
    void shouldCreatePatientUsingBuilder() {

        // Build a sample patient using the Lombok builder
        Patient patient = Patient.builder()
                .id(1L)
                .name("Rahul Kumar")
                .age(27)
                .gender("Male")
                .disease("Fever")
                .address("Chennai")
                .phoneNumber("9876543210")
                .build();

        // Verify every field was assigned as expected
        assertEquals(1L, patient.getId());
        assertEquals("Rahul Kumar", patient.getName());
        assertEquals(27, patient.getAge());
        assertEquals("Male", patient.getGender());
        assertEquals("Fever", patient.getDisease());
        assertEquals("Chennai", patient.getAddress());
        assertEquals("9876543210", patient.getPhoneNumber());
    }

    // Test that the all-arguments constructor assigns all fields correctly
    @Test
    void shouldCreatePatientUsingAllArgsConstructor() {

        // Create the entity using the generated all-arguments constructor
        Patient patient = new Patient(
                2L,
                "Amit Sharma",
                30,
                "Male",
                "Viral Fever",
                "Bengaluru",
                "9123456780"
        );

        // Verify every field was assigned as expected
        assertEquals(2L, patient.getId());
        assertEquals("Amit Sharma", patient.getName());
        assertEquals(30, patient.getAge());
        assertEquals("Male", patient.getGender());
        assertEquals("Viral Fever", patient.getDisease());
        assertEquals("Bengaluru", patient.getAddress());
        assertEquals("9123456780", patient.getPhoneNumber());
    }

    // Test that the no-arguments constructor creates an empty entity
    @Test
    void shouldCreateEmptyPatientUsingNoArgsConstructor() {

        // Create the entity without any values
        Patient patient = new Patient();

        // A newly created entity must not be null and its fields must be empty
        assertNotNull(patient);
        assertNull(patient.getId());
        assertNull(patient.getName());
        assertNull(patient.getAge());
        assertNull(patient.getGender());
        assertNull(patient.getDisease());
        assertNull(patient.getAddress());
        assertNull(patient.getPhoneNumber());
    }

    // Test updating the personal details using setters
    @Test
    void shouldUpdatePersonalDetailsUsingSetters() {

        Patient patient = new Patient();

        // Update the name, age and gender
        patient.setName("Priya Verma");
        patient.setAge(25);
        patient.setGender("Female");

        // Verify that the updated values are returned
        assertEquals("Priya Verma", patient.getName());
        assertEquals(25, patient.getAge());
        assertEquals("Female", patient.getGender());
    }

    // Test updating the medical and contact details using setters
    @Test
    void shouldUpdateMedicalAndContactDetailsUsingSetters() {

        Patient patient = new Patient();

        // Update the identifier, disease, address and phone number
        patient.setId(5L);
        patient.setDisease("Dengue");
        patient.setAddress("Mumbai");
        patient.setPhoneNumber("9988776655");

        // Verify that the updated values are returned
        assertEquals(5L, patient.getId());
        assertEquals("Dengue", patient.getDisease());
        assertEquals("Mumbai", patient.getAddress());
        assertEquals("9988776655", patient.getPhoneNumber());
    }

    // Test that existing field values can be overwritten
    @Test
    void shouldOverwriteExistingFieldValues() {

        Patient patient = Patient.builder()
                .name("Old Name")
                .age(20)
                .disease("Cold")
                .build();

        // Overwrite the previous values
        patient.setName("Updated Name");
        patient.setAge(45);
        patient.setDisease("Updated Disease");

        // Verify that the updated values are returned
        assertEquals("Updated Name", patient.getName());
        assertEquals(45, patient.getAge());
        assertEquals("Updated Disease", patient.getDisease());
    }
}
