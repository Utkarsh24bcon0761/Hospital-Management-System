package hospital.service;

import hospital.exception.*;
import hospital.interfaces.Manageable;
import hospital.model.Appointment;
import hospital.model.Doctor;
import hospital.model.Patient;
import hospital.util.DateUtils;
import hospital.util.FileHandler;
import hospital.util.IDGenerator;

import java.util.*;

/**
 * AppointmentService - manages appointments.
 * Demonstrates: Collections, Exception handling, String operations, Polymorphism
 * Syllabus Topics: Collections, Exception Handling, Interfaces
 */
public class AppointmentService implements Manageable<Appointment> {
    private Map<String, Appointment> appointmentMap;
    private List<Appointment> appointmentList;
    private static final String DATA_FILE = "data/appointments.txt";

    public AppointmentService() {
        this.appointmentMap  = new HashMap<>();
        this.appointmentList = new ArrayList<>();
        loadFromFile();
    }

    @Override
    public void add(Appointment appointment) {
        appointmentMap.put(appointment.getAppointmentId(), appointment);
        appointmentList.add(appointment);
        System.out.println("[SUCCESS] Appointment scheduled: " + appointment.getAppointmentId());
        saveToFile();
    }

    @Override
    public void remove(String appointmentId) {
        try {
            Appointment appointment = findById(appointmentId);
            if (appointment == null) throw new HospitalException("Appointment not found: " + appointmentId);
            appointmentMap.remove(appointmentId);
            appointmentList.remove(appointment);
            System.out.println("[SUCCESS] Appointment cancelled: " + appointmentId);
            saveToFile();
        } catch (HospitalException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public Appointment findById(String appointmentId) {
        return appointmentMap.get(appointmentId);
    }

    @Override
    public void update(Appointment appointment) {
        appointmentMap.put(appointment.getAppointmentId(), appointment);
        for (int i = 0; i < appointmentList.size(); i++) {
            if (appointmentList.get(i).getAppointmentId().equals(appointment.getAppointmentId())) {
                appointmentList.set(i, appointment);
                break;
            }
        }
        saveToFile();
    }

    @Override
    public void displayAll() {
        if (appointmentList.isEmpty()) {
            System.out.println("  No appointments found.");
            return;
        }
        System.out.println("\n==============================================================");
        System.out.println("                     ALL APPOINTMENTS                         ");
        System.out.println("==============================================================");
        for (Appointment a : appointmentList) {
            System.out.println("  " + a);
        }
        System.out.println("  Total: " + appointmentList.size() + " appointment(s)");
    }

    public Appointment bookAppointment(Patient patient, Doctor doctor,
                                       String date, String time, String purpose)
            throws InvalidDataException, DoctorNotFoundException {
        // Validation using exceptions
        if (!DateUtils.isValidDate(date)) {
            throw new InvalidDataException("date", "Invalid date format. Use dd-MM-yyyy");
        }
        if (doctor == null) {
            throw new DoctorNotFoundException("N/A");
        }
        if (!doctor.isAvailable()) {
            throw new InvalidDataException("doctor", "Doctor " + doctor.getName() + " is not currently available");
        }

        String id = IDGenerator.generateAppointmentId();
        double fee = Double.parseDouble(doctor.getConsultationFee());
        Appointment appointment = new Appointment(id, patient.getId(), doctor.getId(), date, time, purpose, fee);
        add(appointment);
        return appointment;
    }

    public void completeAppointment(String appointmentId) throws HospitalException {
        Appointment appt = findById(appointmentId);
        if (appt == null) throw new HospitalException("Appointment not found: " + appointmentId);
        appt.setStatus(Appointment.AppointmentStatus.COMPLETED);
        update(appt);
        System.out.println("[SUCCESS] Appointment marked as completed.");
    }

    public void cancelAppointment(String appointmentId) throws HospitalException {
        Appointment appt = findById(appointmentId);
        if (appt == null) throw new HospitalException("Appointment not found: " + appointmentId);
        appt.setStatus(Appointment.AppointmentStatus.CANCELLED);
        update(appt);
        System.out.println("[SUCCESS] Appointment cancelled.");
    }

    public List<Appointment> getAppointmentsByPatient(String patientId) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : appointmentList) {
            if (a.getPatientId().equals(patientId)) result.add(a);
        }
        return result;
    }

    public List<Appointment> getAppointmentsByDoctor(String doctorId) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : appointmentList) {
            if (a.getDoctorId().equals(doctorId)) result.add(a);
        }
        return result;
    }

    public List<Appointment> getAppointmentsByDate(String date) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : appointmentList) {
            if (a.getAppointmentDate().equals(date)) result.add(a);
        }
        return result;
    }

    public int getTotalAppointments() { return appointmentList.size(); }
    public List<Appointment> getAllAppointments() { return Collections.unmodifiableList(appointmentList); }

    public void saveToFile() {
        FileHandler.ensureDirectoryExists("data");
        List<String> lines = new ArrayList<>();
        for (Appointment a : appointmentList) lines.add(a.toFileString());
        FileHandler.writeLines(DATA_FILE, lines);
    }

    public void loadFromFile() {
        appointmentMap.clear();
        appointmentList.clear();
        List<String> lines = FileHandler.readLines(DATA_FILE);
        for (String line : lines) {
            Appointment a = FileHandler.parseAppointment(line);
            if (a != null) {
                appointmentMap.put(a.getAppointmentId(), a);
                appointmentList.add(a);
            }
        }
        if (!appointmentList.isEmpty()) {
            System.out.println("[INFO] Loaded " + appointmentList.size() + " appointments from file.");
        }
    }
}
