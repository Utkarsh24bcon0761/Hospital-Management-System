package hospital.exception;

/**
 * Exception thrown when a doctor is not found.
 * Syllabus Topic: Exception Handling, User-defined Exceptions
 */
public class DoctorNotFoundException extends HospitalException {
    private String doctorId;

    public DoctorNotFoundException(String doctorId) {
        super("Doctor with ID '" + doctorId + "' not found in the system.", "DOC_404");
        this.doctorId = doctorId;
    }

    public String getDoctorId() {
        return doctorId;
    }
}
