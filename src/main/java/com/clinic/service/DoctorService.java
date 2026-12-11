package com.clinic.service;

import com.clinic.model.Doctor;
import com.clinic.repository.interfaces.IDoctorRepository;
import com.clinic.service.interfaces.IDoctorService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DoctorService implements IDoctorService {

    private final IDoctorRepository doctorRepository;

    public DoctorService(IDoctorRepository doctorRepository)
    {
        this.doctorRepository = doctorRepository;
    }

    public void registerDoctor(String name, String cpf, LocalDate birthDate, String specialty)
    {
        Doctor doctor = new Doctor(name, cpf, birthDate, specialty);
        doctorRepository.create(doctor);
    }

    public void deleteDoctor(int id)
    {
        doctorRepository.delete(id);
    }

    public List<Doctor> findDoctorByName(String name)
    {
        return doctorRepository.findByName(name);
    }

    public Doctor findDoctorByNameSpecialty(String name, String specialty)
    {
        List<Doctor> doctors = getDoctorsList();
        for(Doctor doctor : doctors)
        {
            if(Objects.equals(doctor.getName(), name) && Objects.equals(doctor.getSpecialty(), specialty))
                return doctor;
        }

        return null;
    }

    public List<Doctor> getDoctorsList()
    {
        return doctorRepository.getAllDoctors();
    }
}
