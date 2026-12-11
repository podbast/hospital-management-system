package com.clinic.view;

import com.clinic.model.Doctor;
import com.clinic.service.interfaces.IDoctorService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DoctorView {

    private final IDoctorService doctorService;
    private final Scanner scanner;

    public DoctorView(Scanner scanner, IDoctorService doctorService)
    {
        this.doctorService = doctorService;
        this.scanner = scanner;
    }

    public void registerDoctor()
    {
        int id;
        String name;
        String cpf;
        LocalDate birthDate;
        String specialty;

        System.out.println("Registrar médico");
        System.out.print("Id: ");
        id = scanner.nextInt();
        scanner.nextLine();

        name = readNonBlankInput(scanner, "Nome: ");
        cpf = readNonBlankInput(scanner, "CPF: ");

        System.out.print("Data de nascimento (yyyy-MM-dd): ");
        String input = scanner.nextLine();
        birthDate = LocalDate.parse(input);

        specialty = readNonBlankInput(scanner, "Especialidade: ");

        doctorService.registerDoctor(name, cpf, birthDate, specialty);
    }

    public void deleteDoctor()
    {
        int id;

        System.out.println("Deletar médico");
        System.out.print("Id: ");
        id = scanner.nextInt();
        scanner.nextLine();

        doctorService.deleteDoctor(id);
    }

    public void searchDoctor()
    {
        String name;

        System.out.println("Procurar médico");
        name = readNonBlankInput(scanner, "Nome: ");

        List<Doctor> doctors = doctorService.findDoctorByName(name);

        if (doctors.isEmpty()) {
            System.out.println("Nenhum médico encontrado.");
            return;
        }

        for(Doctor doctor: doctors)
            showDoctorDetails(doctor);
    }

    public void listDoctors()
    {
        List<Doctor> doctors = doctorService.getDoctorsList();
        if(doctors.isEmpty())
        {
            System.out.println("Nenhum médico cadastrado");
            System.out.println();
            return;
        }

        for (Doctor doctor : doctors)
        {
            showDoctorDetails(doctor);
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

    private void showDoctorDetails(Doctor doctor)
    {
        System.out.println("Nome: " + doctor.getName());
        System.out.println("CPF: " + doctor.getCpf());
        System.out.println("Data de nascimento: " + doctor.getBirthDate());
        System.out.println("Especialidade: " + doctor.getSpecialty());
    }
}
