package com.clinic.service;

import com.clinic.model.Appointment;
import com.clinic.model.Doctor;
import com.clinic.model.Patient;
import com.clinic.repository.interfaces.IAppointmentRepository;
import com.clinic.service.interfaces.IAppointmentService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class AppointmentService implements IAppointmentService {

    private final IAppointmentRepository appointmentRepository;

    public AppointmentService(IAppointmentRepository appointmentRepository)
    {
        this.appointmentRepository = appointmentRepository;
    }

    public boolean createAppointment(
            Patient patient,
            Doctor doctor,
            LocalDate appointmentDate,
            LocalTime appointmentTime
    )
    {
        if(!checkDoctorAvailability(doctor, appointmentDate, appointmentTime))
            return false;

        Appointment appointment = new Appointment(patient, doctor, appointmentDate, appointmentTime);
        appointmentRepository.create(appointment);

        return true;
    }

    public List<Appointment> getAllAppointments()
    {
        return appointmentRepository.getAllAppointments();
    }

    private boolean checkDoctorAvailability(Doctor doctor, LocalDate appointmentDate, LocalTime appointmentTime)
    {
        List<Appointment> appointments = appointmentRepository.getAllAppointments();

        for(Appointment appointment : appointments)
        {
            if(doctor.getName() == appointment.getDoctor().getName())
            {
                if(appointment.getAppointmentDate().equals(appointmentDate))
                {
                    LocalTime timeAllowedBefore = appointment.getAppointmentTime().minusHours(1);
                    LocalTime timeAllowedAfter = appointment.getAppointmentTime().plusHours(1);

                    if(appointmentTime.isAfter(timeAllowedBefore) || appointmentTime.isBefore(timeAllowedAfter))
                        return false;
                }
            }
        }

        return true;
    }
}
