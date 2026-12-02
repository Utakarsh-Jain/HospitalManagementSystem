package com.example.hms.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for PatientDto covering constructors, getters/setters, and field validations
class PatientDtoTest {

    private static Validator validator;

    // Initialize Jakarta Bean Validator once before running all test cases
    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    // Helper method to create a valid PatientDto instance for test reuse
    private PatientDto createValidPatientDto() {
        return new PatientDto(
                1L,
                "Rahul Kumar",
                28,
                "Male",
                "Fever",
                "MG Road, Bengaluru",
                "9876543210"
        );
    }

    // Tests creating PatientDto using the parameterized constructor
    @Test
    void shouldCreatePatientDtoWithParameterizedConstructor() {
        PatientDto dto = createValidPatientDto();

        assertEquals(1L, dto.getId());
        assertEquals("Rahul Kumar", dto.getName());
        assertEquals(28, dto.getAge());
        assertEquals("Male", dto.getGender());
        assertEquals("Fever", dto.getDisease());
        assertEquals("MG Road, Bengaluru", dto.getAddress());
        assertEquals("9876543210", dto.getPhoneNumber());
    }

    // Tests creating PatientDto with default constructor and populating all fields via setters
    @Test
    void shouldSetAndGetAllFieldsUsingNoArgsConstructor() {
        PatientDto dto = new PatientDto();
        dto.setId(2L);
        dto.setName("Priya Sharma");
        dto.setAge(25);
        dto.setGender("Female");
        dto.setDisease("Migraine");
        dto.setAddress("Park Street, Kolkata");
        dto.setPhoneNumber("9123456789");

        assertEquals(2L, dto.getId());
        assertEquals("Priya Sharma", dto.getName());
        assertEquals(25, dto.getAge());
        assertEquals("Female", dto.getGender());
        assertEquals("Migraine", dto.getDisease());
        assertEquals("Park Street, Kolkata", dto.getAddress());
        assertEquals("9123456789", dto.getPhoneNumber());
    }

    // Tests that a valid PatientDto passes validation even when id is null
    @Test
    void shouldPassValidationForValidPatientDto() {
        PatientDto dto = createValidPatientDto();
        dto.setId(null);

        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty());
    }

    // Tests that a blank patient name fails validation with the expected message
    @Test
    void shouldFailValidationWhenNameIsBlank() {
        PatientDto dto = createValidPatientDto();
        dto.setName("  ");

        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertEquals(1, violations.size());
        assertEquals("Patient name is required", violations.iterator().next().getMessage());
    }

    // Tests that age less than 1 fails the @Min(1) validation constraint
    @Test
    void shouldFailValidationWhenAgeIsLessThanOne() {
        PatientDto dto = createValidPatientDto();
        dto.setAge(0);

        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertEquals(1, violations.size());
        assertEquals("Age must be greater than zero", violations.iterator().next().getMessage());
    }

    // Tests that blank gender and disease fields trigger their respective validation errors
    @Test
    void shouldFailValidationWhenGenderOrDiseaseIsBlank() {
        PatientDto dto = createValidPatientDto();
        dto.setGender("");
        dto.setDisease(null);

        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertEquals(2, violations.size());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Gender is required")));
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Disease is required")));
    }

    // Tests that blank address and phoneNumber fields trigger their respective validation errors
    @Test
    void shouldFailValidationWhenAddressOrPhoneNumberIsBlank() {
        PatientDto dto = createValidPatientDto();
        dto.setAddress("");
        dto.setPhoneNumber("   ");

        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertEquals(2, violations.size());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Address is required")));
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Phone number is required")));
    }
}
