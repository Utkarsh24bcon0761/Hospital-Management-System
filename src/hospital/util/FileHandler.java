package hospital.util;

import hospital.model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * FileHandler - handles reading/writing data to files.
 * Demonstrates: File I/O (BufferedReader, BufferedWriter, FileReader, FileWriter)
 * Syllabus Topics: File Handling in Java
 */
public class FileHandler {

    // Static method: writes a list of strings to a file
    public static void writeLines(String filePath, List<String> lines) {
        // try-with-resources - auto-closes the writer
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("[INFO] Data saved to: " + filePath);
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to write file: " + filePath + " | " + e.getMessage());
        }
    }

    // Static method: reads all lines from a file
    public static List<String> readLines(String filePath) {
        List<String> lines = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("[INFO] Data file not found, starting fresh: " + filePath);
            return lines;
        }
        // try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to read file: " + filePath + " | " + e.getMessage());
        }
        return lines;
    }

    // Append a single line to a file
    public static void appendLine(String filePath, String line) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to append to file: " + e.getMessage());
        }
    }

    // Ensure a directory exists
    public static void ensureDirectoryExists(String dirPath) {
        File dir = new File(dirPath);
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("[INFO] Created directory: " + dirPath);
            }
        }
    }

    // Parse Patient from CSV line
    public static Patient parsePatient(String line) {
        try {
            String[] parts = line.split(",", -1);
            if (parts.length < 14) return null;
            Patient p = new Patient();
            p.setId(parts[0]);
            p.setName(parts[1]);
            p.setAge(Integer.parseInt(parts[2]));
            p.setGender(parts[3]);
            p.setContactNumber(parts[4]);
            p.setEmail(parts[5]);
            p.setAddress(parts[6]);
            p.setBloodGroup(parts[7]);
            p.setAdmissionDate(parts[8]);
            p.setDischargeDate(parts[9]);
            p.setRoomNumber(parts[10].equals("-1") ? -1 : Integer.parseInt(parts[10]));
            p.setAssignedDoctorId(parts[11]);
            p.setStatus(Patient.PatientStatus.valueOf(parts[12]));
            p.setTotalBill(Double.parseDouble(parts[13]));
            return p;
        } catch (Exception e) {
            System.err.println("[WARN] Could not parse patient line: " + e.getMessage());
            return null;
        }
    }

    // Parse Doctor from CSV line
    public static Doctor parseDoctor(String line) {
        try {
            String[] parts = line.split(",", -1);
            if (parts.length < 14) return null;
            Doctor d = new Doctor();
            d.setId(parts[0]);
            d.setName(parts[1]);
            d.setAge(Integer.parseInt(parts[2]));
            d.setGender(parts[3]);
            d.setContactNumber(parts[4]);
            d.setEmail(parts[5]);
            d.setAddress(parts[6]);
            d.setSpecialization(parts[7]);
            d.setQualification(parts[8]);
            d.setExperienceYears(Integer.parseInt(parts[9]));
            d.setBaseSalary(Double.parseDouble(parts[10]));
            d.setConsultationFee(parts[11]);
            d.setAvailable(Boolean.parseBoolean(parts[12]));
            d.setSchedule(parts[13]);
            return d;
        } catch (Exception e) {
            System.err.println("[WARN] Could not parse doctor line: " + e.getMessage());
            return null;
        }
    }

    // Parse Appointment from CSV line
    public static Appointment parseAppointment(String line) {
        try {
            String[] parts = line.split(",", -1);
            if (parts.length < 9) return null;
            Appointment a = new Appointment();
            a.setAppointmentId(parts[0]);
            a.setPatientId(parts[1]);
            a.setDoctorId(parts[2]);
            a.setAppointmentDate(parts[3]);
            a.setAppointmentTime(parts[4]);
            a.setPurpose(parts[5]);
            a.setStatus(Appointment.AppointmentStatus.valueOf(parts[6]));
            a.setFee(Double.parseDouble(parts[7]));
            a.setNotes(parts[8]);
            return a;
        } catch (Exception e) {
            System.err.println("[WARN] Could not parse appointment line: " + e.getMessage());
            return null;
        }
    }

    // Parse Room from CSV line
    public static Room parseRoom(String line) {
        try {
            String[] parts = line.split(",", -1);
            if (parts.length < 6) return null;
            Room r = new Room();
            r.setRoomNumber(Integer.parseInt(parts[0]));
            r.setType(Room.RoomType.valueOf(parts[1]));
            r.setStatus(Room.RoomStatus.valueOf(parts[2]));
            r.setDailyCharge(Double.parseDouble(parts[3]));
            r.setAssignedPatientId(parts[4]);
            r.setFloorNumber(Integer.parseInt(parts[5]));
            return r;
        } catch (Exception e) {
            System.err.println("[WARN] Could not parse room line: " + e.getMessage());
            return null;
        }
    }
}
