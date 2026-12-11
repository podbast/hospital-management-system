package com.clinic.repository;

import com.clinic.model.Doctor;
import com.clinic.repository.interfaces.IDoctorRepository;

import java.util.ArrayList;
import java.util.List;

public class DoctorRepository implements IDoctorRepository {

    private final List<Doctor> doctors;

    public DoctorRepository()
    {
        doctors = new ArrayList<>();
    }

    public List<Doctor> getAllDoctors() { return List.copyOf(doctors); }

    public void create(Doctor doctor)
    {
        doctors.add(doctor);
    }

    public List<Doctor> findByName(String name)
    {
        List<Doctor> result = new ArrayList<>();

        for(Doctor doctor : doctors)
        {
            if(name == doctor.getName())
            {
                result.add(doctor);
            }
        }

        return List.copyOf(result);
    }

    public void delete(int id)
    {
        doctors.remove(id);
    }
}
