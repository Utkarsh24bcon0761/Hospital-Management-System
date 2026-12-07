package hospital.exception;

/**
 * Base custom exception for the hospital system.
 * Demonstrates: Custom Exception, inheritance from Exception
 * Syllabus Topic: Exception Handling, User-defined Exceptions
 */
public class HospitalException extends Exception {
    private String errorCode;

    public HospitalException(String message) {
        super(message);
        this.errorCode = "HOSP_001";
    }

    public HospitalException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public HospitalException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "HOSP_001";
    }

    public String getErrorCode() {
        return errorCode;
    }

    @Override
    public String toString() {
        return "[" + errorCode + "] " + getMessage();
    }
}
