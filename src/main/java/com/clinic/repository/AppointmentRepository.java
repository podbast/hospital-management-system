package com.clinic.repository;

import com.clinic.model.Appointment;
import com.clinic.repository.interfaces.IAppointmentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AppointmentRepository implements IAppointmentRepository {

    private final List<Appointment> appointments;

    public AppointmentRepository()
    {
        appointments = new ArrayList<>();
    }

    public void create(Appointment appointment)
    {
        appointments.add(appointment);
    }

    public void delete(String cpf)
    {

    }

    public List<Appointment> getAllAppointments() { return List.copyOf(appointments); }
}
