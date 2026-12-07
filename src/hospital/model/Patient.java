package hospital.model;

import hospital.interfaces.Reportable;
import java.util.ArrayList;
import java.util.List;

/**
 * Patient class - extends Person, implements Reportable
 * Demonstrates: Inheritance, Polymorphism, Method Overriding, ArrayList, Enum-like behavior
 * Syllabus Topics: Inheritance, Polymorphism, Collections
 */
public class Patient extends Person implements Reportable {
    private static final long serialVersionUID = 1001L;

    // Additional fields specific to Patient
    private String bloodGroup;
    private String admissionDate;
    private String dischargeDate;
    private int roomNumber;
    private String assignedDoctorId;
    private PatientStatus status;
    private List<String> medicalHistory; // ArrayList usage
    private double totalBill;

    // Enum for Patient Status
    public enum PatientStatus {
        ADMITTED, DISCHARGED, OUTPATIENT, CRITICAL
    }

    // Default constructor
    public Patient() {
        super();
        this.bloodGroup = "Unknown";
        this.admissionDate = "";
        this.dischargeDate = "";
        this.roomNumber = -1;
        this.assignedDoctorId = "";
        this.status = PatientStatus.OUTPATIENT;
        this.medicalHistory = new ArrayList<>();
        this.totalBill = 0.0;
    }

    // Parameterized constructor
    public Patient(String id, String name, int age, String gender,
                   String contactNumber, String email, String address,
                   String bloodGroup, String admissionDate, String assignedDoctorId) {
        super(id, name, age, gender, contactNumber, email, address);
        this.bloodGroup = bloodGroup;
        this.admissionDate = admissionDate;
        this.dischargeDate = "";
        this.roomNumber = -1;
        this.assignedDoctorId = assignedDoctorId;
        this.status = PatientStatus.ADMITTED;
        this.medicalHistory = new ArrayList<>();
        this.totalBill = 0.0;
    }

    // Method Overriding
    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public String toFileString() {
        return getId() + "," + getName() + "," + getAge() + "," + getGender() + ","
             + getContactNumber() + "," + getEmail() + "," + getAddress() + ","
             + bloodGroup + "," + admissionDate + "," + dischargeDate + ","
             + roomNumber + "," + assignedDoctorId + "," + status.name() + "," + totalBill;
    }

    // Implements Reportable interface
    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("============ PATIENT REPORT ============\n");
        sb.append("Patient ID    : ").append(getId()).append("\n");
        sb.append("Name          : ").append(getName()).append("\n");
        sb.append("Age           : ").append(getAge()).append("\n");
        sb.append("Gender        : ").append(getGender()).append("\n");
        sb.append("Blood Group   : ").append(bloodGroup).append("\n");
        sb.append("Contact       : ").append(getContactNumber()).append("\n");
        sb.append("Email         : ").append(getEmail()).append("\n");
        sb.append("Address       : ").append(getAddress()).append("\n");
        sb.append("Status        : ").append(status.name()).append("\n");
        sb.append("Admission Date: ").append(admissionDate).append("\n");
        sb.append("Discharge Date: ").append(dischargeDate.isEmpty() ? "Still Admitted" : dischargeDate).append("\n");
        sb.append("Room Number   : ").append(roomNumber == -1 ? "Not Assigned" : String.valueOf(roomNumber)).append("\n");
        sb.append("Doctor ID     : ").append(assignedDoctorId.isEmpty() ? "Not Assigned" : assignedDoctorId).append("\n");
        sb.append("Total Bill    : Rs. ").append(String.format("%.2f", totalBill)).append("\n");
        sb.append("Medical Hist  : ").append(medicalHistory.isEmpty() ? "None" : String.join(", ", medicalHistory)).append("\n");
        sb.append("========================================\n");
        return sb.toString();
    }

    @Override
    public void printReport() {
        System.out.println(generateReport());
    }

    // Additional methods
    public void addMedicalHistory(String condition) {
        this.medicalHistory.add(condition);
    }

    public void addToBill(double amount) {
        this.totalBill += amount;
    }

    // Getters and Setters
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(String admissionDate) { this.admissionDate = admissionDate; }

    public String getDischargeDate() { return dischargeDate; }
    public void setDischargeDate(String dischargeDate) { this.dischargeDate = dischargeDate; }

    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }

    public String getAssignedDoctorId() { return assignedDoctorId; }
    public void setAssignedDoctorId(String assignedDoctorId) { this.assignedDoctorId = assignedDoctorId; }

    public PatientStatus getStatus() { return status; }
    public void setStatus(PatientStatus status) { this.status = status; }

    public List<String> getMedicalHistory() { return medicalHistory; }
    public double getTotalBill() { return totalBill; }
    public void setTotalBill(double totalBill) { this.totalBill = totalBill; }

    @Override
    public String toString() {
        return super.toString() + " | Blood: " + bloodGroup + " | Status: " + status.name()
               + " | Room: " + (roomNumber == -1 ? "N/A" : roomNumber)
               + " | Bill: Rs." + String.format("%.2f", totalBill);
    }
}
