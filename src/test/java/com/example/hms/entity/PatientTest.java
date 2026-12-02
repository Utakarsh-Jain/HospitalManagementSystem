package com.example.hms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for Patient entity covering constructors, builder, getters/setters, and JPA annotations
class PatientTest {

    // Tests that the default no-args constructor initializes all fields to null
    @Test
    void shouldCreatePatientWithNoArgsConstructor() {
        Patient patient = new Patient();

        assertNull(patient.getId());
        assertNull(patient.getName());
        assertNull(patient.getAge());
        assertNull(patient.getGender());
        assertNull(patient.getDisease());
        assertNull(patient.getAddress());
        assertNull(patient.getPhoneNumber());
    }

    // Tests creating a Patient instance using the all-arguments constructor
    @Test
    void shouldCreatePatientWithAllArgsConstructor() {
        Patient patient = new Patient(
                1L,
                "Rahul Kumar",
                27,
                "Male",
                "Fever",
                "Chennai",
                "9876543210"
        );

        assertEquals(1L, patient.getId());
        assertEquals("Rahul Kumar", patient.getName());
        assertEquals(27, patient.getAge());
        assertEquals("Male", patient.getGender());
        assertEquals("Fever", patient.getDisease());
        assertEquals("Chennai", patient.getAddress());
        assertEquals("9876543210", patient.getPhoneNumber());
    }

    // Tests creating a Patient instance using Lombok's @Builder pattern
    @Test
    void shouldBuildPatientUsingBuilder() {
        Patient patient = Patient.builder()
                .id(2L)
                .name("Ananya Verma")
                .age(32)
                .gender("Female")
                .disease("Asthma")
                .address("Pune")
                .phoneNumber("9988776655")
                .build();

        assertEquals(2L, patient.getId());
        assertEquals("Ananya Verma", patient.getName());
        assertEquals(32, patient.getAge());
        assertEquals("Female", patient.getGender());
        assertEquals("Asthma", patient.getDisease());
        assertEquals("Pune", patient.getAddress());
        assertEquals("9988776655", patient.getPhoneNumber());
    }

    // Tests setting and getting all Patient fields individually
    @Test
    void shouldSetAndGetAllPatientFields() {
        Patient patient = new Patient();
        patient.setId(3L);
        patient.setName("Vikram Singh");
        patient.setAge(45);
        patient.setGender("Male");
        patient.setDisease("Diabetes");
        patient.setAddress("Jaipur");
        patient.setPhoneNumber("9012345678");

        assertEquals(3L, patient.getId());
        assertEquals("Vikram Singh", patient.getName());
        assertEquals(45, patient.getAge());
        assertEquals("Male", patient.getGender());
        assertEquals("Diabetes", patient.getDisease());
        assertEquals("Jaipur", patient.getAddress());
        assertEquals("9012345678", patient.getPhoneNumber());
    }

    // Tests updating medical and contact details on an existing Patient record
    @Test
    void shouldUpdatePatientMedicalAndContactDetails() {
        Patient patient = Patient.builder()
                .id(4L)
                .name("Amit Sharma")
                .age(30)
                .gender("Male")
                .disease("Fever")
                .address("Delhi")
                .phoneNumber("9876501234")
                .build();

        patient.setAge(31);
        patient.setDisease("Viral Fever");
        patient.setAddress("Noida");
        patient.setPhoneNumber("9876509999");

        assertEquals(31, patient.getAge());
        assertEquals("Viral Fever", patient.getDisease());
        assertEquals("Noida", patient.getAddress());
        assertEquals("9876509999", patient.getPhoneNumber());
    }

    // Tests that Patient class is annotated with @Entity and mapped to the "patients" table
    @Test
    void shouldHaveJpaEntityAndTableAnnotations() throws NoSuchFieldException {
        assertTrue(Patient.class.isAnnotationPresent(Entity.class));

        Table table = Patient.class.getAnnotation(Table.class);
        assertNotNull(table);
        assertEquals("patients", table.name());

        Field idField = Patient.class.getDeclaredField("id");
        assertTrue(idField.isAnnotationPresent(Id.class));
        GeneratedValue generatedValue = idField.getAnnotation(GeneratedValue.class);
        assertNotNull(generatedValue);
        assertEquals(GenerationType.IDENTITY, generatedValue.strategy());
    }

    // Tests JPA @Column mappings for phoneNumber and name fields
    @Test
    void shouldHaveExpectedColumnMappings() throws NoSuchFieldException {
        Field phoneField = Patient.class.getDeclaredField("phoneNumber");
        Column phoneColumn = phoneField.getAnnotation(Column.class);
        assertNotNull(phoneColumn);
        assertEquals("phone_number", phoneColumn.name());
        assertFalse(phoneColumn.nullable());
        assertEquals(15, phoneColumn.length());

        Field nameField = Patient.class.getDeclaredField("name");
        Column nameColumn = nameField.getAnnotation(Column.class);
        assertNotNull(nameColumn);
        assertFalse(nameColumn.nullable());
        assertEquals(100, nameColumn.length());
    }
}
