package com.clinic.service.interfaces;

import com.clinic.model.Patient;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface IPatientService {

    void registerPatient(String name, String cpf, LocalDate birthDate);

    Patient findPatientById(int id);

    Patient findPatientByNameCpf(String name, String cpf);

    void deletePatient(int id);

    List<Patient> getPatientsList();
}
