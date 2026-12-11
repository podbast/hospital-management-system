package com.clinic.model;

import java.time.LocalDate;

public class Patient extends Person{

    public Patient(String name, String cpf, LocalDate birthDate)
    {
        super(name, cpf, birthDate, "Patient");
    }
}
