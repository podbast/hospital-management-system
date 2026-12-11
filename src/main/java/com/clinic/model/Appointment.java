package com.clinic.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {

    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private Doctor doctor;
    private Patient patient;

    public Appointment(Patient patient, Doctor doctor, LocalDate appointmentDate, LocalTime appointmentTime)
    {
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.doctor = doctor;
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }
}
