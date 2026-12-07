package hospital.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * MedicalRecord - stores diagnosis, prescriptions, test results.
 * Demonstrates: ArrayList, String manipulation, encapsulation, Serializable
 * Syllabus Topics: Collections, String Handling, Unit 4 Serialization
 */
public class MedicalRecord implements Serializable {
    private static final long serialVersionUID = 1006L;

    private String recordId;
    private String patientId;
    private String doctorId;
    private String recordDate;
    private String diagnosis;
    private List<String> symptoms;
    private List<String> prescriptions;
    private List<String> labTests;
    private String treatmentPlan;
    private String followUpDate;

    public MedicalRecord() {
        this.recordId = "";
        this.patientId = "";
        this.doctorId = "";
        this.recordDate = "";
        this.diagnosis = "";
        this.treatmentPlan = "";
        this.followUpDate = "";
        this.symptoms = new ArrayList<>();
        this.prescriptions = new ArrayList<>();
        this.labTests = new ArrayList<>();
    }

    public MedicalRecord(String recordId, String patientId, String doctorId,
                         String recordDate, String diagnosis, String treatmentPlan) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.recordDate = recordDate;
        this.diagnosis = diagnosis;
        this.treatmentPlan = treatmentPlan;
        this.symptoms = new ArrayList<>();
        this.prescriptions = new ArrayList<>();
        this.labTests = new ArrayList<>();
        this.followUpDate = "";
    }

    public void addSymptom(String symptom) { symptoms.add(symptom); }
    public void addPrescription(String prescription) { prescriptions.add(prescription); }
    public void addLabTest(String test) { labTests.add(test); }

    public String toFileString() {
        return recordId + "|" + patientId + "|" + doctorId + "|" + recordDate + "|"
             + diagnosis + "|" + (symptoms.isEmpty() ? "NONE" : String.join(";", symptoms)) + "|"
             + (prescriptions.isEmpty() ? "NONE" : String.join(";", prescriptions)) + "|"
             + (labTests.isEmpty() ? "NONE" : String.join(";", labTests)) + "|"
             + treatmentPlan + "|" + (followUpDate.isEmpty() ? "NONE" : followUpDate);
    }

    // Getters and Setters
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getRecordDate() { return recordDate; }
    public void setRecordDate(String recordDate) { this.recordDate = recordDate; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public List<String> getSymptoms() { return symptoms; }
    public List<String> getPrescriptions() { return prescriptions; }
    public List<String> getLabTests() { return labTests; }

    public String getTreatmentPlan() { return treatmentPlan; }
    public void setTreatmentPlan(String treatmentPlan) { this.treatmentPlan = treatmentPlan; }

    public String getFollowUpDate() { return followUpDate; }
    public void setFollowUpDate(String followUpDate) { this.followUpDate = followUpDate; }

    @Override
    public String toString() {
        return "Record[" + recordId + "] Patient: " + patientId
             + " | Doctor: " + doctorId + " | Date: " + recordDate
             + " | Diagnosis: " + diagnosis;
    }
}
