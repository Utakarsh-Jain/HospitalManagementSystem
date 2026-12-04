package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PatientTest {

    @Test
    void shouldCreatePatientSuccessfully() {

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

    @Test
    void shouldUpdatePatientDetails() {

        Patient patient = new Patient();

        patient.setName("Amit Sharma");
        patient.setAge(30);
        patient.setGender("Male");
        patient.setDisease("Viral Fever");
        patient.setAddress("Delhi");
        patient.setPhoneNumber("9123456789");

        assertEquals("Amit Sharma", patient.getName());
        assertEquals(30, patient.getAge());
        assertEquals("Male", patient.getGender());
        assertEquals("Viral Fever", patient.getDisease());
        assertEquals("Delhi", patient.getAddress());
        assertEquals("9123456789", patient.getPhoneNumber());
    }
}
