package hospital;

import hospital.concurrency.BedAllocationManager;
import hospital.concurrency.ThreadLifecycleDemo;
import hospital.concurrency.VitalSignsMonitor;
import hospital.exception.HospitalException;
import hospital.exception.PatientNotFoundException;
import hospital.gui.HospitalGUI;
import hospital.io.HospitalIOManager;
import hospital.io.PipeStreamDemo;
import hospital.model.*;
import hospital.reflection.BytecodeReflectionDemo;
import hospital.service.*;
import hospital.util.DateUtils;

import javax.swing.SwingUtilities;
import java.util.List;
import java.util.Scanner;

/**
 * HospitalConsoleApp - Full Interactive CLI & Test Suite
 * Demonstrates strictly all concepts in BCO 035B Syllabus Units 1 to 5:
 *
 * UNIT 1: Java Fundamentals (OOPs, JVM, Reflection, Control Structures, Arrays)
 * UNIT 2: Java Classes (Abstract, Static, Inner, Packages, Wrapper, Interfaces)
 * UNIT 3: Exception Handling (Hierarchy, Try-Catch-Finally, Throw, Throws, Custom Exceptions)
 * UNIT 4: IO Package (Streams, Serialization, Deserialization, Filter & Pipe Streams)
 * UNIT 5: Multi-threading (Life Cycle, Synchronization) & GUI (Swing Launcher)
 */
public class HospitalConsoleApp {
    private PatientService patientService;
    private DoctorService doctorService;
    private AppointmentService appointmentService;
    private RoomService roomService;
    private BillingService billingService;
    private Scanner scanner;

    public HospitalConsoleApp() {
        this.patientService = new PatientService();
        this.doctorService = new DoctorService();
        this.appointmentService = new AppointmentService();
        this.roomService = new RoomService();
        this.billingService = new BillingService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        printBanner();

        boolean running = true;
        // Control structure: while loop (Unit 1)
        while (running) {
            printMainMenu();
            System.out.print("Enter your choice (1-10): ");
            String input = scanner.nextLine().trim();

            // Control structure: switch-case (Unit 1)
            switch (input) {
                case "1":
                    handlePatientManagement();
                    break;
                case "2":
                    handleDoctorManagement();
                    break;
                case "3":
                    handleAppointmentManagement();
                    break;
                case "4":
                    handleRoomManagement();
                    break;
                case "5":
                    handleBillingManagement();
                    break;
                case "6":
                    runUnit1And2Demos(); // OOP, Abstract, Static, Inner, Wrapper, Reflection
                    break;
                case "7":
                    runUnit3ExceptionDemo(); // Exception hierarchy, try-catch-finally, throws
                    break;
                case "8":
                    runUnit4IODemo(); // Streams, Serialization, Filter & Pipe streams
                    break;
                case "9":
                    runUnit5MultithreadingDemo(); // Lifecycle, Synchronization, Vitals
                    break;
                case "10":
                    launchSwingGUI(); // Launch Unit 5 Swing GUI
                    break;
                case "0":
                    running = false;
                    saveAll();
                    System.out.println("\n[INFO] Thank you for using City Hospital Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid selection! Please choose between 0 and 10.");
            }
        }
    }

    private void printBanner() {
        System.out.println("=====================================================================");
        System.out.println("          CITY GENERAL HOSPITAL MANAGEMENT SYSTEM (JAVA)             ");
        System.out.println("       Course: BCO 035B Programming in Java | Units 1 - 5 Full      ");
        System.out.println("=====================================================================");
    }

    private void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("  1. Patient Management (Add, Search, Discharge, Reports)");
        System.out.println("  2. Doctor Management (View, Search, Payable Tax & Salary)");
        System.out.println("  3. Appointment Scheduling");
        System.out.println("  4. Room & Bed Management");
        System.out.println("  5. Billing, Tax, Discounts & Receipts");
        System.out.println("  ----------------- SYLLABUS UNIT DEMONSTRATIONS ------------------");
        System.out.println("  6. Unit 1 & 2 Demos: JVM Reflection, Static & Inner Classes, 2D Arrays");
        System.out.println("  7. Unit 3 Demo: Custom Exception Hierarchy & Try-Catch-Finally");
        System.out.println("  8. Unit 4 Demo: IO Streams, Object Serialization & Pipe Streams");
        System.out.println("  9. Unit 5 Demo: Thread Life Cycle, Synchronization & Telemetry");
        System.out.println(" 10. Launch Swing GUI Application (Unit 5 GUI)");
        System.out.println("  0. Save & Exit");
    }

    // =========================================================================
    // 1. PATIENT MANAGEMENT
    // =========================================================================
    private void handlePatientManagement() {
        System.out.println("\n--- PATIENT MANAGEMENT ---");
        System.out.println("1. Register New Patient");
        System.out.println("2. Display All Patients");
        System.out.println("3. Search Patient by Name");
        System.out.println("4. Discharge Patient");
        System.out.println("5. Print Detailed Medical Report (Reportable Interface)");
        System.out.print("Choose: ");
        String sub = scanner.nextLine().trim();

        switch (sub) {
            case "1":
                try {
                    System.out.print("Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Age: ");
                    int age = Integer.parseInt(scanner.nextLine().trim()); // Wrapper class
                    System.out.print("Gender (Male/Female/Other): ");
                    String gender = scanner.nextLine().trim();
                    System.out.print("Contact Number: ");
                    String phone = scanner.nextLine().trim();
                    System.out.print("Email: ");
                    String email = scanner.nextLine().trim();
                    System.out.print("Address: ");
                    String addr = scanner.nextLine().trim();
                    System.out.print("Blood Group (e.g. O+, A+, B+): ");
                    String blood = scanner.nextLine().trim();

                    Patient p = patientService.registerPatient(name, age, gender, phone, email, addr, blood, "");
                    billingService.createBill(p);
                    System.out.println("Registered successfully! ID: " + p.getId());
                } catch (Exception e) {
                    System.err.println("[ERROR] Failed to register: " + e.getMessage());
                }
                break;
            case "2":
                patientService.displayAll();
                break;
            case "3":
                System.out.print("Enter name query: ");
                String q = scanner.nextLine().trim();
                List<Patient> found = patientService.searchByName(q);
                if (found.isEmpty()) {
                    System.out.println("No matching patients found.");
                } else {
                    for (Patient p : found) System.out.println("  " + p);
                }
                break;
            case "4":
                System.out.print("Enter Patient ID to discharge: ");
                String pid = scanner.nextLine().trim();
                try {
                    patientService.dischargePatient(pid);
                } catch (PatientNotFoundException e) {
                    System.err.println("[ERROR] " + e.getMessage());
                }
                break;
            case "5":
                System.out.print("Enter Patient ID: ");
                String rpid = scanner.nextLine().trim();
                Patient rp = patientService.findById(rpid);
                if (rp != null) {
                    rp.printReport(); // Polymorphic call via Reportable interface
                } else {
                    System.out.println("Patient not found.");
                }
                break;
        }
    }

    // =========================================================================
    // 2. DOCTOR MANAGEMENT
    // =========================================================================
    private void handleDoctorManagement() {
        System.out.println("\n--- DOCTOR MANAGEMENT ---");
        System.out.println("1. Display All Doctors");
        System.out.println("2. Filter Doctors by Specialization");
        System.out.println("3. Calculate Doctor Pay & Tax (Payable Interface)");
        System.out.print("Choose: ");
        String sub = scanner.nextLine().trim();

        switch (sub) {
            case "1":
                doctorService.displayAll();
                break;
            case "2":
                System.out.print("Enter Specialization (e.g. CARDIOLOGY, NEUROLOGY, GENERAL): ");
                String spec = scanner.nextLine().trim();
                List<Doctor> docs = doctorService.getDoctorsBySpecialization(spec);
                if (docs.isEmpty()) {
                    System.out.println("No doctors found with specialization: " + spec);
                } else {
                    for (Doctor d : docs) System.out.println("  " + d);
                }
                break;
            case "3":
                System.out.print("Enter Doctor ID: ");
                String docId = scanner.nextLine().trim();
                Doctor doc = doctorService.findById(docId);
                if (doc != null) {
                    // Polymorphic call via Payable interface
                    System.out.println("\n" + doc.getPaymentDetails());
                } else {
                    System.out.println("Doctor not found.");
                }
                break;
        }
    }

    // =========================================================================
    // 3. APPOINTMENTS
    // =========================================================================
    private void handleAppointmentManagement() {
        System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
        System.out.println("1. Book Appointment");
        System.out.println("2. Display All Appointments");
        System.out.println("3. Cancel Appointment");
        System.out.print("Choose: ");
        String sub = scanner.nextLine().trim();

        switch (sub) {
            case "1":
                try {
                    System.out.print("Enter Patient ID: ");
                    String pid = scanner.nextLine().trim();
                    Patient p = patientService.findById(pid);
                    if (p == null) throw new HospitalException("Patient does not exist: " + pid);

                    System.out.print("Enter Doctor ID: ");
                    String did = scanner.nextLine().trim();
                    Doctor d = doctorService.findById(did);
                    if (d == null) throw new HospitalException("Doctor does not exist: " + did);

                    System.out.print("Date (dd-MM-yyyy): ");
                    String dt = scanner.nextLine().trim();
                    System.out.print("Time (e.g. 10:30 AM): ");
                    String tm = scanner.nextLine().trim();
                    System.out.print("Purpose: ");
                    String prp = scanner.nextLine().trim();

                    appointmentService.bookAppointment(p, d, dt, tm, prp);
                } catch (Exception e) {
                    System.err.println("[ERROR] Booking failed: " + e.getMessage());
                }
                break;
            case "2":
                appointmentService.displayAll();
                break;
            case "3":
                System.out.print("Enter Appointment ID to cancel: ");
                String aid = scanner.nextLine().trim();
                try {
                    appointmentService.cancelAppointment(aid);
                } catch (Exception e) {
                    System.err.println("[ERROR] " + e.getMessage());
                }
                break;
        }
    }

    // =========================================================================
    // 4. ROOMS
    // =========================================================================
    private void handleRoomManagement() {
        System.out.println("\n--- ROOM & BED MANAGEMENT ---");
        System.out.println("1. Display All Rooms");
        System.out.println("2. Allocate Room to Patient");
        System.out.println("3. Vacate Room");
        System.out.print("Choose: ");
        String sub = scanner.nextLine().trim();

        switch (sub) {
            case "1":
                roomService.displayAll();
                break;
            case "2":
                try {
                    System.out.print("Enter Room Number: ");
                    int rnum = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Enter Patient ID: ");
                    String pid = scanner.nextLine().trim();
                    Patient p = patientService.findById(pid);
                    if (p == null) throw new HospitalException("Patient not found: " + pid);

                    Room r = roomService.allocateRoom(rnum, pid);
                    p.setRoomNumber(rnum);
                    patientService.update(p);

                    Bill b = billingService.getBillByPatient(pid);
                    if (b != null) {
                        billingService.addRoomCharge(b.getBillId(), r.getType().name(), r.getDailyCharge(), 1);
                    }
                } catch (Exception e) {
                    System.err.println("[ERROR] Allocation failed: " + e.getMessage());
                }
                break;
            case "3":
                try {
                    System.out.print("Enter Room Number to vacate: ");
                    int vr = Integer.parseInt(scanner.nextLine().trim());
                    roomService.vacateRoom(vr);
                } catch (Exception e) {
                    System.err.println("[ERROR] " + e.getMessage());
                }
                break;
        }
    }

    // =========================================================================
    // 5. BILLING
    // =========================================================================
    private void handleBillingManagement() {
        System.out.println("\n--- BILLING & INVOICING ---");
        System.out.println("1. Display All Bills");
        System.out.println("2. Add Charge to Bill");
        System.out.println("3. Apply Discount & Process Payment");
        System.out.println("4. Print Formatted Bill Receipt");
        System.out.print("Choose: ");
        String sub = scanner.nextLine().trim();

        switch (sub) {
            case "1":
                billingService.displayAllBills();
                break;
            case "2":
                try {
                    System.out.print("Enter Bill ID: ");
                    String bid = scanner.nextLine().trim();
                    System.out.print("Item Description: ");
                    String desc = scanner.nextLine().trim();
                    System.out.print("Amount (Rs.): ");
                    double amt = Double.parseDouble(scanner.nextLine().trim());
                    Bill b = billingService.getBillById(bid);
                    if (b != null) {
                        b.addCharge(desc, amt);
                        System.out.println("[SUCCESS] Charge added.");
                    } else {
                        System.out.println("Bill not found.");
                    }
                } catch (Exception e) {
                    System.err.println("[ERROR] " + e.getMessage());
                }
                break;
            case "3":
                try {
                    System.out.print("Enter Bill ID: ");
                    String pbid = scanner.nextLine().trim();
                    System.out.print("Discount Percentage (0 - 100): ");
                    double disc = Double.parseDouble(scanner.nextLine().trim());
                    System.out.print("Payment Method (Cash/Card/UPI): ");
                    String method = scanner.nextLine().trim();

                    billingService.applyDiscount(pbid, disc);
                    billingService.markAsPaid(pbid, method);
                } catch (Exception e) {
                    System.err.println("[ERROR] " + e.getMessage());
                }
                break;
            case "4":
                System.out.print("Enter Bill ID: ");
                String rbid = scanner.nextLine().trim();
                billingService.printBill(rbid);
                break;
        }
    }

    // =========================================================================
    // 6. UNIT 1 & 2 DEMOS (JVM, Reflection, Static & Inner classes, 2D Arrays)
    // =========================================================================
    private void runUnit1And2Demos() {
        System.out.println("\n==============================================================");
        System.out.println("       UNIT 1 & 2: OOP, JVM, REFLECTION & INNER CLASSES       ");
        System.out.println("==============================================================");

        // 1. 2D Array & Static Nested Class Demo
        HospitalAnalytics analytics = new HospitalAnalytics("City General Hospital", "CGH-2026", 3, 4);
        analytics.setBedOccupied(0, 0, true);
        analytics.setBedOccupied(0, 1, true);
        analytics.setBedOccupied(1, 2, true);
        analytics.displayBedMatrix();

        // Static nested class
        HospitalAnalytics.BedStatistics stats = analytics.calculateBedStatistics();
        System.out.println("\nSTATIC NESTED CLASS RESULT:");
        System.out.println("  " + stats);

        // Member inner class
        HospitalAnalytics.AuditReport audit = analytics.new AuditReport("Dr. A. K. Sen", DateUtils.getCurrentDate());
        audit.printAuditSummary();

        // Local inner class
        analytics.generateMonthlyFinancialSummary(500000.0, 320000.0);

        // Anonymous inner class
        HospitalAnalytics.sortPatientsByAge(patientService.getAllPatients());

        // JVM Reflection Demo
        BytecodeReflectionDemo.inspectClass("hospital.model.Patient");
        BytecodeReflectionDemo.demonstrateDynamicInvocation();
    }

    // =========================================================================
    // 7. UNIT 3 DEMO (Exception Handling)
    // =========================================================================
    private void runUnit3ExceptionDemo() {
        System.out.println("\n==============================================================");
        System.out.println("          UNIT 3: EXCEPTION HANDLING DEMONSTRATION            ");
        System.out.println("==============================================================");

        // Demonstrating Exception as Objects, Hierarchy, Try-Catch-Finally, Throw & Throws
        System.out.println("1. Testing User-Defined Exception: PatientNotFoundException");
        try {
            System.out.println("Attempting to find nonexistent patient 'PAT9999'...");
            Patient p = patientService.findById("PAT9999");
            if (p == null) {
                // explicit throw
                throw new PatientNotFoundException("PAT9999");
            }
        } catch (PatientNotFoundException e) {
            System.err.println("  [CAUGHT] " + e);
            System.out.println("  Exception Error Code: " + e.getErrorCode());
            System.out.println("  Target Patient ID   : " + e.getPatientId());
        } finally {
            System.out.println("  [FINALLY BLOCK] Cleanup code executed unconditionally.");
        }

        System.out.println("\n2. Testing Multi-Catch Block & Checked vs Unchecked Exceptions");
        try {
            String invalidNum = "ABC";
            int val = Integer.parseInt(invalidNum); // NumberFormatException (unchecked)
        } catch (NumberFormatException | NullPointerException e) {
            System.err.println("  [MULTI-CATCH] Caught " + e.getClass().getSimpleName() + ": " + e.getMessage());
        } finally {
            System.out.println("  [FINALLY BLOCK] Finished exception handling test.\n");
        }
    }

    // =========================================================================
    // 8. UNIT 4 DEMO (IO Package, Serialization, Filter & Pipe Streams)
    // =========================================================================
    private void runUnit4IODemo() {
        System.out.println("\n==============================================================");
        System.out.println("     UNIT 4: IO STREAMS, SERIALIZATION & PIPE STREAMS         ");
        System.out.println("==============================================================");

        // Object Serialization & De-serialization
        List<Patient> list = patientService.getAllPatients();
        HospitalIOManager.serializePatients(list, null);
        List<Patient> restored = HospitalIOManager.deserializePatients(null);
        System.out.println("Restored count via ObjectInputStream: " + restored.size());

        // Data Streams
        HospitalIOManager.writePrimitiveTelemetry(101, 74.5, 98.2, false);
        HospitalIOManager.readPrimitiveTelemetry();

        // Filter Stream Demo
        HospitalIOManager.demonstrateFilterStream();

        // Pipe Stream Concurrent Telemetry Demo
        PipeStreamDemo.runPipedStreamDemo();
    }

    // =========================================================================
    // 9. UNIT 5 DEMO (Multithreading Life Cycle & Synchronization)
    // =========================================================================
    private void runUnit5MultithreadingDemo() {
        System.out.println("\n==============================================================");
        System.out.println("       UNIT 5: MULTI-THREADING LIFE CYCLE & SYNCHRONIZATION    ");
        System.out.println("==============================================================");

        // 1. Thread Life Cycle Demo
        ThreadLifecycleDemo.demonstrateThreadLifeCycle();

        // 2. Thread Synchronization Demo
        BedAllocationManager.runSynchronizationDemo();

        // 3. Simple Thread Program (Extending Thread & Implementing Runnable)
        VitalSignsMonitor.runMonitoringDemo("PAT1001");
    }

    // =========================================================================
    // 10. LAUNCH SWING GUI
    // =========================================================================
    private void launchSwingGUI() {
        System.out.println("\n[INFO] Launching Hospital Management Swing GUI Application...");
        SwingUtilities.invokeLater(() -> {
            HospitalGUI gui = new HospitalGUI();
            gui.setVisible(true);
        });
    }

    private void saveAll() {
        patientService.saveToFile();
        doctorService.saveToFile();
        appointmentService.saveToFile();
        roomService.saveToFile();
        billingService.saveToFile();
    }

    public static void main(String[] args) {
        HospitalConsoleApp app = new HospitalConsoleApp();
        app.start();
    }
}
