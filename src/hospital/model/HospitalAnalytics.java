package hospital.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * HospitalAnalytics - Demonstrates Syllabus Unit 2:
 * "Static classes, Inner classes, Local inner classes, Anonymous inner classes"
 * and Unit 1: "Arrays (2D and multi-dimensional arrays)"
 */
public class HospitalAnalytics {
    private String hospitalName;
    private String registrationCode;

    // 2D Array: Hospital Ward Bed Grid (Floor x Bed Number) - Unit 1: Arrays
    private int[][] bedOccupancyMatrix; // 1 = Occupied, 0 = Vacant

    public HospitalAnalytics(String hospitalName, String registrationCode, int floors, int bedsPerFloor) {
        this.hospitalName = hospitalName;
        this.registrationCode = registrationCode;
        this.bedOccupancyMatrix = new int[floors][bedsPerFloor];
    }

    public void setBedOccupied(int floor, int bed, boolean occupied) {
        if (floor >= 0 && floor < bedOccupancyMatrix.length &&
            bed >= 0 && bed < bedOccupancyMatrix[floor].length) {
            bedOccupancyMatrix[floor][bed] = occupied ? 1 : 0;
        }
    }

    public void displayBedMatrix() {
        System.out.println("\n--- 2D Array: Bed Occupancy Matrix (Floors x Beds) ---");
        for (int i = 0; i < bedOccupancyMatrix.length; i++) {
            System.out.print("Floor " + (i + 1) + ": [ ");
            for (int j = 0; j < bedOccupancyMatrix[i].length; j++) {
                System.out.print((bedOccupancyMatrix[i][j] == 1 ? "OCCUPIED" : "VACANT") + " ");
            }
            System.out.println("]");
        }
    }

    // =========================================================================
    // 1. STATIC NESTED CLASS (Syllabus: "Static classes")
    // =========================================================================
    public static class BedStatistics {
        private int totalBeds;
        private int occupiedBeds;
        private int vacantBeds;

        public BedStatistics(int total, int occupied) {
            this.totalBeds = total;
            this.occupiedBeds = occupied;
            this.vacantBeds = total - occupied;
        }

        public double getOccupancyPercentage() {
            if (totalBeds == 0) return 0.0;
            return ((double) occupiedBeds / totalBeds) * 100.0;
        }

        @Override
        public String toString() {
            return String.format("Bed Statistics [Total: %d, Occupied: %d, Vacant: %d, Occupancy: %.2f%%]",
                    totalBeds, occupiedBeds, vacantBeds, getOccupancyPercentage());
        }
    }

    public BedStatistics calculateBedStatistics() {
        int total = 0;
        int occupied = 0;
        for (int[] floor : bedOccupancyMatrix) {
            for (int bed : floor) {
                total++;
                if (bed == 1) occupied++;
            }
        }
        return new BedStatistics(total, occupied);
    }

    // =========================================================================
    // 2. MEMBER INNER CLASS (Syllabus: "Inner classes")
    // Can access outer class private members (hospitalName, registrationCode)
    // =========================================================================
    public class AuditReport {
        private String auditorName;
        private String auditDate;

        public AuditReport(String auditorName, String auditDate) {
            this.auditorName = auditorName;
            this.auditDate = auditDate;
        }

        public void printAuditSummary() {
            // Accessing outer class private members directly
            System.out.println("\n--- MEMBER INNER CLASS: Audit Report ---");
            System.out.println("Hospital          : " + hospitalName + " (Code: " + registrationCode + ")");
            System.out.println("Auditor           : " + auditorName);
            System.out.println("Audit Date        : " + auditDate);
            System.out.println("Compliance Status : PASSED ISO-9001 Healthcare Standards");
        }
    }

    // =========================================================================
    // 3. LOCAL INNER CLASS (Class defined inside a method)
    // =========================================================================
    public void generateMonthlyFinancialSummary(double totalRevenue, double totalExpenses) {
        // Local class inside method
        class FinancialCalculator {
            private double revenue;
            private double expenses;

            FinancialCalculator(double r, double e) {
                this.revenue = r;
                this.expenses = e;
            }

            double getNetProfit() {
                return revenue - expenses;
            }

            double getProfitMargin() {
                return (revenue > 0) ? (getNetProfit() / revenue) * 100.0 : 0.0;
            }

            void display() {
                System.out.println("\n--- LOCAL INNER CLASS: Financial Summary ---");
                System.out.println(String.format("Gross Revenue : Rs. %.2f", revenue));
                System.out.println(String.format("Expenses      : Rs. %.2f", expenses));
                System.out.println(String.format("Net Margin    : Rs. %.2f (%.2f%%)", getNetProfit(), getProfitMargin()));
            }
        }

        FinancialCalculator calc = new FinancialCalculator(totalRevenue, totalExpenses);
        calc.display();
    }

    // =========================================================================
    // 4. ANONYMOUS INNER CLASS (Class defined without a name)
    // =========================================================================
    public static void sortPatientsByAge(List<Patient> patients) {
        // Anonymous inner class implementing Comparator<Patient>
        Collections.sort(patients, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                // Wrapper class comparison
                return Integer.compare(p1.getAge(), p2.getAge());
            }
        });
        System.out.println("\n[INFO] Patients sorted by age using ANONYMOUS INNER CLASS.");
    }
}
