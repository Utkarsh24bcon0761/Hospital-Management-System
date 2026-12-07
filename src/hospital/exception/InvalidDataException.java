package hospital.exception;

/**
 * Exception thrown when invalid data is provided.
 * Syllabus Topic: Exception Handling, User-defined Exceptions
 */
public class InvalidDataException extends HospitalException {
    private String fieldName;

    public InvalidDataException(String fieldName, String message) {
        super("Invalid data for field '" + fieldName + "': " + message, "DATA_400");
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}
