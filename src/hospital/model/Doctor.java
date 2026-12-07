package hospital.model;

import hospital.interfaces.Payable;
import hospital.interfaces.Reportable;
import java.util.ArrayList;
import java.util.List;

/**
 * Doctor class - extends Person, implements Payable and Reportable
 * Demonstrates: Multiple interface implementation, Inheritance, Polymorphism
 * Syllabus Topics: Interfaces, Inheritance, Collections
 */
public class Doctor extends Person implements Payable, Reportable {
    private static final long serialVersionUID = 1002L;

    private String specialization;
    private String qualification;
    private int experienceYears;
    private double baseSalary;
    private String schedule;
    private List<String> assignedPatientIds;
    private boolean isAvailable;
    private String consultationFee;

    public enum Specialization {
        GENERAL, CARDIOLOGY, NEUROLOGY, ORTHOPEDICS, PEDIATRICS,
        DERMATOLOGY, ONCOLOGY, OPHTHALMOLOGY, ENT, RADIOLOGY
    }

    // Constructor
    public Doctor() {
        super();
        this.specialization = "General";
        this.qualification = "MBBS";
        this.experienceYears = 0;
        this.baseSalary = 50000.0;
        this.schedule = "9AM - 5PM";
        this.assignedPatientIds = new ArrayList<>();
        this.isAvailable = true;
        this.consultationFee = "500";
    }

    public Doctor(String id, String name, int age, String gender,
                  String contactNumber, String email, String address,
                  String specialization, String qualification,
                  int experienceYears, double baseSalary, String consultationFee) {
        super(id, name, age, gender, contactNumber, email, address);
        this.specialization = specialization;
        this.qualification = qualification;
        this.experienceYears = experienceYears;
        this.baseSalary = baseSalary;
        this.schedule = "9AM - 5PM";
        this.assignedPatientIds = new ArrayList<>();
        this.isAvailable = true;
        this.consultationFee = consultationFee;
    }

    // Implements Payable interface
    @Override
    public double calculateSalary() {
        // Salary increases with experience
        double experienceBonus = experienceYears * 2000.0;
        return baseSalary + experienceBonus;
    }

    @Override
    public double calculateTax() {
        return calculateSalary() * TAX_RATE;
    }

    @Override
    public String getPaymentDetails() {
        return String.format("Dr. %s | Base Salary: Rs.%.2f | Bonus: Rs.%.2f | Tax: Rs.%.2f | Net Pay: Rs.%.2f",
                getName(), baseSalary, (double)(experienceYears * 2000), calculateTax(), getNetPay());
    }

    // Implements Reportable interface
    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("============ DOCTOR REPORT ============\n");
        sb.append("Doctor ID     : ").append(getId()).append("\n");
        sb.append("Name          : Dr. ").append(getName()).append("\n");
        sb.append("Age           : ").append(getAge()).append("\n");
        sb.append("Gender        : ").append(getGender()).append("\n");
        sb.append("Qualification : ").append(qualification).append("\n");
        sb.append("Specialization: ").append(specialization).append("\n");
        sb.append("Experience    : ").append(experienceYears).append(" years\n");
        sb.append("Contact       : ").append(getContactNumber()).append("\n");
        sb.append("Email         : ").append(getEmail()).append("\n");
        sb.append("Schedule      : ").append(schedule).append("\n");
        sb.append("Consult Fee   : Rs.").append(consultationFee).append("\n");
        sb.append("Available     : ").append(isAvailable ? "Yes" : "No").append("\n");
        sb.append("Patients      : ").append(assignedPatientIds.size()).append("\n");
        sb.append("Monthly Salary: Rs.").append(String.format("%.2f", calculateSalary())).append("\n");
        sb.append("Net Pay       : Rs.").append(String.format("%.2f", getNetPay())).append("\n");
        sb.append("=======================================\n");
        return sb.toString();
    }

    @Override
    public void printReport() {
        System.out.println(generateReport());
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    @Override
    public String toFileString() {
        return getId() + "," + getName() + "," + getAge() + "," + getGender() + ","
             + getContactNumber() + "," + getEmail() + "," + getAddress() + ","
             + specialization + "," + qualification + "," + experienceYears + ","
             + baseSalary + "," + consultationFee + "," + isAvailable + "," + schedule;
    }

    public void assignPatient(String patientId) {
        if (!assignedPatientIds.contains(patientId)) {
            assignedPatientIds.add(patientId);
        }
    }

    public void removePatient(String patientId) {
        assignedPatientIds.remove(patientId);
    }

    // Getters and Setters
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public List<String> getAssignedPatientIds() { return assignedPatientIds; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public String getConsultationFee() { return consultationFee; }
    public void setConsultationFee(String consultationFee) { this.consultationFee = consultationFee; }

    @Override
    public String toString() {
        return super.toString() + " | Specialization: " + specialization
               + " | Experience: " + experienceYears + "yrs | Available: " + isAvailable;
    }
}
