package hospital.gui;

import hospital.concurrency.BedAllocationManager;
import hospital.concurrency.ThreadLifecycleDemo;
import hospital.concurrency.VitalSignsMonitor;
import hospital.exception.HospitalException;
import hospital.io.HospitalIOManager;
import hospital.io.PipeStreamDemo;
import hospital.model.*;
import hospital.reflection.BytecodeReflectionDemo;
import hospital.service.*;
import hospital.util.DateUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

/**
 * HospitalGUI - Comprehensive Swing & AWT Application
 * Demonstrates Syllabus Unit 5:
 * "GUI: Introduction to AWT programming, Layout and component managers,
 * Event handling, Swing components - JButton, JFrame, JTable, etc. Sample swing programs"
 */
public class HospitalGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    // Services
    private PatientService patientService;
    private DoctorService doctorService;
    private AppointmentService appointmentService;
    private RoomService roomService;
    private BillingService billingService;

    // GUI Components
    private JTabbedPane tabbedPane;

    // Patient Tab Components
    private DefaultTableModel patientTableModel;
    private JTable patientTable;
    private JTextField txtPatName, txtPatAge, txtPatPhone, txtPatEmail, txtPatAddress, txtPatSearch;
    private JComboBox<String> cmbGender, cmbBloodGroup, cmbAssignDoctor;

    // Doctor Tab Components
    private DefaultTableModel doctorTableModel;
    private JTable doctorTable;
    private JComboBox<String> cmbDoctorFilter;

    // Appointment Tab Components
    private DefaultTableModel apptTableModel;
    private JTable apptTable;
    private JComboBox<String> cmbApptPatient, cmbApptDoctor;
    private JTextField txtApptDate, txtApptTime, txtApptPurpose;

    // Room Tab Components
    private DefaultTableModel roomTableModel;
    private JTable roomTable;
    private JTextField txtRoomNum, txtRoomPatientId;
    private JComboBox<String> cmbRoomType;

    // Billing Tab Components
    private JComboBox<String> cmbBillPatient;
    private JTextField txtChargeDesc, txtChargeAmount, txtDiscount, txtPaymentMethod;
    private JTextArea txtBillReceipt;
    private JLabel lblTotalRevenue;

    // Concurrency & Console Tab Components
    private JTextArea txtConsoleLog;

    public HospitalGUI() {
        super("Hospital Management System - Java OOP & Swing Architecture");
        initializeServices();
        initializeUI();
    }

    private void initializeServices() {
        this.patientService = new PatientService();
        this.doctorService = new DoctorService();
        this.appointmentService = new AppointmentService();
        this.roomService = new RoomService();
        this.billingService = new BillingService();
    }

    private void initializeUI() {
        // Window Configuration
        setSize(1100, 720);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Window Event Handling (WindowAdapter demonstrates Event Handling)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                        HospitalGUI.this,
                        "Are you sure you want to exit? All data will be saved.",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    saveAllData();
                    System.exit(0);
                }
            }
        });

        // Set Menu Bar
        setJMenuBar(createMenuBar());

        // Main Layout Manager: BorderLayout
        setLayout(new BorderLayout());

        // Header Panel (North)
        add(createHeaderPanel(), BorderLayout.NORTH);

        // Tabs (Center)
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 12));

        tabbedPane.addTab("Patients", createPatientPanel());
        tabbedPane.addTab("Doctors", createDoctorPanel());
        tabbedPane.addTab("Appointments", createAppointmentPanel());
        tabbedPane.addTab("Rooms & Beds", createRoomPanel());
        tabbedPane.addTab("Billing & Checkout", createBillingPanel());
        tabbedPane.addTab("Threads & Telemetry", createConcurrencyPanel());
        tabbedPane.addTab("Reflection & Bytecode", createReflectionPanel());

        add(tabbedPane, BorderLayout.CENTER);

        // Status Bar (South)
        add(createStatusBar(), BorderLayout.SOUTH);

        // Initial Data Refresh
        refreshPatientTable();
        refreshDoctorTable();
        refreshAppointmentTable();
        refreshRoomTable();
        updateComboBoxes();
    }

    // =========================================================================
    // MENU BAR CREATION
    // =========================================================================
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem itemSave = new JMenuItem("Save All Records");
        itemSave.addActionListener(e -> {
            saveAllData();
            JOptionPane.showMessageDialog(this, "All records saved to file system successfully!", "Saved", JOptionPane.INFORMATION_MESSAGE);
        });

        JMenuItem itemSerialize = new JMenuItem("Serialize Patients (Unit 4 IO)");
        itemSerialize.addActionListener(e -> {
            HospitalIOManager.serializePatients(patientService.getAllPatients(), null);
            JOptionPane.showMessageDialog(this, "Patients serialized to binary file!", "Serialization", JOptionPane.INFORMATION_MESSAGE);
        });

        JMenuItem itemDeserialize = new JMenuItem("Deserialize Patients (Unit 4 IO)");
        itemDeserialize.addActionListener(e -> {
            List<Patient> list = HospitalIOManager.deserializePatients(null);
            JOptionPane.showMessageDialog(this, "Restored " + list.size() + " patients via ObjectInputStream!", "De-serialization", JOptionPane.INFORMATION_MESSAGE);
        });

        JMenuItem itemExit = new JMenuItem("Exit");
        itemExit.addActionListener(e -> {
            saveAllData();
            System.exit(0);
        });

        fileMenu.add(itemSave);
        fileMenu.addSeparator();
        fileMenu.add(itemSerialize);
        fileMenu.add(itemDeserialize);
        fileMenu.addSeparator();
        fileMenu.add(itemExit);

        // Tools Menu
        JMenu toolsMenu = new JMenu("Syllabus Demos");
        JMenuItem itemThreadDemo = new JMenuItem("Run Thread Lifecycle Demo");
        itemThreadDemo.addActionListener(e -> {
            tabbedPane.setSelectedIndex(5);
            runInConsole(() -> ThreadLifecycleDemo.demonstrateThreadLifeCycle());
        });

        JMenuItem itemSyncDemo = new JMenuItem("Run Bed Sync Demo");
        itemSyncDemo.addActionListener(e -> {
            tabbedPane.setSelectedIndex(5);
            runInConsole(() -> BedAllocationManager.runSynchronizationDemo());
        });

        JMenuItem itemPipeDemo = new JMenuItem("Run Piped Streams Demo");
        itemPipeDemo.addActionListener(e -> {
            tabbedPane.setSelectedIndex(5);
            runInConsole(() -> PipeStreamDemo.runPipedStreamDemo());
        });

        toolsMenu.add(itemThreadDemo);
        toolsMenu.add(itemSyncDemo);
        toolsMenu.add(itemPipeDemo);

        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem itemAbout = new JMenuItem("About Course & Syllabus");
        itemAbout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Hospital Management System v1.0\n" +
                    "Course: BCO 035B - Programming in Java\n\n" +
                    "Strictly covers Units 1 - 5:\n" +
                    "• Unit 1: Fundamentals, OOPs, JVM, Reflection Bytecodes, Arrays\n" +
                    "• Unit 2: Abstract classes, Static classes, Inner classes, Wrapper classes, Interfaces\n" +
                    "• Unit 3: Exception hierarchy, Try-catch-finally, User-defined exceptions\n" +
                    "• Unit 4: IO Streams, Object Serialization/Deserialization, Filter & Pipe Streams\n" +
                    "• Unit 5: Multithreading lifecycle & sync, Swing/AWT GUI, Applets\n",
                    "About Hospital Management System",
                    JOptionPane.INFORMATION_MESSAGE);
        });
        helpMenu.add(itemAbout);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    // =========================================================================
    // HEADER PANEL
    // =========================================================================
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(24, 76, 120));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel lblTitle = new JLabel("CITY GENERAL HOSPITAL MANAGEMENT SYSTEM");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Java OOP & GUI Architecture | Strictly Conforming to BCO 035B Syllabus");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(new Color(200, 225, 245));

        panel.add(lblTitle, BorderLayout.WEST);
        panel.add(lblSub, BorderLayout.EAST);
        return panel;
    }

    // =========================================================================
    // STATUS BAR
    // =========================================================================
    private JPanel createStatusBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
        bar.setBackground(new Color(245, 245, 245));

        JLabel lblSystem = new JLabel("System Status: Ready | JVM Active");
        lblSystem.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        JLabel lblDate = new JLabel("Date: " + DateUtils.getCurrentDateTime());
        lblDate.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        bar.add(lblSystem);
        bar.add(new JSeparator(SwingConstants.VERTICAL));
        bar.add(lblDate);
        return bar;
    }

    // =========================================================================
    // TAB 1: PATIENTS PANEL
    // =========================================================================
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form Panel (West)
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Register New Patient"));
        form.setPreferredSize(new Dimension(340, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtPatName = new JTextField();
        txtPatAge = new JTextField();
        txtPatPhone = new JTextField();
        txtPatEmail = new JTextField();
        txtPatAddress = new JTextField();

        cmbGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        cmbBloodGroup = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        cmbAssignDoctor = new JComboBox<>();

        int row = 0;
        addFormRow(form, gbc, "Full Name *:", txtPatName, row++);
        addFormRow(form, gbc, "Age *:", txtPatAge, row++);
        addFormRow(form, gbc, "Gender:", cmbGender, row++);
        addFormRow(form, gbc, "Blood Group:", cmbBloodGroup, row++);
        addFormRow(form, gbc, "Phone *:", txtPatPhone, row++);
        addFormRow(form, gbc, "Email:", txtPatEmail, row++);
        addFormRow(form, gbc, "Address:", txtPatAddress, row++);
        addFormRow(form, gbc, "Assign Doctor:", cmbAssignDoctor, row++);

        JButton btnRegister = new JButton("Register Patient");
        btnRegister.setBackground(new Color(24, 120, 76));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRegister.addActionListener(e -> registerPatientAction());

        JButton btnClear = new JButton("Clear Form");
        btnClear.addActionListener(e -> clearPatientForm());

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        btnPanel.add(btnRegister);
        btnPanel.add(btnClear);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        form.add(btnPanel, gbc);

        panel.add(form, BorderLayout.WEST);

        // Center Panel: Table and Search Bar
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));

        // Search Bar
        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        searchBar.add(new JLabel("Search Patient by Name:"));
        txtPatSearch = new JTextField(18);
        JButton btnSearch = new JButton("Search");
        JButton btnResetSearch = new JButton("Reset");
        JButton btnDischarge = new JButton("Discharge Selected");
        JButton btnReport = new JButton("View Medical Report");

        btnSearch.addActionListener(e -> searchPatientAction());
        btnResetSearch.addActionListener(e -> refreshPatientTable());
        btnDischarge.addActionListener(e -> dischargePatientAction());
        btnReport.addActionListener(e -> viewPatientReportAction());

        searchBar.add(txtPatSearch);
        searchBar.add(btnSearch);
        searchBar.add(btnResetSearch);
        searchBar.add(btnDischarge);
        searchBar.add(btnReport);

        centerPanel.add(searchBar, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Name", "Age", "Gender", "Blood", "Phone", "Status", "Room", "Doctor ID"};
        patientTableModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        patientTable = new JTable(patientTableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        centerPanel.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);
        return panel;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, String label, JComponent comp, int row) {
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(comp, gbc);
    }

    private void registerPatientAction() {
        try {
            String name = txtPatName.getText().trim();
            String ageStr = txtPatAge.getText().trim();
            String phone = txtPatPhone.getText().trim();

            if (name.isEmpty() || ageStr.isEmpty() || phone.isEmpty()) {
                throw new HospitalException("Name, Age, and Contact Phone are required fields!");
            }

            int age;
            try {
                age = Integer.parseInt(ageStr); // Wrapper class usage
            } catch (NumberFormatException ex) {
                throw new HospitalException("Age must be a valid whole number!");
            }

            String gender = (String) cmbGender.getSelectedItem();
            String blood = (String) cmbBloodGroup.getSelectedItem();
            String email = txtPatEmail.getText().trim();
            String address = txtPatAddress.getText().trim();

            String docSelection = (String) cmbAssignDoctor.getSelectedItem();
            String docId = "";
            if (docSelection != null && docSelection.contains(":")) {
                docId = docSelection.split(":")[0].trim();
            }

            Patient patient = patientService.registerPatient(name, age, gender, phone, email, address, blood, docId);
            billingService.createBill(patient); // Create initial bill

            JOptionPane.showMessageDialog(this,
                    "Patient Registered Successfully!\nAssigned ID: " + patient.getId(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            clearPatientForm();
            refreshPatientTable();
            updateComboBoxes();

        } catch (HospitalException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearPatientForm() {
        txtPatName.setText("");
        txtPatAge.setText("");
        txtPatPhone.setText("");
        txtPatEmail.setText("");
        txtPatAddress.setText("");
    }

    private void searchPatientAction() {
        String query = txtPatSearch.getText().trim();
        if (query.isEmpty()) {
            refreshPatientTable();
            return;
        }
        List<Patient> list = patientService.searchByName(query);
        populatePatientTable(list);
    }

    private void dischargePatientAction() {
        int selected = patientTable.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Please select a patient from the table first.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String patId = (String) patientTableModel.getValueAt(selected, 0);
        try {
            patientService.dischargePatient(patId);
            Patient p = patientService.findById(patId);
            if (p != null && p.getRoomNumber() != -1) {
                roomService.vacateRoom(p.getRoomNumber());
                p.setRoomNumber(-1);
            }
            refreshPatientTable();
            refreshRoomTable();
            JOptionPane.showMessageDialog(this, "Patient " + patId + " discharged successfully.", "Discharged", JOptionPane.INFORMATION_MESSAGE);
        } catch (HospitalException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewPatientReportAction() {
        int selected = patientTable.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Please select a patient from the table.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String patId = (String) patientTableModel.getValueAt(selected, 0);
        Patient p = patientService.findById(patId);
        if (p != null) {
            JTextArea area = new JTextArea(p.generateReport());
            area.setFont(new Font("Monospaced", Font.PLAIN, 12));
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Patient Medical Report", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void refreshPatientTable() {
        populatePatientTable(patientService.getAllPatients());
    }

    private void populatePatientTable(List<Patient> list) {
        patientTableModel.setRowCount(0);
        for (Patient p : list) {
            patientTableModel.addRow(new Object[]{
                    p.getId(), p.getName(), p.getAge(), p.getGender(),
                    p.getBloodGroup(), p.getContactNumber(), p.getStatus().name(),
                    (p.getRoomNumber() == -1 ? "N/A" : p.getRoomNumber()),
                    p.getAssignedDoctorId()
            });
        }
    }

    // =========================================================================
    // TAB 2: DOCTORS PANEL
    // =========================================================================
    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Filter Bar (North)
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        topBar.add(new JLabel("Filter by Specialization:"));
        cmbDoctorFilter = new JComboBox<>(new String[]{
                "ALL", "GENERAL", "CARDIOLOGY", "NEUROLOGY", "ORTHOPEDICS", "PEDIATRICS"
        });
        cmbDoctorFilter.addActionListener(e -> filterDoctorsAction());
        topBar.add(cmbDoctorFilter);

        JButton btnViewSalary = new JButton("View Doctor Salary & Tax (Payable Interface)");
        btnViewSalary.addActionListener(e -> viewDoctorPayAction());
        topBar.add(btnViewSalary);

        panel.add(topBar, BorderLayout.NORTH);

        // Doctor Table
        String[] columns = {"Doctor ID", "Name", "Specialization", "Qualification", "Experience", "Contact", "Consult Fee", "Available"};
        doctorTableModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        doctorTable = new JTable(doctorTableModel);
        panel.add(new JScrollPane(doctorTable), BorderLayout.CENTER);

        return panel;
    }

    private void filterDoctorsAction() {
        String selected = (String) cmbDoctorFilter.getSelectedItem();
        if ("ALL".equals(selected)) {
            refreshDoctorTable();
        } else {
            List<Doctor> list = doctorService.getDoctorsBySpecialization(selected);
            populateDoctorTable(list);
        }
    }

    private void viewDoctorPayAction() {
        int selected = doctorTable.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Please select a doctor from the table.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String docId = (String) doctorTableModel.getValueAt(selected, 0);
        Doctor d = doctorService.findById(docId);
        if (d != null) {
            String details = d.getPaymentDetails();
            JOptionPane.showMessageDialog(this,
                    details + "\n\n(Calculated via Payable interface implementation with 18% tax deduction)",
                    "Payable Interface Details", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void refreshDoctorTable() {
        populateDoctorTable(doctorService.getAllDoctors());
    }

    private void populateDoctorTable(List<Doctor> list) {
        doctorTableModel.setRowCount(0);
        for (Doctor d : list) {
            doctorTableModel.addRow(new Object[]{
                    d.getId(), "Dr. " + d.getName(), d.getSpecialization(),
                    d.getQualification(), d.getExperienceYears() + " yrs",
                    d.getContactNumber(), "Rs. " + d.getConsultationFee(),
                    (d.isAvailable() ? "Yes" : "No")
            });
        }
    }

    // =========================================================================
    // TAB 3: APPOINTMENTS PANEL
    // =========================================================================
    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form (West)
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Book New Appointment"));
        form.setPreferredSize(new Dimension(340, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cmbApptPatient = new JComboBox<>();
        cmbApptDoctor = new JComboBox<>();
        txtApptDate = new JTextField(DateUtils.getCurrentDate());
        txtApptTime = new JTextField("10:30 AM");
        txtApptPurpose = new JTextField("Routine Checkup");

        int row = 0;
        addFormRow(form, gbc, "Select Patient:", cmbApptPatient, row++);
        addFormRow(form, gbc, "Select Doctor:", cmbApptDoctor, row++);
        addFormRow(form, gbc, "Date (dd-MM-yyyy):", txtApptDate, row++);
        addFormRow(form, gbc, "Time:", txtApptTime, row++);
        addFormRow(form, gbc, "Purpose:", txtApptPurpose, row++);

        JButton btnBook = new JButton("Book Appointment");
        btnBook.setBackground(new Color(24, 76, 120));
        btnBook.setForeground(Color.WHITE);
        btnBook.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBook.addActionListener(e -> bookAppointmentAction());

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        form.add(btnBook, gbc);

        panel.add(form, BorderLayout.WEST);

        // Center Panel: Table and Actions
        JPanel center = new JPanel(new BorderLayout(5, 5));
        JPanel topActions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnCancelAppt = new JButton("Cancel Selected Appointment");
        JButton btnCompleteAppt = new JButton("Mark Completed");

        btnCancelAppt.addActionListener(e -> {
            int sel = apptTable.getSelectedRow();
            if (sel != -1) {
                String id = (String) apptTableModel.getValueAt(sel, 0);
                try {
                    appointmentService.cancelAppointment(id);
                    refreshAppointmentTable();
                } catch (HospitalException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCompleteAppt.addActionListener(e -> {
            int sel = apptTable.getSelectedRow();
            if (sel != -1) {
                String id = (String) apptTableModel.getValueAt(sel, 0);
                try {
                    appointmentService.completeAppointment(id);
                    refreshAppointmentTable();
                } catch (HospitalException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        topActions.add(btnCancelAppt);
        topActions.add(btnCompleteAppt);
        center.add(topActions, BorderLayout.NORTH);

        String[] cols = {"Appt ID", "Patient ID", "Doctor ID", "Date", "Time", "Purpose", "Fee", "Status"};
        apptTableModel = new DefaultTableModel(cols, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        apptTable = new JTable(apptTableModel);
        center.add(new JScrollPane(apptTable), BorderLayout.CENTER);

        panel.add(center, BorderLayout.CENTER);
        return panel;
    }

    private void bookAppointmentAction() {
        try {
            String patSel = (String) cmbApptPatient.getSelectedItem();
            String docSel = (String) cmbApptDoctor.getSelectedItem();

            if (patSel == null || docSel == null) {
                throw new HospitalException("Please select both a patient and a doctor.");
            }

            String patId = patSel.split(":")[0].trim();
            String docId = docSel.split(":")[0].trim();

            Patient patient = patientService.findById(patId);
            Doctor doctor = doctorService.findById(docId);

            String date = txtApptDate.getText().trim();
            String time = txtApptTime.getText().trim();
            String purpose = txtApptPurpose.getText().trim();

            Appointment appt = appointmentService.bookAppointment(patient, doctor, date, time, purpose);
            JOptionPane.showMessageDialog(this, "Appointment Booked Successfully!\nID: " + appt.getAppointmentId(), "Booked", JOptionPane.INFORMATION_MESSAGE);

            refreshAppointmentTable();
        } catch (HospitalException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Booking Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshAppointmentTable() {
        apptTableModel.setRowCount(0);
        for (Appointment a : appointmentService.getAllAppointments()) {
            apptTableModel.addRow(new Object[]{
                    a.getAppointmentId(), a.getPatientId(), a.getDoctorId(),
                    a.getAppointmentDate(), a.getAppointmentTime(),
                    a.getPurpose(), "Rs. " + a.getFee(), a.getStatus().name()
            });
        }
    }

    // =========================================================================
    // TAB 4: ROOMS PANEL
    // =========================================================================
    private JPanel createRoomPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form (West)
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Allocate / Vacate Room"));
        form.setPreferredSize(new Dimension(320, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtRoomNum = new JTextField();
        txtRoomPatientId = new JTextField();

        int row = 0;
        addFormRow(form, gbc, "Room Number *:", txtRoomNum, row++);
        addFormRow(form, gbc, "Patient ID:", txtRoomPatientId, row++);

        JButton btnAllocate = new JButton("Allocate Room");
        btnAllocate.setBackground(new Color(24, 120, 76));
        btnAllocate.setForeground(Color.WHITE);
        btnAllocate.addActionListener(e -> {
            try {
                int rNum = Integer.parseInt(txtRoomNum.getText().trim());
                String patId = txtRoomPatientId.getText().trim();
                if (patId.isEmpty()) throw new HospitalException("Patient ID is required for room allocation.");

                Patient p = patientService.findById(patId);
                if (p == null) throw new HospitalException("Patient not found: " + patId);

                Room r = roomService.allocateRoom(rNum, patId);
                p.setRoomNumber(rNum);
                patientService.update(p);

                // Add room charge to bill
                Bill b = billingService.getBillByPatient(patId);
                if (b != null) {
                    billingService.addRoomCharge(b.getBillId(), r.getType().name(), r.getDailyCharge(), 1);
                }

                refreshRoomTable();
                refreshPatientTable();
                JOptionPane.showMessageDialog(this, "Room " + rNum + " allocated to Patient " + patId, "Allocated", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Room Allocation Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnVacate = new JButton("Vacate Room");
        btnVacate.addActionListener(e -> {
            try {
                int rNum = Integer.parseInt(txtRoomNum.getText().trim());
                Room r = roomService.findById(String.valueOf(rNum));
                if (r != null && !r.getAssignedPatientId().isEmpty()) {
                    Patient p = patientService.findById(r.getAssignedPatientId());
                    if (p != null) {
                        p.setRoomNumber(-1);
                        patientService.update(p);
                    }
                }
                roomService.vacateRoom(rNum);
                refreshRoomTable();
                refreshPatientTable();
                JOptionPane.showMessageDialog(this, "Room " + rNum + " is now vacated and available.", "Vacated", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel bp = new JPanel(new GridLayout(1, 2, 5, 0));
        bp.add(btnAllocate);
        bp.add(btnVacate);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        form.add(bp, gbc);

        panel.add(form, BorderLayout.WEST);

        // Center Table
        String[] cols = {"Room No", "Type", "Status", "Daily Charge", "Floor", "Assigned Patient"};
        roomTableModel = new DefaultTableModel(cols, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        roomTable = new JTable(roomTableModel);
        panel.add(new JScrollPane(roomTable), BorderLayout.CENTER);

        return panel;
    }

    private void refreshRoomTable() {
        roomTableModel.setRowCount(0);
        for (Room r : roomService.getAllRooms()) {
            roomTableModel.addRow(new Object[]{
                    r.getRoomNumber(), r.getType().name(), r.getStatus().name(),
                    "Rs. " + r.getDailyCharge(), r.getFloorNumber(),
                    (r.getAssignedPatientId().isEmpty() ? "None" : r.getAssignedPatientId())
            });
        }
    }

    // =========================================================================
    // TAB 5: BILLING PANEL
    // =========================================================================
    private JPanel createBillingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Controls (West)
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Manage Patient Bill"));
        form.setPreferredSize(new Dimension(340, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cmbBillPatient = new JComboBox<>();
        txtChargeDesc = new JTextField("Lab Test: CBC");
        txtChargeAmount = new JTextField("450.00");
        txtDiscount = new JTextField("10.0");
        txtPaymentMethod = new JTextField("UPI / Cash");

        int row = 0;
        addFormRow(form, gbc, "Select Patient:", cmbBillPatient, row++);
        addFormRow(form, gbc, "Charge Item:", txtChargeDesc, row++);
        addFormRow(form, gbc, "Amount (Rs.):", txtChargeAmount, row++);

        JButton btnAddCharge = new JButton("Add Item Charge");
        btnAddCharge.addActionListener(e -> addChargeAction());
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(btnAddCharge, gbc);

        addFormRow(form, gbc, "Discount %:", txtDiscount, row++);
        JButton btnApplyDiscount = new JButton("Apply Discount");
        btnApplyDiscount.addActionListener(e -> applyDiscountAction());
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(btnApplyDiscount, gbc);

        addFormRow(form, gbc, "Pay Method:", txtPaymentMethod, row++);
        JButton btnPay = new JButton("Process Payment");
        btnPay.setBackground(new Color(24, 120, 76));
        btnPay.setForeground(Color.WHITE);
        btnPay.addActionListener(e -> processPaymentAction());
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(btnPay, gbc);

        JButton btnViewReceipt = new JButton("Display Receipt");
        btnViewReceipt.addActionListener(e -> displayReceiptAction());
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(btnViewReceipt, gbc);

        lblTotalRevenue = new JLabel("Total Revenue: Rs. " + String.format("%.2f", billingService.calculateTotalRevenue()));
        lblTotalRevenue.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTotalRevenue.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        form.add(lblTotalRevenue, gbc);

        panel.add(form, BorderLayout.WEST);

        // Center Receipt Preview
        JPanel receiptPanel = new JPanel(new BorderLayout());
        receiptPanel.setBorder(BorderFactory.createTitledBorder("Live Bill Receipt Preview"));
        txtBillReceipt = new JTextArea();
        txtBillReceipt.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtBillReceipt.setEditable(false);
        txtBillReceipt.setText("Select a patient and click 'Display Receipt' to view the formatted invoice.");
        receiptPanel.add(new JScrollPane(txtBillReceipt), BorderLayout.CENTER);

        panel.add(receiptPanel, BorderLayout.CENTER);
        return panel;
    }

    private void addChargeAction() {
        try {
            String patSel = (String) cmbBillPatient.getSelectedItem();
            if (patSel == null) return;
            String patId = patSel.split(":")[0].trim();
            Bill bill = billingService.getBillByPatient(patId);
            if (bill == null) {
                Patient p = patientService.findById(patId);
                bill = billingService.createBill(p);
            }
            String desc = txtChargeDesc.getText().trim();
            double amt = Double.parseDouble(txtChargeAmount.getText().trim());
            bill.addCharge(desc, amt);
            billingService.saveToFile();
            displayReceiptAction();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid charge details: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void applyDiscountAction() {
        try {
            String patSel = (String) cmbBillPatient.getSelectedItem();
            if (patSel == null) return;
            String patId = patSel.split(":")[0].trim();
            Bill bill = billingService.getBillByPatient(patId);
            if (bill != null) {
                double disc = Double.parseDouble(txtDiscount.getText().trim());
                billingService.applyDiscount(bill.getBillId(), disc);
                displayReceiptAction();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid discount: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void processPaymentAction() {
        String patSel = (String) cmbBillPatient.getSelectedItem();
        if (patSel == null) return;
        String patId = patSel.split(":")[0].trim();
        Bill bill = billingService.getBillByPatient(patId);
        if (bill != null) {
            String method = txtPaymentMethod.getText().trim();
            billingService.markAsPaid(bill.getBillId(), method.isEmpty() ? "Cash" : method);
            lblTotalRevenue.setText("Total Revenue: Rs. " + String.format("%.2f", billingService.calculateTotalRevenue()));
            displayReceiptAction();
            JOptionPane.showMessageDialog(this, "Payment processed successfully!", "Paid", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void displayReceiptAction() {
        String patSel = (String) cmbBillPatient.getSelectedItem();
        if (patSel == null) return;
        String patId = patSel.split(":")[0].trim();
        Bill bill = billingService.getBillByPatient(patId);
        if (bill != null) {
            txtBillReceipt.setText(bill.generateBillReceipt());
        } else {
            txtBillReceipt.setText("No active bill found for patient " + patId);
        }
    }

    // =========================================================================
    // TAB 6: CONCURRENCY & TELEMETRY PANEL (Unit 5)
    // =========================================================================
    private JPanel createConcurrencyPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JButton btnRunThreadCycle = new JButton("Run Thread Life Cycle Demo");
        JButton btnRunBedSync = new JButton("Run Bed Synchronization Demo");
        JButton btnRunVitalsMonitor = new JButton("Start Patient Vitals Thread");
        JButton btnRunPipedStream = new JButton("Run Piped Streams Demo");
        JButton btnClearConsole = new JButton("Clear Console");

        btnRunThreadCycle.addActionListener(e -> runInConsole(() -> ThreadLifecycleDemo.demonstrateThreadLifeCycle()));
        btnRunBedSync.addActionListener(e -> runInConsole(() -> BedAllocationManager.runSynchronizationDemo()));
        btnRunVitalsMonitor.addActionListener(e -> {
            String patSel = (String) cmbBillPatient.getSelectedItem();
            String patId = (patSel != null) ? patSel.split(":")[0].trim() : "PAT1001";
            runInConsole(() -> VitalSignsMonitor.runMonitoringDemo(patId));
        });
        btnRunPipedStream.addActionListener(e -> runInConsole(() -> PipeStreamDemo.runPipedStreamDemo()));
        btnClearConsole.addActionListener(e -> txtConsoleLog.setText(""));

        controlPanel.add(btnRunThreadCycle);
        controlPanel.add(btnRunBedSync);
        controlPanel.add(btnRunVitalsMonitor);
        controlPanel.add(btnRunPipedStream);
        controlPanel.add(btnClearConsole);

        panel.add(controlPanel, BorderLayout.NORTH);

        txtConsoleLog = new JTextArea();
        txtConsoleLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtConsoleLog.setBackground(new Color(25, 25, 25));
        txtConsoleLog.setForeground(new Color(50, 220, 100));
        txtConsoleLog.setEditable(false);
        txtConsoleLog.setText("=== MULTITHREADING, SYNCHRONIZATION & CONCURRENT TELEMETRY CONSOLE ===\n" +
                "Click any demo button above to observe multi-threaded execution in real time.\n\n");

        panel.add(new JScrollPane(txtConsoleLog), BorderLayout.CENTER);
        return panel;
    }

    // =========================================================================
    // TAB 7: REFLECTION & BYTECODE EXPLORER (Unit 1)
    // =========================================================================
    private JPanel createReflectionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        top.add(new JLabel("Inspect Loaded Java Bytecode:"));
        JComboBox<String> cmbClasses = new JComboBox<>(new String[]{
                "hospital.model.Patient",
                "hospital.model.Doctor",
                "hospital.model.Person",
                "hospital.model.Bill",
                "hospital.model.Room",
                "hospital.model.HospitalAnalytics$BedStatistics",
                "hospital.interfaces.Payable",
                "hospital.concurrency.VitalSignsMonitor$HeartRateMonitorThread"
        });
        JButton btnInspect = new JButton("Inspect Class Metadata");
        JButton btnDynamicInvoke = new JButton("Test Dynamic Method Invocation");

        JTextArea txtReflectionOutput = new JTextArea();
        txtReflectionOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtReflectionOutput.setEditable(false);

        btnInspect.addActionListener(e -> {
            String className = (String) cmbClasses.getSelectedItem();
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            PrintStream old = System.out;
            System.setOut(ps);
            BytecodeReflectionDemo.inspectClass(className);
            System.out.flush();
            System.setOut(old);
            txtReflectionOutput.setText(baos.toString());
        });

        btnDynamicInvoke.addActionListener(e -> {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            PrintStream old = System.out;
            System.setOut(ps);
            BytecodeReflectionDemo.demonstrateDynamicInvocation();
            System.out.flush();
            System.setOut(old);
            txtReflectionOutput.setText(baos.toString());
        });

        top.add(cmbClasses);
        top.add(btnInspect);
        top.add(btnDynamicInvoke);

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtReflectionOutput), BorderLayout.CENTER);

        return panel;
    }

    // =========================================================================
    // HELPER METHODS
    // =========================================================================
    private void updateComboBoxes() {
        cmbAssignDoctor.removeAllItems();
        cmbApptDoctor.removeAllItems();
        for (Doctor d : doctorService.getAllDoctors()) {
            String item = d.getId() + ": Dr. " + d.getName() + " (" + d.getSpecialization() + ")";
            cmbAssignDoctor.addItem(item);
            cmbApptDoctor.addItem(item);
        }

        cmbApptPatient.removeAllItems();
        cmbBillPatient.removeAllItems();
        for (Patient p : patientService.getAllPatients()) {
            String item = p.getId() + ": " + p.getName();
            cmbApptPatient.addItem(item);
            cmbBillPatient.addItem(item);
        }
    }

    private void runInConsole(Runnable task) {
        new Thread(() -> {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            PrintStream oldOut = System.out;
            PrintStream oldErr = System.err;
            System.setOut(ps);
            System.setErr(ps);

            task.run();

            System.out.flush();
            System.setOut(oldOut);
            System.setErr(oldErr);

            SwingUtilities.invokeLater(() -> {
                txtConsoleLog.append(baos.toString());
                txtConsoleLog.setCaretPosition(txtConsoleLog.getDocument().getLength());
            });
        }).start();
    }

    private void saveAllData() {
        patientService.saveToFile();
        doctorService.saveToFile();
        appointmentService.saveToFile();
        roomService.saveToFile();
        billingService.saveToFile();
        System.out.println("[INFO] All hospital databases persisted to disk.");
    }

    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            HospitalGUI gui = new HospitalGUI();
            gui.setVisible(true);
        });
    }
}
