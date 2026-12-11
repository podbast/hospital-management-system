package com.clinic.configuration;

import com.clinic.navigation.NavigationController;
import com.clinic.view.AppointmentView;
import com.clinic.view.DoctorView;
import com.clinic.view.PatientView;

public class MenuConfiguration {

    private NavigationController navigator;
    private final PatientView patientView;
    private final DoctorView doctorView;
    private final AppointmentView appointmentView;

    public MenuConfiguration(
            PatientView patientView,
            DoctorView doctorView,
            AppointmentView appointmentView
    )
    {
        this.patientView = patientView;
        this.doctorView = doctorView;
        this.appointmentView = appointmentView;
    }

    public Menu createMainMenu(NavigationController navigator)
    {
        this.navigator = navigator;

        Menu mainMenu = new Menu();
        mainMenu.setTitle("Sistema de Gerenciamento Hospitalar");

        Menu patientMenu = createPatientMenu();
        PatientSubmenuOption patientSubmenuOption = new PatientSubmenuOption(navigator, patientMenu);
        mainMenu.addOption(patientSubmenuOption);

        Menu doctorMenu = createDoctorMenu();
        DoctorSubmenuOption doctorSubmenuOption = new DoctorSubmenuOption(navigator, doctorMenu);
        mainMenu.addOption(doctorSubmenuOption);

        Menu appointmentMenu = createAppointmentMenu();
        AppointmentSubmenuOption appointmentSubmenuOption = new AppointmentSubmenuOption(navigator, appointmentMenu);
        mainMenu.addOption(appointmentSubmenuOption);

        mainMenu.addOption(new ExitProgramOption(navigator));

        return mainMenu;
    }

    public Menu createPatientMenu()
    {
        Menu patientMenu = new Menu();
        patientMenu.setTitle("Gerenciamento do Paciente");

        patientMenu.addOption(new RegisterPatientOption(patientView));
        patientMenu.addOption(new ListPatientOption(patientView));
        patientMenu.addOption(new SearchPatientOption(patientView));
        patientMenu.addOption(new DeletePatientOption(patientView));
        patientMenu.addOption(new ReturnOption(navigator));

        return patientMenu;
    }

    public Menu createDoctorMenu()
    {
        Menu doctorMenu = new Menu();
        doctorMenu.setTitle("Gerenciamento do Médico");

        doctorMenu.addOption(new RegisterDoctorOption(doctorView));
        doctorMenu.addOption(new ListDoctorOption(doctorView));
        doctorMenu.addOption(new SearchDoctorOption(doctorView));
        doctorMenu.addOption(new DeleteDoctorOption(doctorView));
        doctorMenu.addOption(new ReturnOption(navigator));

        return doctorMenu;
    }

    public Menu createAppointmentMenu()
    {
        Menu appointmentMenu = new Menu();
        appointmentMenu.setTitle("Gerenciamento de Consultas");

        appointmentMenu.addOption(new ScheduleAppointmentOption(appointmentView));
        appointmentMenu.addOption(new ListAppointmentOption(appointmentView));
        appointmentMenu.addOption(new ReturnOption(navigator));

        return appointmentMenu;
    }
}

