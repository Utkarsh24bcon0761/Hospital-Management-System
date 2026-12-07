package hospital.model;

import java.io.Serializable;

/**
 * Appointment class - models a doctor-patient appointment.
 * Demonstrates: Encapsulation, Enum, toString, Serializable
 * Syllabus Topics: Classes and Objects, Encapsulation, Unit 4 Serialization
 */
public class Appointment implements Serializable {
    private static final long serialVersionUID = 1005L;

    private String appointmentId;
    private String patientId;
    private String doctorId;
    private String appointmentDate;
    private String appointmentTime;
    private String purpose;
    private AppointmentStatus status;
    private String notes;
    private double fee;

    public enum AppointmentStatus {
        SCHEDULED, COMPLETED, CANCELLED, NO_SHOW
    }

    public Appointment() {
        this.appointmentId = "";
        this.patientId = "";
        this.doctorId = "";
        this.appointmentDate = "";
        this.appointmentTime = "";
        this.purpose = "";
        this.status = AppointmentStatus.SCHEDULED;
        this.notes = "None";
        this.fee = 0.0;
    }

    public Appointment(String appointmentId, String patientId, String doctorId,
                       String appointmentDate, String appointmentTime, String purpose, double fee) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.purpose = purpose;
        this.status = AppointmentStatus.SCHEDULED;
        this.notes = "None";
        this.fee = fee;
    }

    public String toFileString() {
        return appointmentId + "," + patientId + "," + doctorId + ","
             + appointmentDate + "," + appointmentTime + "," + purpose + ","
             + status.name() + "," + fee + "," + notes.replace(",", ";");
    }

    // Getters and Setters
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }

    public String getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    @Override
    public String toString() {
        return "Appointment[" + appointmentId + "] Patient: " + patientId
             + " | Doctor: " + doctorId + " | Date: " + appointmentDate
             + " @ " + appointmentTime + " | " + purpose
             + " | Status: " + status.name() + " | Fee: Rs." + fee;
    }
}
