package hospital.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Bill class - handles billing for patients.
 * Demonstrates: HashMap, Math class, String formatting, Wrapper classes (Double), Serializable
 * Syllabus Topics: Collections (HashMap), Wrapper Classes, String Handling, Unit 4 Serialization
 */
public class Bill implements Serializable {
    private static final long serialVersionUID = 1007L;

    private String billId;
    private String patientId;
    private String billDate;
    private Map<String, Double> charges;  // HashMap usage with Wrapper Class Double
    private double discount;
    private boolean isPaid;
    private String paymentMethod;

    public Bill() {
        this.billId = "";
        this.patientId = "";
        this.billDate = "";
        this.charges = new HashMap<>();
        this.discount = 0.0;
        this.isPaid = false;
        this.paymentMethod = "Unpaid";
    }

    public Bill(String billId, String patientId, String billDate) {
        this.billId = billId;
        this.patientId = patientId;
        this.billDate = billDate;
        this.charges = new HashMap<>();
        this.discount = 0.0;
        this.isPaid = false;
        this.paymentMethod = "Unpaid";
    }

    public void addCharge(String description, Double amount) {
        // Wrapper class usage: Double (autoboxing)
        charges.put(description, amount);
    }

    public double getSubTotal() {
        double total = 0.0;
        for (Double amount : charges.values()) {   // Wrapper class auto-unboxing
            if (amount != null) {
                total += amount.doubleValue();
            }
        }
        return total;
    }

    public double getDiscountAmount() {
        return getSubTotal() * (discount / 100.0);
    }

    public double getTotalAmount() {
        return getSubTotal() - getDiscountAmount();
    }

    public double getTaxAmount() {
        return getTotalAmount() * 0.05;  // 5% GST
    }

    public double getFinalAmount() {
        return getTotalAmount() + getTaxAmount();
    }

    public String generateBillReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n===================================================\n");
        sb.append("              CITY HOSPITAL BILL RECEIPT            \n");
        sb.append("===================================================\n");
        sb.append("Bill ID     : ").append(billId).append("\n");
        sb.append("Patient ID  : ").append(patientId).append("\n");
        sb.append("Bill Date   : ").append(billDate).append("\n");
        sb.append("---------------------------------------------------\n");
        sb.append(String.format("%-32s %15s%n", "DESCRIPTION", "AMOUNT (INR)"));
        sb.append("---------------------------------------------------\n");
        for (Map.Entry<String, Double> entry : charges.entrySet()) {
            sb.append(String.format("%-32s Rs.%11.2f%n", entry.getKey(), entry.getValue()));
        }
        sb.append("---------------------------------------------------\n");
        sb.append(String.format("%-32s Rs.%11.2f%n", "Sub Total", getSubTotal()));
        sb.append(String.format("%-32s %15s%n", "Discount (" + discount + "%)", "- Rs." + String.format("%.2f", getDiscountAmount())));
        sb.append(String.format("%-32s Rs.%11.2f%n", "Taxable Amount", getTotalAmount()));
        sb.append(String.format("%-32s Rs.%11.2f%n", "GST (5%)", getTaxAmount()));
        sb.append("===================================================\n");
        sb.append(String.format("%-32s Rs.%11.2f%n", "TOTAL PAYABLE", getFinalAmount()));
        sb.append("===================================================\n");
        sb.append("Payment Status : ").append(isPaid ? "PAID (via " + paymentMethod + ")" : "PENDING / UNPAID").append("\n");
        sb.append("===================================================\n");
        return sb.toString();
    }

    public String toFileString() {
        StringBuilder chargesStr = new StringBuilder();
        for (Map.Entry<String, Double> e : charges.entrySet()) {
            chargesStr.append(e.getKey()).append(":").append(e.getValue()).append(";");
        }
        return billId + "|" + patientId + "|" + billDate + "|" + (chargesStr.length() == 0 ? "NONE" : chargesStr.toString()) + "|" + discount + "|" + isPaid + "|" + paymentMethod;
    }

    // Getters and Setters
    public String getBillId() { return billId; }
    public void setBillId(String billId) { this.billId = billId; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getBillDate() { return billDate; }
    public void setBillDate(String billDate) { this.billDate = billDate; }

    public Map<String, Double> getCharges() { return charges; }

    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }

    public boolean isPaid() { return isPaid; }
    public void setPaid(boolean paid) { isPaid = paid; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    @Override
    public String toString() {
        return "Bill[" + billId + "] Patient: " + patientId + " | Total: Rs." + String.format("%.2f", getFinalAmount()) + " | Paid: " + isPaid;
    }
}
