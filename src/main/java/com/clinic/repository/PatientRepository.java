package com.clinic.repository;

import com.clinic.model.Patient;
import com.clinic.repository.interfaces.IPatientRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PatientRepository implements IPatientRepository {

    private final List<Patient> patients;

    public PatientRepository()
    {
        patients = new ArrayList<>();
    }

    public List<Patient> getAllPatients() { return List.copyOf(patients); }

    public void create(Patient patient)
    {
        patients.add(patient);
    }

    public Patient findById(int id)
    {
        return patients.get(id);
    }

    public void delete(int id)
    {
        patients.remove(id);
    }
}
