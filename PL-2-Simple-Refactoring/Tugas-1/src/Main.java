// Class Doctor setelah refactoring
class Doctor {
    private static final double BONUS_RATE = 0.08;
    private String name;
    private int id;
    private double salary;
    private String specialization;

    public Doctor(String name, int id, double salary, String specialization) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.specialization = specialization;
    }

    // 1. Encapsulate Field: Tambahkan getter untuk name
    public String getName() {
        return name;
    }

    // 2. Extract Method: Pisahkan logika bonus ke method calculateBonus
    private double calculateBonus() {
        return salary * BONUS_RATE;
    }

    // 3. Inline Variable: Hilangkan variabel sementara "bonus"
    public void applyBonus() {
        salary += calculateBonus();
        System.out.println("Bonus applied! New Salary: " + salary);
    }

    public void printDoctorDetails() {
        System.out.println("Doctor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }

    public void updateSpecialization(String newSpecialization) {
        specialization = newSpecialization;
        System.out.println("Specialization updated to: " + specialization);
    }
}

// Class Patient tetap, tapi menyesuaikan getter Doctor
class Patient {
    private String name;
    private int recordNumber;
    private Doctor doctor;
    private String disease;

    public Patient(String name, int recordNumber, Doctor doctor, String disease) {
        this.name = name;
        this.recordNumber = recordNumber;
        this.doctor = doctor;
        this.disease = disease;
    }

    public void printPatientDetails() {
        System.out.println("Patient Name: " + name);
        System.out.println("Record Number: " + recordNumber);
        System.out.println("Disease: " + disease);
        System.out.println("Doctor in Charge: " + doctor.getName());
    }

    public void updateDisease(String newDisease) {
        disease = newDisease;
        System.out.println("Disease updated to: " + disease);
    }
}

// 4 & 5. Buat class baru "Main" dan pindahkan method main (Move Members)
public class Main {
    public static void main(String[] args) {
        Doctor doctor = new Doctor("Dr. Sarah Levi", 2001, 12000, "Cardiology");
        Patient patient = new Patient("Micah Brent", 599, doctor, "Heart Disease");

        System.out.println("--- Doctor Details ---");
        doctor.printDoctorDetails();
        doctor.applyBonus();

        System.out.println("\n--- Patient Details ---");
        patient.printPatientDetails();
    }
}