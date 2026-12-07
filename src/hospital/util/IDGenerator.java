package hospital.util;

/**
 * IDGenerator - generates unique IDs using static members.
 * Demonstrates: Static methods, Static variables, String formatting
 * Syllabus Topics: Static Members, String Handling
 */
public class IDGenerator {
    // Static fields - shared across all instances
    private static int patientCounter = 1000;
    private static int doctorCounter  = 100;
    private static int nurseCounter   = 200;
    private static int appointmentCounter = 5000;
    private static int billCounter    = 7000;
    private static int recordCounter  = 3000;

    // Private constructor - utility class, should not be instantiated
    private IDGenerator() {}

    // Static methods
    public static String generatePatientId() {
        return "PAT" + String.format("%04d", ++patientCounter);
    }

    public static String generateDoctorId() {
        return "DOC" + String.format("%03d", ++doctorCounter);
    }

    public static String generateNurseId() {
        return "NRS" + String.format("%03d", ++nurseCounter);
    }

    public static String generateAppointmentId() {
        return "APT" + String.format("%05d", ++appointmentCounter);
    }

    public static String generateBillId() {
        return "BILL" + String.format("%05d", ++billCounter);
    }

    public static String generateRecordId() {
        return "REC" + String.format("%05d", ++recordCounter);
    }

    // Set counters (used when loading from files)
    public static void setPatientCounter(int count) { patientCounter = count; }
    public static void setDoctorCounter(int count)  { doctorCounter = count; }
    public static void setNurseCounter(int count)   { nurseCounter = count; }
    public static void setAppointmentCounter(int count) { appointmentCounter = count; }
    public static void setBillCounter(int count)    { billCounter = count; }
    public static void setRecordCounter(int count)  { recordCounter = count; }

    public static int getPatientCounter()     { return patientCounter; }
    public static int getDoctorCounter()      { return doctorCounter; }
    public static int getNurseCounter()       { return nurseCounter; }
    public static int getAppointmentCounter() { return appointmentCounter; }
}
