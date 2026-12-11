package com.clinic.model;

import java.time.LocalDate;

public class Doctor extends Person{

    private String specialty;

    public Doctor(String name, String cpf, LocalDate birthDate, String specialty)
    {
        this.specialty = specialty;

        super(name, cpf, birthDate, "Doctor");
    }

    public String getSpecialty()
    {
        return specialty;
    }
}
