package com.example.hms.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Hospital Management System
 * Module       : PatientDto Testing
 * Author       : Utakarsh Jain
 * Date         : 09-11-2026
 *
 * Description:
 * Contains unit tests for the PatientDto class.
 * Verifies constructors, getters and setters used while
 * transferring patient information between layers.
 */

class PatientDtoTest {

    // Test that the default constructor creates an empty DTO
    @Test
    void shouldCreateEmptyPatientDtoUsingDefaultConstructor() {

        // Create the DTO using the no-argument constructor
        PatientDto patientDto = new PatientDto();

        // A newly created DTO must not be null and its fields must be empty
        assertNotNull(patientDto);
        assertNull(patientDto.getId());
        assertNull(patientDto.getName());
        assertEquals(0, patientDto.getAge());
        assertNull(patientDto.getGender());
        assertNull(patientDto.getDisease());
        assertNull(patientDto.getAddress());
        assertNull(patientDto.getPhoneNumber());
    }

    // Test that the parameterized constructor assigns all fields correctly
    @Test
    void shouldCreatePatientDtoUsingParameterizedConstructor() {

        // Create the DTO with sample patient data
        PatientDto patientDto = new PatientDto(
                1L,
                "Rahul Kumar",
                27,
                "Male",
                "Fever",
                "Chennai",
                "9876543210"
        );

        // Verify every field was assigned as expected
        assertEquals(1L, patientDto.getId());
        assertEquals("Rahul Kumar", patientDto.getName());
        assertEquals(27, patientDto.getAge());
        assertEquals("Male", patientDto.getGender());
        assertEquals("Fever", patientDto.getDisease());
        assertEquals("Chennai", patientDto.getAddress());
        assertEquals("9876543210", patientDto.getPhoneNumber());
    }

    // Test the id getter and setter
    @Test
    void shouldSetAndGetId() {

        PatientDto patientDto = new PatientDto();

        // Update the identifier using the setter
        patientDto.setId(100L);

        // The getter must return the same value that was set
        assertEquals(100L, patientDto.getId());
    }

    // Test the name and age getters and setters
    @Test
    void shouldSetAndGetNameAndAge() {

        PatientDto patientDto = new PatientDto();

        // Update the name and age using the setters
        patientDto.setName("Amit Sharma");
        patientDto.setAge(30);

        // Verify that the updated values are returned
        assertEquals("Amit Sharma", patientDto.getName());
        assertEquals(30, patientDto.getAge());
    }

    // Test the gender and disease getters and setters
    @Test
    void shouldSetAndGetGenderAndDisease() {

        PatientDto patientDto = new PatientDto();

        // Update the gender and disease using the setters
        patientDto.setGender("Female");
        patientDto.setDisease("Viral Fever");

        // Verify that the updated values are returned
        assertEquals("Female", patientDto.getGender());
        assertEquals("Viral Fever", patientDto.getDisease());
    }

    // Test the address and phone number getters and setters
    @Test
    void shouldSetAndGetAddressAndPhoneNumber() {

        PatientDto patientDto = new PatientDto();

        // Update the address and phone number using the setters
        patientDto.setAddress("Bengaluru");
        patientDto.setPhoneNumber("9123456780");

        // Verify that the updated values are returned
        assertEquals("Bengaluru", patientDto.getAddress());
        assertEquals("9123456780", patientDto.getPhoneNumber());
    }

    // Test that existing field values can be overwritten
    @Test
    void shouldOverwriteExistingFieldValues() {

        PatientDto patientDto = new PatientDto(
                1L,
                "Old Name",
                20,
                "Male",
                "Cold",
                "Old Address",
                "9000000000"
        );

        // Overwrite all the values with new data
        patientDto.setId(2L);
        patientDto.setName("Updated Name");
        patientDto.setAge(45);
        patientDto.setGender("Female");
        patientDto.setDisease("Updated Disease");
        patientDto.setAddress("Updated Address");
        patientDto.setPhoneNumber("9111111111");

        // Verify that the updated values are returned
        assertEquals(2L, patientDto.getId());
        assertEquals("Updated Name", patientDto.getName());
        assertEquals(45, patientDto.getAge());
        assertEquals("Female", patientDto.getGender());
        assertEquals("Updated Disease", patientDto.getDisease());
        assertEquals("Updated Address", patientDto.getAddress());
        assertEquals("9111111111", patientDto.getPhoneNumber());
    }
}
