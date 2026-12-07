package hospital.io;

import hospital.model.Patient;
import hospital.model.Doctor;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * HospitalIOManager - Demonstrates Syllabus Unit 4:
 * "Input streams, Output streams, Object serialization, De serialization,
 * Sample programs on IO files, Filter and pipe streams"
 */
public class HospitalIOManager {
    private static final String BINARY_FILE = "data/patients_serialized.dat";
    private static final String RAW_BYTES_FILE = "data/hospital_log.bin";
    private static final String REPORT_FILE = "data/hospital_summary.txt";

    // =========================================================================
    // 1. OBJECT SERIALIZATION (Saving objects to byte stream)
    // =========================================================================
    public static void serializePatients(List<Patient> patients, String filePath) {
        File file = new File(filePath != null ? filePath : BINARY_FILE);
        file.getParentFile().mkdirs();

        // ObjectOutputStream wrapping FileOutputStream (Byte Output Stream)
        try (FileOutputStream fos = new FileOutputStream(file);
             BufferedOutputStream bos = new BufferedOutputStream(fos); // Filter stream
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {

            oos.writeObject(patients);
            System.out.println("[SUCCESS] Object Serialization: " + patients.size()
                    + " patient objects serialized to " + file.getPath());

        } catch (IOException e) {
            System.err.println("[ERROR] Serialization failed: " + e.getMessage());
        }
    }

    // =========================================================================
    // 2. OBJECT DE-SERIALIZATION (Reconstructing objects from byte stream)
    // =========================================================================
    @SuppressWarnings("unchecked")
    public static List<Patient> deserializePatients(String filePath) {
        File file = new File(filePath != null ? filePath : BINARY_FILE);
        if (!file.exists()) {
            System.out.println("[INFO] Serialized file not found: " + file.getPath());
            return new ArrayList<>();
        }

        // ObjectInputStream wrapping FileInputStream (Byte Input Stream)
        try (FileInputStream fis = new FileInputStream(file);
             BufferedInputStream bis = new BufferedInputStream(fis); // Filter stream
             ObjectInputStream ois = new ObjectInputStream(bis)) {

            List<Patient> patients = (List<Patient>) ois.readObject();
            System.out.println("[SUCCESS] Object De-serialization: " + patients.size()
                    + " patient objects restored from " + file.getPath());
            return patients;

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[ERROR] De-serialization failed: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // =========================================================================
    // 3. BYTE STREAMS: FileInputStream & FileOutputStream with Data Streams
    // =========================================================================
    public static void writePrimitiveTelemetry(int patientCode, double heartRate, double oxygenLevel, boolean alert) {
        File file = new File(RAW_BYTES_FILE);
        file.getParentFile().mkdirs();

        // DataOutputStream demonstrates binary primitive writing via FilterOutputStream
        try (FileOutputStream fos = new FileOutputStream(file);
             BufferedOutputStream bos = new BufferedOutputStream(fos);
             DataOutputStream dos = new DataOutputStream(bos)) {

            dos.writeInt(patientCode);
            dos.writeDouble(heartRate);
            dos.writeDouble(oxygenLevel);
            dos.writeBoolean(alert);
            System.out.println("[SUCCESS] Raw Byte Output Stream: Binary telemetry logged.");

        } catch (IOException e) {
            System.err.println("[ERROR] Byte output stream error: " + e.getMessage());
        }
    }

    public static void readPrimitiveTelemetry() {
        File file = new File(RAW_BYTES_FILE);
        if (!file.exists()) return;

        // DataInputStream demonstrates binary primitive reading via FilterInputStream
        try (FileInputStream fis = new FileInputStream(file);
             BufferedInputStream bis = new BufferedInputStream(fis);
             DataInputStream dis = new DataInputStream(bis)) {

            int code = dis.readInt();
            double hr = dis.readDouble();
            double o2 = dis.readDouble();
            boolean alert = dis.readBoolean();

            System.out.println("\n--- Binary Stream Read (DataInputStream) ---");
            System.out.println("Patient Code : " + code);
            System.out.println("Heart Rate   : " + hr + " bpm");
            System.out.println("Oxygen (SpO2): " + o2 + " %");
            System.out.println("Critical Flag: " + (alert ? "YES - ALERT!" : "NORMAL"));

        } catch (IOException e) {
            System.err.println("[ERROR] Byte input stream error: " + e.getMessage());
        }
    }

    // =========================================================================
    // 4. CHARACTER STREAMS & PRINT WRITER: Sample program on IO files
    // =========================================================================
    public static void exportHospitalReport(String reportContent) {
        File file = new File(REPORT_FILE);
        file.getParentFile().mkdirs();

        // PrintWriter and FileWriter (Character Output Stream)
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
            writer.println("=================================================");
            writer.println("     CITY HOSPITAL ANNUAL AUDIT & SUMMARY        ");
            writer.println("=================================================");
            writer.println(reportContent);
            writer.println("--- End of Report [Generated via Character Stream IO] ---");
            System.out.println("[SUCCESS] Character Stream IO: Report written to " + file.getPath());
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to export report: " + e.getMessage());
        }
    }

    // Custom FilterOutputStream example (demonstrates Filter stream concept)
    public static class UpperCaseFilterOutputStream extends FilterOutputStream {
        public UpperCaseFilterOutputStream(OutputStream out) {
            super(out);
        }

        @Override
        public void write(int b) throws IOException {
            // Converts characters to uppercase as they pass through stream
            super.write(Character.toUpperCase(b));
        }
    }

    public static void demonstrateFilterStream() {
        System.out.println("\n--- Demonstrating FilterOutputStream (Upper-Casing Stream) ---");
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (UpperCaseFilterOutputStream ucos = new UpperCaseFilterOutputStream(baos)) {
            String sample = "City Hospital Emergency Department - Code Blue Active";
            ucos.write(sample.getBytes());
            ucos.flush();
            System.out.println("Original: " + sample);
            System.out.println("Filtered: " + baos.toString());
        } catch (IOException e) {
            System.err.println("[ERROR] Filter stream error: " + e.getMessage());
        }
    }
}
