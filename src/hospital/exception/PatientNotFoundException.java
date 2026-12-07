package hospital.exception;

/**
 * Exception thrown when a patient is not found.
 * Demonstrates: Exception hierarchy, chained exceptions
 * Syllabus Topic: Exception Handling, User-defined Exceptions
 */
public class PatientNotFoundException extends HospitalException {
    private String patientId;

    public PatientNotFoundException(String patientId) {
        super("Patient with ID '" + patientId + "' not found in the system.", "PAT_404");
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }
}
