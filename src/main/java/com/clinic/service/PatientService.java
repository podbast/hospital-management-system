package com.clinic.service;

import com.clinic.model.Patient;
import com.clinic.repository.interfaces.IPatientRepository;
import com.clinic.service.interfaces.IPatientService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PatientService implements IPatientService {

    private final IPatientRepository patientRepository;

    public PatientService(IPatientRepository patientRepository)
    {
        this.patientRepository = patientRepository;
    }

    public void registerPatient(String name, String cpf, LocalDate birthDate)
    {
        Patient patient = new Patient(name, cpf, birthDate);
        patientRepository.create(patient);
    }

    public Patient findPatientById(int id)
    {
        return patientRepository.findById(id);
    }

    public Patient findPatientByNameCpf(String name, String cpf)
    {
        List<Patient> patients = getPatientsList();
        for(Patient patient : patients)
        {
            if(Objects.equals(patient.getName(), name) && Objects.equals(patient.getCpf(), cpf))
                return patient;
        }

        return null;
    }

    public boolean isPatientDuplicated()
    {

        return false;
    }

    public void deletePatient(int id)
    {
        patientRepository.delete(id);
    }

    public List<Patient> getPatientsList()
    {
        return patientRepository.getAllPatients();
    }
}
