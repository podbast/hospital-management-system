package com.clinic.view;

import com.clinic.model.Appointment;
import com.clinic.model.Doctor;
import com.clinic.model.Patient;
import com.clinic.service.interfaces.IAppointmentService;
import com.clinic.service.interfaces.IDoctorService;
import com.clinic.service.interfaces.IPatientService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class AppointmentView {

    private final IPatientService patientService;
    private final IDoctorService doctorService;
    private final IAppointmentService appointmentService;
    private final Scanner scanner;

    public AppointmentView(
            Scanner scanner,
            IPatientService patientService,
            IDoctorService doctorService,
            IAppointmentService appointmentService
    )
    {
        this.patientService = patientService;
        this.doctorService = doctorService;
        this.appointmentService = appointmentService;
        this.scanner = scanner;
    }

    public void scheduleAppointment()
    {
        String patientName;
        String patientCpf;
        String doctorName;
        String specialty;
        LocalDate appointmentDate;
        LocalTime appointmentTime;
        Patient patient;
        Doctor doctor;

        System.out.println("Agendar consulta");
        patientName = readNonBlankInput(scanner,"Nome do paciente: ");
        patientCpf = readNonBlankInput(scanner,"CPF do paciente: ");

        patient = patientService.findPatientByNameCpf(patientName, patientCpf);
        if(patient == null)
        {
            System.out.println("Paciente não cadastrado. Por favor, realize o cadastro do paciente antes");
            return;
        }

        doctorName = readNonBlankInput(scanner,"Nome do médico: ");
        specialty = readNonBlankInput(scanner,"Especialidade: ");

        doctor = doctorService.findDoctorByNameSpecialty(doctorName, specialty);
        if(doctor == null)
        {
            System.out.println("Médico inexistente. Por favor, certifique os dados novamente");
            return;
        }

        System.out.print("Data da consulta (yyyy-MM-dd): ");
        String date = scanner.nextLine();
        appointmentDate = LocalDate.parse(date);

        System.out.print("Horário da consulta (HH:MM): ");
        String time = scanner.nextLine();
        appointmentTime = LocalTime.parse(time);

        if(!appointmentService.createAppointment(patient, doctor, appointmentDate, appointmentTime))
        {
            System.out.printf("Não foi possível agendar consulta (conflito de horário)");
            return;
        }

        System.out.printf("Consulta agendada para %s às %s%n", date, time);
    }

    public void listAppointments()
    {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        if(appointments.isEmpty())
        {
            System.out.println("Nenhuma consulta cadastrada");
            System.out.println();
            return;
        }

        for(Appointment appointment : appointments)
        {
            showAppointmentDetails(appointment);
        }
    }

    private String readNonBlankInput(Scanner scanner, String text)
    {
        String input;

        while(true)
        {
            System.out.print(text);
            input = scanner.nextLine();
            if (!input.isBlank()) {
                break;
            }

            System.out.println("Campo não pode ser vazio");
        }

        return input;
    }

    private void showAppointmentDetails(Appointment appointment)
    {
        System.out.println("Paciente: " + appointment.getPatient());
        System.out.println("Médico: " + appointment.getDoctor());
        System.out.println("Data: " + appointment.getAppointmentDate());
        System.out.println("Horário: " + appointment.getAppointmentTime());
    }
}
