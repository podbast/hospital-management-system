package com.clinic.repository;

import com.clinic.model.Patient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertSame;

class PatientRepositoryTest {

    private PatientRepository repository;

    @BeforeEach
    void setUp() {
        repository = new PatientRepository();
    }

    @Test
    void shouldCreateAndFindPatientById() {

        Patient patient = new Patient(
                1,
                "John",
                "12345678900",
                LocalDate.of(2000, 5, 10)
        );

        repository.create(patient);

        assertSame(patient, repository.findById(1));
    }
}

