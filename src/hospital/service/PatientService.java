package hospital.service;

import hospital.exception.*;
import hospital.interfaces.Manageable;
import hospital.model.Patient;
import hospital.util.DateUtils;
import hospital.util.FileHandler;
import hospital.util.IDGenerator;

import java.util.*;

/**
 * PatientService - handles all patient-related operations.
 * Demonstrates: Implements Manageable<Patient>, Collections (HashMap, ArrayList),
 *               Exception Handling (try-catch-finally, throws), Generics usage,
 *               Control structures, String manipulation
 * Syllabus Topics: Unit 1 (Control structures, arrays), Unit 2 (Packages, Interfaces),
 *                  Unit 3 (Exception handling), Unit 4 (File I/O)
 */
public class PatientService implements Manageable<Patient> {
    private Map<String, Patient> patientMap;    // HashMap for O(1) lookup
    private List<Patient> patientList;          // ArrayList for ordered display
    private static final String DATA_FILE = "data/patients.txt";

    public PatientService() {
        this.patientMap  = new HashMap<>();
        this.patientList = new ArrayList<>();
        loadFromFile();
    }

    @Override
    public void add(Patient patient) {
        // try-catch for validation
        try {
            validatePatient(patient);
            if (patientMap.containsKey(patient.getId())) {
                throw new InvalidDataException("Patient ID", "ID already exists: " + patient.getId());
            }
            patientMap.put(patient.getId(), patient);
            patientList.add(patient);
            System.out.println("[SUCCESS] Patient added: " + patient.getName() + " (ID: " + patient.getId() + ")");
            saveToFile();
        } catch (InvalidDataException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public void remove(String patientId) {
        try {
            Patient patient = findById(patientId);
            if (patient == null) throw new PatientNotFoundException(patientId);
            patientMap.remove(patientId);
            patientList.remove(patient);
            System.out.println("[SUCCESS] Patient removed: " + patient.getName());
            saveToFile();
        } catch (PatientNotFoundException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public Patient findById(String patientId) {
        return patientMap.get(patientId);  // HashMap O(1) lookup
    }

    @Override
    public void update(Patient patient) {
        try {
            if (!patientMap.containsKey(patient.getId())) {
                throw new PatientNotFoundException(patient.getId());
            }
            patientMap.put(patient.getId(), patient);
            // Update in list
            for (int i = 0; i < patientList.size(); i++) {
                if (patientList.get(i).getId().equals(patient.getId())) {
                    patientList.set(i, patient);
                    break;
                }
            }
            System.out.println("[SUCCESS] Patient updated: " + patient.getName());
            saveToFile();
        } catch (PatientNotFoundException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public void displayAll() {
        if (patientList.isEmpty()) {
            System.out.println("  No patients registered in the system.");
            return;
        }
        System.out.println("\n==============================================================");
        System.out.println("                        ALL PATIENTS                          ");
        System.out.println("==============================================================");
        for (Patient p : patientList) {
            System.out.println("  " + p);
        }
        System.out.println("  Total: " + patientList.size() + " patient(s)");
    }

    // Add a new patient interactively
    public Patient registerPatient(String name, int age, String gender,
                                   String contact, String email, String address,
                                   String bloodGroup, String doctorId) {
        String id = IDGenerator.generatePatientId();
        String admissionDate = DateUtils.getCurrentDate();
        Patient patient = new Patient(id, name, age, gender, contact, email, address,
                                      bloodGroup, admissionDate, doctorId);
        add(patient);
        return patient;
    }

    // Discharge patient
    public void dischargePatient(String patientId) throws PatientNotFoundException {
        Patient patient = findById(patientId);
        if (patient == null) throw new PatientNotFoundException(patientId);
        patient.setStatus(Patient.PatientStatus.DISCHARGED);
        patient.setDischargeDate(DateUtils.getCurrentDate());
        update(patient);
        System.out.println("[SUCCESS] Patient discharged: " + patient.getName());
    }

    // Search patients by name (demonstrates String methods)
    public List<Patient> searchByName(String name) {
        List<Patient> results = new ArrayList<>();
        String searchLower = name.toLowerCase().trim();
        for (Patient p : patientList) {
            if (p.getName().toLowerCase().contains(searchLower)) {
                results.add(p);
            }
        }
        return results;
    }

    // Get patients by status
    public List<Patient> getPatientsByStatus(Patient.PatientStatus status) {
        List<Patient> results = new ArrayList<>();
        for (Patient p : patientList) {
            if (p.getStatus() == status) {
                results.add(p);
            }
        }
        return results;
    }

    public int getTotalPatients() { return patientList.size(); }
    public List<Patient> getAllPatients() { return Collections.unmodifiableList(patientList); }

    // Validation method
    private void validatePatient(Patient patient) throws InvalidDataException {
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            throw new InvalidDataException("name", "Name cannot be empty");
        }
        if (patient.getAge() < 0 || patient.getAge() > 150) {
            throw new InvalidDataException("age", "Age must be between 0 and 150");
        }
        if (patient.getContactNumber() == null || patient.getContactNumber().trim().isEmpty()) {
            throw new InvalidDataException("contactNumber", "Contact number is required");
        }
    }

    // File I/O
    public void saveToFile() {
        FileHandler.ensureDirectoryExists("data");
        List<String> lines = new ArrayList<>();
        for (Patient p : patientList) {
            lines.add(p.toFileString());
        }
        FileHandler.writeLines(DATA_FILE, lines);
    }

    public void loadFromFile() {
        patientMap.clear();
        patientList.clear();
        List<String> lines = FileHandler.readLines(DATA_FILE);
        for (String line : lines) {
            Patient p = FileHandler.parsePatient(line);
            if (p != null) {
                patientMap.put(p.getId(), p);
                patientList.add(p);
            }
        }
        if (!patientList.isEmpty()) {
            System.out.println("[INFO] Loaded " + patientList.size() + " patients from file.");
        }
    }
}
