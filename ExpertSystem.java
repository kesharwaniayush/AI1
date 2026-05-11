import java.util.ArrayList;
import java.util.Scanner;

class Patient {

    String name;
    int age;
    String[] symptoms;
    String diagnosis;
    String doctor;
    String medicine;

    Patient(String name, int age, String[] symptoms) {
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
    }

    void displayInfo() {

        System.out.println("\nPatient Name : " + name);
        System.out.println("Age : " + age);

        System.out.print("Symptoms : ");
        for (String symptom : symptoms) {
            System.out.print(symptom + " ");
        }

        System.out.println("\nDiagnosis : " + diagnosis);
        System.out.println("Doctor : " + doctor);
        System.out.println("Medicine : " + medicine);
    }
}

class HospitalExpertSystem {

    ArrayList<Patient> patients = new ArrayList<>();

    void addPatient(Patient patient) {
        patients.add(patient);
        diagnosePatient(patient);
    }

    void diagnosePatient(Patient patient) {

        boolean fever = false;
        boolean cough = false;
        boolean fatigue = false;
        boolean headache = false;
        boolean stomachPain = false;

        for (String symptom : patient.symptoms) {

            symptom = symptom.toLowerCase().trim();

            if (symptom.contains("fever"))
                fever = true;

            if (symptom.contains("cough"))
                cough = true;

            if (symptom.contains("fatigue"))
                fatigue = true;

            if (symptom.contains("headache"))
                headache = true;

            if (symptom.contains("stomach"))
                stomachPain = true;
        }

        if (fever && cough && fatigue) {

            patient.diagnosis = "Flu";
            patient.doctor = "Dr. Sharma";
            patient.medicine = "Paracetamol";

        } 
        else if (fever && headache) {

            patient.diagnosis = "Viral Fever";
            patient.doctor = "Dr. Gupta";
            patient.medicine = "Ibuprofen";

        } 
        else if (stomachPain && fatigue) {

            patient.diagnosis = "Food Poisoning";
            patient.doctor = "Dr. Patel";
            patient.medicine = "Antacid";

        } 
        else if (cough && fatigue) {

            patient.diagnosis = "Common Cold";
            patient.doctor = "Dr. Singh";
            patient.medicine = "Cough Syrup";

        } 
        else if (fever) {

            patient.diagnosis = "Normal Fever";
            patient.doctor = "Dr. Sharma";
            patient.medicine = "Paracetamol";

        } 
        else if (cough) {

            patient.diagnosis = "Mild Cough";
            patient.doctor = "Dr. Singh";
            patient.medicine = "Cough Syrup";

        } 
        else if (headache) {

            patient.diagnosis = "Headache";
            patient.doctor = "Dr. Gupta";
            patient.medicine = "Pain Killer";

        } 
        else {

            patient.diagnosis = "Consult Specialist";
            patient.doctor = "Not Assigned";
            patient.medicine = "Not Prescribed";
        }
    }

    void displayAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No Patients Found");
            return;
        }

        for (Patient patient : patients) {
            patient.displayInfo();
        }
    }
}

public class ExpertSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalExpertSystem hospital = new HospitalExpertSystem();

        while (true) {

            System.out.println("\n===== Hospital Expert System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display Patients");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Symptoms: ");
                    String input = sc.nextLine();

                    String[] symptoms = input.split(",");

                    Patient p = new Patient(name, age, symptoms);

                    hospital.addPatient(p);

                    System.out.println("\nPatient Added Successfully!");
                    p.displayInfo();
                    break;

                case 2:
                    hospital.displayAllPatients();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}