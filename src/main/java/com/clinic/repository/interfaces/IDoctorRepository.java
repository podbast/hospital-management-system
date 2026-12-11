package com.clinic.repository.interfaces;

import com.clinic.model.Doctor;

import java.util.List;
import java.util.Map;

public interface IDoctorRepository {

    List<Doctor> getAllDoctors();

    void create(Doctor doctor);

    List<Doctor> findByName(String name);

    void delete(int id);
}
