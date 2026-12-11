package com.clinic.repository.interfaces;

import com.clinic.model.Appointment;

import java.util.List;
import java.util.Map;

public interface IAppointmentRepository {

    void create(Appointment appointment);

    void delete(String cpf);

    List<Appointment> getAllAppointments();
}
