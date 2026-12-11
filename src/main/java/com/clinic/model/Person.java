package com.clinic.model;

import java.time.LocalDate;

public abstract class Person {
    protected String name;
    protected String cpf;
    protected LocalDate birthDate;
    protected String role;

    public Person(String name, String cpf, LocalDate birthDate, String role)
    {
        this.name = name;
        this.cpf = cpf;
        this.birthDate = birthDate;
        this.role = role;
    }

    public String getName()
    {
        return name;
    }

    public String getCpf()
    {
        return cpf;
    }

    public LocalDate getBirthDate()
    {
        return birthDate;
    }
}
