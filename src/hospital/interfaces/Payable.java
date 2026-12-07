package hospital.interfaces;

/**
 * Interface: Payable
 * Demonstrates: Interface with multiple methods, interface constants
 * Syllabus Topic: Interfaces in Java
 */
public interface Payable {
    double TAX_RATE = 0.18; // interface constant (implicitly public static final)

    double calculateSalary();
    double calculateTax();
    String getPaymentDetails();

    // Default method (Java 8+)
    default double getNetPay() {
        return calculateSalary() - calculateTax();
    }
}
