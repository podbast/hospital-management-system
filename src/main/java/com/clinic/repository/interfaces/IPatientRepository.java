package com.clinic.repository.interfaces;

import com.clinic.model.Patient;

import java.util.List;
import java.util.Map;

public interface IPatientRepository {

    List<Patient> getAllPatients();

    void create(Patient patient);

    Patient findById(int id);

    void delete(int id);
}
