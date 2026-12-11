package com.clinic.configuration;

import com.clinic.navigation.NavigationController;
import com.clinic.view.AppointmentView;
import com.clinic.view.DoctorView;
import com.clinic.view.PatientView;

public abstract class MenuOption {
    private final String description;
    private final int optionCode;

    public MenuOption(String description, int optionCode)
    {
        this.description = description;
        this.optionCode = optionCode;
    }

    public String showDescription() { return description; }

    public int getOptionCode() { return optionCode; }

    public abstract void executeOption();
}

abstract class SubmenuOption extends MenuOption
{
    private final NavigationController navigator;
    private final Menu submenu;

    SubmenuOption(String description, int optionCode, NavigationController navigator, Menu submenu)
    {
        super(description, optionCode);
        this.navigator = navigator;
        this.submenu = submenu;
    }

    public void executeOption() { navigator.navigateTo(submenu); }
}

abstract class DoctorMenuOption extends MenuOption
{
    protected DoctorView doctorView;

    DoctorMenuOption(String description, int optionCode, DoctorView doctorView)
    {
        super(description, optionCode);
        this.doctorView = doctorView;
    }
}

abstract class PatientMenuOption extends MenuOption
{
    protected PatientView patientView;

    PatientMenuOption(String description, int optionCode, PatientView patientView)
    {
        super(description, optionCode);
        this.patientView = patientView;
    }
}

abstract class AppointmentMenuOption extends MenuOption
{
    protected AppointmentView appointmentView;

    AppointmentMenuOption(String description, int optionCode, AppointmentView appointmentView)
    {
        super(description, optionCode);
        this.appointmentView = appointmentView;
    }
}

class PatientSubmenuOption extends SubmenuOption
{
    public PatientSubmenuOption(NavigationController navigator, Menu patientMenu)
    {
        super("Paciente - 1", 1, navigator, patientMenu);
    }
}

class DoctorSubmenuOption extends SubmenuOption
{
    public DoctorSubmenuOption(NavigationController navigator, Menu doctorMenu)
    {
        super("Médico - 2", 2, navigator, doctorMenu);
    }
}

class AppointmentSubmenuOption extends SubmenuOption
{
    public AppointmentSubmenuOption(NavigationController navigator, Menu appointmentMenu)
    {
        super("Consultas - 3", 3, navigator, appointmentMenu);
    }
}

class ExitProgramOption extends MenuOption
{
    private final NavigationController navigator;

    public ExitProgramOption(NavigationController navigator)
    {
        super("Sair - 100", 100);
        this.navigator = navigator;
    }

    public void executeOption()
    {
        navigator.quitProgram();
    }
}

class RegisterDoctorOption extends DoctorMenuOption
{
    public RegisterDoctorOption(DoctorView doctorView)
    {
        super("Registrar Médico - 1", 1, doctorView);
    }

    public void executeOption()
    {
        doctorView.registerDoctor();
    }
}

class ListDoctorOption extends DoctorMenuOption
{
    public ListDoctorOption(DoctorView doctorView)
    {
        super("Listar Médicos - 2", 2, doctorView);
    }

    public void executeOption()
    {
        doctorView.listDoctors();
    }
}

class SearchDoctorOption extends DoctorMenuOption
{
    public SearchDoctorOption(DoctorView doctorView)
    {
        super("Procurar Médico - 3", 3, doctorView);
    }

    public void executeOption()
    {
        doctorView.searchDoctor();
    }
}

class DeleteDoctorOption extends DoctorMenuOption
{
    public DeleteDoctorOption(DoctorView doctorView)
    {
        super("Deletar Médico - 4", 4, doctorView);
    }

    public void executeOption()
    {
        doctorView.deleteDoctor();
    }
}

class RegisterPatientOption extends PatientMenuOption
{
    public RegisterPatientOption(PatientView patientView)
    {
        super("Registrar Paciente - 1", 1, patientView);
    }

    public void executeOption()
    {
        patientView.registerPatient();
    }
}

class ListPatientOption extends PatientMenuOption
{
    public ListPatientOption(PatientView patientView)
    {
        super("Listar Paciente - 2", 2, patientView);
    }

    public void executeOption()
    {
        patientView.listPatients();
    }
}

class SearchPatientOption extends PatientMenuOption
{
    public SearchPatientOption(PatientView patientView)
    {
        super("Procurar Paciente - 3", 3, patientView);
    }

    public void executeOption()
    {
        patientView.searchPatient();
    }
}

class DeletePatientOption extends PatientMenuOption
{
    public DeletePatientOption(PatientView patientView)
    {
        super("Deletar Paciente - 4", 4, patientView);
    }

    public void executeOption()
    {
        patientView.deletePatient();
    }
}

class ScheduleAppointmentOption extends AppointmentMenuOption
{
    ScheduleAppointmentOption(AppointmentView appointmentView)
    {
        super("Agendar Consulta - 1", 1, appointmentView);
    }

    public void executeOption()
    {
        appointmentView.scheduleAppointment();
    }
}

class ListAppointmentOption extends AppointmentMenuOption
{
    ListAppointmentOption(AppointmentView appointmentView)
    {
        super("Listar Consultas - 2", 2, appointmentView);
    }

    public void executeOption() {
        appointmentView.listAppointments();
    }
}

class ReturnOption extends MenuOption
{
    private final NavigationController navigator;

    public ReturnOption(NavigationController navigator)
    {
        super("Voltar - 100", 100);
        this.navigator = navigator;
    }

    public void executeOption()
    {
        navigator.goBack();
    }
}
