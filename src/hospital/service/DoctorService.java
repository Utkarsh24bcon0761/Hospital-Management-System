package hospital.service;

import hospital.exception.*;
import hospital.interfaces.Manageable;
import hospital.model.Doctor;
import hospital.util.FileHandler;
import hospital.util.IDGenerator;

import java.util.*;

/**
 * DoctorService - handles all doctor-related operations.
 * Demonstrates: Manageable<Doctor>, HashMap, ArrayList, Exception handling,
 *               Control structures, Polymorphism
 * Syllabus Topics: Collections, Exception Handling, Interfaces, Packages
 */
public class DoctorService implements Manageable<Doctor> {
    private Map<String, Doctor> doctorMap;
    private List<Doctor> doctorList;
    private static final String DATA_FILE = "data/doctors.txt";

    public DoctorService() {
        this.doctorMap  = new HashMap<>();
        this.doctorList = new ArrayList<>();
        loadFromFile();
        if (doctorList.isEmpty()) {
            initializeDefaultDoctors();
        }
    }

    private void initializeDefaultDoctors() {
        Doctor d1 = new Doctor(IDGenerator.generateDoctorId(), "Rajesh Sharma", 45, "Male",
                "9876543210", "dr.rajesh@hospital.com", "Medical Enclave, Delhi",
                "CARDIOLOGY", "MD, DM (Cardiology)", 18, 120000.0, "800");
        Doctor d2 = new Doctor(IDGenerator.generateDoctorId(), "Sunita Patel", 40, "Female",
                "9876543211", "dr.sunita@hospital.com", "Civil Lines, Mumbai",
                "NEUROLOGY", "MBBS, MD, DM", 14, 110000.0, "900");
        Doctor d3 = new Doctor(IDGenerator.generateDoctorId(), "Amit Verma", 38, "Male",
                "9876543212", "dr.amit@hospital.com", "Sector 14, Gurgaon",
                "GENERAL", "MBBS, MD", 10, 80000.0, "500");
        Doctor d4 = new Doctor(IDGenerator.generateDoctorId(), "Priya Nair", 35, "Female",
                "9876543213", "dr.priya@hospital.com", "Koramangala, Bangalore",
                "PEDIATRICS", "MBBS, DCH", 8, 75000.0, "600");
        Doctor d5 = new Doctor(IDGenerator.generateDoctorId(), "Vikram Malhotra", 50, "Male",
                "9876543214", "dr.vikram@hospital.com", "Park Street, Kolkata",
                "ORTHOPEDICS", "MS (Ortho)", 22, 130000.0, "850");

        add(d1);
        add(d2);
        add(d3);
        add(d4);
        add(d5);
    }

    @Override
    public void add(Doctor doctor) {
        try {
            if (doctor.getName() == null || doctor.getName().trim().isEmpty()) {
                throw new InvalidDataException("name", "Doctor name cannot be empty");
            }
            if (doctorMap.containsKey(doctor.getId())) {
                throw new InvalidDataException("ID", "Doctor ID already exists: " + doctor.getId());
            }
            doctorMap.put(doctor.getId(), doctor);
            doctorList.add(doctor);
            System.out.println("[SUCCESS] Doctor added: Dr. " + doctor.getName() + " (ID: " + doctor.getId() + ")");
            saveToFile();
        } catch (InvalidDataException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public void remove(String doctorId) {
        try {
            Doctor doctor = findById(doctorId);
            if (doctor == null) throw new DoctorNotFoundException(doctorId);
            doctorMap.remove(doctorId);
            doctorList.remove(doctor);
            System.out.println("[SUCCESS] Doctor removed: Dr. " + doctor.getName());
            saveToFile();
        } catch (DoctorNotFoundException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public Doctor findById(String doctorId) {
        return doctorMap.get(doctorId);
    }

    @Override
    public void update(Doctor doctor) {
        try {
            if (!doctorMap.containsKey(doctor.getId())) {
                throw new DoctorNotFoundException(doctor.getId());
            }
            doctorMap.put(doctor.getId(), doctor);
            for (int i = 0; i < doctorList.size(); i++) {
                if (doctorList.get(i).getId().equals(doctor.getId())) {
                    doctorList.set(i, doctor);
                    break;
                }
            }
            System.out.println("[SUCCESS] Doctor updated: Dr. " + doctor.getName());
            saveToFile();
        } catch (DoctorNotFoundException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public void displayAll() {
        if (doctorList.isEmpty()) {
            System.out.println("  No doctors registered in the system.");
            return;
        }
        System.out.println("\n==============================================================");
        System.out.println("                         ALL DOCTORS                          ");
        System.out.println("==============================================================");
        for (Doctor d : doctorList) {
            System.out.println("  " + d);
        }
        System.out.println("  Total: " + doctorList.size() + " doctor(s)");
    }

    public Doctor registerDoctor(String name, int age, String gender,
                                 String contact, String email, String address,
                                 String specialization, String qualification,
                                 int experience, double salary, String fee) {
        String id = IDGenerator.generateDoctorId();
        Doctor doctor = new Doctor(id, name, age, gender, contact, email, address,
                                   specialization, qualification, experience, salary, fee);
        add(doctor);
        return doctor;
    }

    public List<Doctor> getAvailableDoctors() {
        List<Doctor> available = new ArrayList<>();
        for (Doctor d : doctorList) {
            if (d.isAvailable()) available.add(d);
        }
        return available;
    }

    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor d : doctorList) {
            if (d.getSpecialization().equalsIgnoreCase(specialization)) {
                result.add(d);
            }
        }
        return result;
    }

    public int getTotalDoctors() { return doctorList.size(); }
    public List<Doctor> getAllDoctors() { return Collections.unmodifiableList(doctorList); }

    public void saveToFile() {
        FileHandler.ensureDirectoryExists("data");
        List<String> lines = new ArrayList<>();
        for (Doctor d : doctorList) lines.add(d.toFileString());
        FileHandler.writeLines(DATA_FILE, lines);
    }

    public void loadFromFile() {
        doctorMap.clear();
        doctorList.clear();
        List<String> lines = FileHandler.readLines(DATA_FILE);
        for (String line : lines) {
            Doctor d = FileHandler.parseDoctor(line);
            if (d != null) {
                doctorMap.put(d.getId(), d);
                doctorList.add(d);
            }
        }
        if (!doctorList.isEmpty()) {
            System.out.println("[INFO] Loaded " + doctorList.size() + " doctors from file.");
        }
    }
}
