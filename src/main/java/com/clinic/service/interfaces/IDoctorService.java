package com.clinic.service.interfaces;

import com.clinic.model.Doctor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface IDoctorService {

    void registerDoctor(String name, String cpf, LocalDate birthDate, String specialty);

    void deleteDoctor(int id);

    List<Doctor> findDoctorByName(String name);

    Doctor findDoctorByNameSpecialty(String name, String specialty);

    List<Doctor> getDoctorsList();
}
