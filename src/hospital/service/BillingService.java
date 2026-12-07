package hospital.service;

import hospital.model.Bill;
import hospital.model.Patient;
import hospital.util.DateUtils;
import hospital.util.FileHandler;
import hospital.util.IDGenerator;

import java.util.*;

/**
 * BillingService - handles billing for patients.
 * Demonstrates: HashMap, Collections, String formatting, Wrapper classes (Double, Integer)
 * Syllabus Topics: Collections, Wrapper Classes, String Handling, Packages
 */
public class BillingService {
    private Map<String, Bill> billMap;           // billId -> Bill
    private Map<String, String> patientBillMap;  // patientId -> billId (latest)
    private static final String DATA_FILE = "data/bills.txt";

    public BillingService() {
        this.billMap = new HashMap<>();
        this.patientBillMap = new HashMap<>();
        loadFromFile();
    }

    public Bill createBill(Patient patient) {
        String billId = IDGenerator.generateBillId();
        Bill bill = new Bill(billId, patient.getId(), DateUtils.getCurrentDate());

        // Add default charges using Double wrapper class (demonstrates autoboxing / Double.valueOf)
        bill.addCharge("Consultation Fee", Double.valueOf(500.00));
        bill.addCharge("Registration Fee", Double.valueOf(100.00));

        billMap.put(billId, bill);
        patientBillMap.put(patient.getId(), billId);
        System.out.println("[SUCCESS] Bill created: " + billId + " for Patient: " + patient.getName());
        saveToFile();
        return bill;
    }

    public void addRoomCharge(String billId, String roomType, double dailyCharge, int days) {
        Bill bill = billMap.get(billId);
        if (bill != null) {
            bill.addCharge("Room Charge (" + roomType + " x " + days + " days)",
                           Double.valueOf(dailyCharge * days));
            System.out.println("[SUCCESS] Room charge added to bill " + billId);
            saveToFile();
        } else {
            System.err.println("[ERROR] Bill not found: " + billId);
        }
    }

    public void addMedicineCharge(String billId, String medicineName, double cost) {
        Bill bill = billMap.get(billId);
        if (bill != null) {
            bill.addCharge("Medicine: " + medicineName, Double.valueOf(cost));
            saveToFile();
        }
    }

    public void addLabCharge(String billId, String testName, double cost) {
        Bill bill = billMap.get(billId);
        if (bill != null) {
            bill.addCharge("Lab Test: " + testName, Double.valueOf(cost));
            saveToFile();
        }
    }

    public void applyDiscount(String billId, double discountPercent) {
        Bill bill = billMap.get(billId);
        if (bill != null) {
            bill.setDiscount(discountPercent);
            System.out.println("[SUCCESS] Discount of " + discountPercent + "% applied to bill " + billId);
            saveToFile();
        }
    }

    public void markAsPaid(String billId, String paymentMethod) {
        Bill bill = billMap.get(billId);
        if (bill != null) {
            bill.setPaid(true);
            bill.setPaymentMethod(paymentMethod);
            System.out.println("[SUCCESS] Bill " + billId + " marked as PAID via " + paymentMethod);
            saveToFile();
        } else {
            System.err.println("[ERROR] Bill not found: " + billId);
        }
    }

    public void printBill(String billId) {
        Bill bill = billMap.get(billId);
        if (bill != null) {
            System.out.println(bill.generateBillReceipt());
        } else {
            System.err.println("[ERROR] Bill not found: " + billId);
        }
    }

    public Bill getBillByPatient(String patientId) {
        String billId = patientBillMap.get(patientId);
        if (billId != null) return billMap.get(billId);
        return null;
    }

    public Bill getBillById(String billId) {
        return billMap.get(billId);
    }

    public void displayAllBills() {
        if (billMap.isEmpty()) {
            System.out.println("  No bills generated.");
            return;
        }
        System.out.println("\n==============================================================");
        System.out.println("                        ALL BILLS                             ");
        System.out.println("==============================================================");
        for (Bill b : billMap.values()) {
            System.out.println("  " + b);
        }
        System.out.println("  Total Bills: " + billMap.size());
    }

    // Calculate total revenue (demonstrates Wrapper class iteration & unboxing)
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Bill bill : billMap.values()) {
            if (bill.isPaid()) {
                total += bill.getFinalAmount();
            }
        }
        return total;
    }

    public Map<String, Bill> getAllBills() {
        return Collections.unmodifiableMap(billMap);
    }

    public void saveToFile() {
        FileHandler.ensureDirectoryExists("data");
        List<String> lines = new ArrayList<>();
        for (Bill b : billMap.values()) lines.add(b.toFileString());
        FileHandler.writeLines(DATA_FILE, lines);
    }

    public void loadFromFile() {
        billMap.clear();
        patientBillMap.clear();
        List<String> lines = FileHandler.readLines(DATA_FILE);
        for (String line : lines) {
            try {
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 7) {
                    Bill b = new Bill(parts[0], parts[1], parts[2]);
                    if (!parts[3].equals("NONE")) {
                        String[] items = parts[3].split(";");
                        for (String item : items) {
                            String[] kv = item.split(":");
                            if (kv.length == 2) {
                                b.addCharge(kv[0], Double.valueOf(Double.parseDouble(kv[1])));
                            }
                        }
                    }
                    b.setDiscount(Double.parseDouble(parts[4]));
                    b.setPaid(Boolean.parseBoolean(parts[5]));
                    b.setPaymentMethod(parts[6]);
                    billMap.put(b.getBillId(), b);
                    patientBillMap.put(b.getPatientId(), b.getBillId());
                }
            } catch (Exception e) {
                // Ignore parse errors on corrupted lines
            }
        }
        if (!billMap.isEmpty()) {
            System.out.println("[INFO] Loaded " + billMap.size() + " bills from file.");
        }
    }
}
