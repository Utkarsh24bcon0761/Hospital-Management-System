package hospital.model;

import hospital.interfaces.Payable;

/**
 * Nurse class - extends Person, implements Payable
 * Demonstrates: Inheritance, Interface implementation, Method Overriding
 * Syllabus Topics: Inheritance, Polymorphism, Interfaces
 */
public class Nurse extends Person implements Payable {
    private static final long serialVersionUID = 1003L;

    private String department;
    private String shift;
    private double baseSalary;
    private int yearsOfService;
    private String assignedWard;

    public Nurse() {
        super();
        this.department = "General";
        this.shift = "Morning";
        this.baseSalary = 25000.0;
        this.yearsOfService = 0;
        this.assignedWard = "Ward A";
    }

    public Nurse(String id, String name, int age, String gender,
                 String contactNumber, String email, String address,
                 String department, String shift, double baseSalary, int yearsOfService, String assignedWard) {
        super(id, name, age, gender, contactNumber, email, address);
        this.department = department;
        this.shift = shift;
        this.baseSalary = baseSalary;
        this.yearsOfService = yearsOfService;
        this.assignedWard = assignedWard;
    }

    @Override
    public double calculateSalary() {
        double serviceBonus = yearsOfService * 500.0;
        return baseSalary + serviceBonus;
    }

    @Override
    public double calculateTax() {
        return calculateSalary() * TAX_RATE;
    }

    @Override
    public String getPaymentDetails() {
        return String.format("Nurse %s | Base: Rs.%.2f | Net Pay: Rs.%.2f",
                getName(), baseSalary, getNetPay());
    }

    @Override
    public String getRole() { return "Nurse"; }

    @Override
    public String toFileString() {
        return getId() + "," + getName() + "," + getAge() + "," + getGender() + ","
             + getContactNumber() + "," + getEmail() + "," + getAddress() + ","
             + department + "," + shift + "," + baseSalary + "," + yearsOfService + "," + assignedWard;
    }

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public int getYearsOfService() { return yearsOfService; }
    public void setYearsOfService(int yearsOfService) { this.yearsOfService = yearsOfService; }

    public String getAssignedWard() { return assignedWard; }
    public void setAssignedWard(String assignedWard) { this.assignedWard = assignedWard; }

    @Override
    public String toString() {
        return super.toString() + " | Dept: " + department + " | Shift: " + shift + " | Ward: " + assignedWard;
    }
}
