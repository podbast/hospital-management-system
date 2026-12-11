import com.clinic.configuration.MenuConfiguration;
import com.clinic.navigation.NavigationController;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.DoctorRepository;
import com.clinic.repository.PatientRepository;
import com.clinic.service.AppointmentService;
import com.clinic.service.DoctorService;
import com.clinic.service.PatientService;
import com.clinic.view.AppointmentView;
import com.clinic.view.DoctorView;
import com.clinic.view.PatientView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PatientRepository patientRepository = new PatientRepository();
        DoctorRepository doctorRepository = new DoctorRepository();
        AppointmentRepository appointmentRepository = new AppointmentRepository();

        PatientService patientService = new PatientService(patientRepository);
        DoctorService doctorService = new DoctorService(doctorRepository);
        AppointmentService appointmentService = new AppointmentService(appointmentRepository);

        AppointmentView appointmentView = new AppointmentView(
                scanner,
                patientService,
                doctorService,
                appointmentService
        );
        DoctorView doctorView = new DoctorView(scanner, doctorService);
        PatientView patientView = new PatientView(scanner, patientService);

        MenuConfiguration menuConfiguration = new MenuConfiguration(
                patientView,
                doctorView,
                appointmentView
        );

        NavigationController navigation = new NavigationController(
                scanner,
                menuConfiguration
        );

        navigation.start();
    }
}
