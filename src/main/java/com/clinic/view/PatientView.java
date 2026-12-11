package com.clinic.view;

import com.clinic.model.Patient;
import com.clinic.service.interfaces.IPatientService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class PatientView {

    private final IPatientService patientService;
    private final Scanner scanner;

    public PatientView(Scanner scanner, IPatientService patientService)
    {
        this.patientService = patientService;
        this.scanner = scanner;
    }

    public void registerPatient()
    {
        int id;
        String name;
        String cpf;
        LocalDate birthDate;

        System.out.println("Registrar paciente");

        name = readNonBlankInput(scanner, "Nome: ");
        cpf = readNonBlankInput(scanner, "CPF: ");

        System.out.print("Data de nascimento (yyyy-MM-dd): ");
        String input = scanner.nextLine();
        birthDate = LocalDate.parse(input);

        patientService.registerPatient(name, cpf, birthDate);
    }

    public void searchPatient()
    {
        int id;

        System.out.println("Procurar paciente");
        System.out.print("Id: ");
        id = scanner.nextInt();
        scanner.nextLine();

        Patient patient = patientService.findPatientById(id);
        showPatientDetails(patient);
    }

    public void deletePatient()
    {
        int id;

        System.out.println("Deletar paciente");
        System.out.print("Id: ");
        id = scanner.nextInt();
        scanner.nextLine();

        patientService.deletePatient(id);
    }

    public void listPatients()
    {
        List<Patient> patients = patientService.getPatientsList();
        if(patients.isEmpty())
        {
            System.out.println("Nenhum paciente cadastrado");
            System.out.println();
            return;
        }

        for (Patient patient : patients)
        {
            showPatientDetails(patient);
        }
        System.out.println();
        System.out.println();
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

    private void showPatientDetails(Patient patient)
    {
        System.out.println("Nome: " + patient.getName());
        System.out.println("CPF: " + patient.getCpf());
        System.out.println("Data de nascimento: " + patient.getBirthDate());
    }
}
