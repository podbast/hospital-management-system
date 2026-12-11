package com.clinic.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PatientTest {

    @Test
    void shouldCreatePatientCorrectly() {

        int id = 1;
        String name = "Felipe";
        String cpf = "12345678900";
        LocalDate birthDate = LocalDate.of(2002, 5, 15);

        Patient patient = new Patient(id, name, cpf, birthDate);

        assertEquals(id, patient.getId());
        assertEquals(name, patient.getName());
        assertEquals(cpf, patient.getCpf());

        assertEquals(birthDate, patient.getBirthDate());
    }
}
