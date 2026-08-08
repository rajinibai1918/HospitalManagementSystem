import java.util.*;

class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    @Override
    public String toString() {
        return "Patient ID: " + id + ", Name: " + name + ", Age: " + age + ", Disease: " + disease;
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Doctor ID: " + id + ", Name: " + name + ", Specialization: " + specialization;
    }
}

class Appointment {
    int id;
    Patient patient;
    Doctor doctor;
    String date;

    Appointment(int id, Patient patient, Doctor doctor, String date) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    @Override
    public String toString() {
        return "Appointment ID: " + id + ", Patient: " + patient.name + ", Doctor: " + doctor.name + ", Date: " + date;
    }
}

public class HospitalManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Patient> patients = new ArrayList<>();
    static List<Doctor> doctors = new ArrayList<>();
    static List<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Patients");
            System.out.println("5. View Doctors");
            System.out.println("6. View Appointments");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> addDoctor();
                case 3 -> bookAppointment();
                case 4 -> viewPatients();
                case 5 -> viewDoctors();
                case 6 -> viewAppointments();
                case 7 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        patients.add(new Patient(id, name, age, disease));
        System.out.println("Patient added successfully!");
    }

    static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        doctors.add(new Doctor(id, name, specialization));
        System.out.println("Doctor added successfully!");
    }

    static void bookAppointment() {
        if (patients.isEmpty() || doctors.isEmpty()) {
            System.out.println("Add patients and doctors first!");
            return;
        }

        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Choose Patient ID: ");
        for (Patient p : patients) {
            System.out.println(p.id + " - " + p.name);
        }
        int pid = sc.nextInt();
        sc.nextLine();
        Patient patient = patients.stream().filter(p -> p.id == pid).findFirst().orElse(null);

        System.out.println("Choose Doctor ID: ");
        for (Doctor d : doctors) {
            System.out.println(d.id + " - " + d.name);
        }
        int did = sc.nextInt();
        sc.nextLine();
        Doctor doctor = doctors.stream().filter(d -> d.id == did).findFirst().orElse(null);

        System.out.print("Enter Appointment Date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        appointments.add(new Appointment(id, patient, doctor, date));
        System.out.println("Appointment booked successfully!");
    }

    static void viewPatients() {
        System.out.println("\n--- Patients ---");
        patients.forEach(System.out::println);
    }

    static void viewDoctors() {
        System.out.println("\n--- Doctors ---");
        doctors.forEach(System.out::println);
    }

    static void viewAppointments() {
        System.out.println("\n--- Appointments ---");
        appointments.forEach(System.out::println);
    }
}
