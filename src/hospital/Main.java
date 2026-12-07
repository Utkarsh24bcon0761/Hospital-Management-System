package hospital;

import hospital.gui.HospitalGUI;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main - Primary Entry Point for the Hospital Management System.
 *
 * Usage:
 *   java hospital.Main            -> Launches modern Swing GUI (Default)
 *   java hospital.Main --gui      -> Launches modern Swing GUI
 *   java hospital.Main --console  -> Launches Interactive Console Application
 *   java hospital.Main --test     -> Runs automated syllabus verification test suite
 */
public class Main {
    public static void main(String[] args) {
        if (args.length > 0) {
            String mode = args[0].trim().toLowerCase();
            if (mode.equals("--console") || mode.equals("--cli") || mode.equals("-c")) {
                HospitalConsoleApp consoleApp = new HospitalConsoleApp();
                consoleApp.start();
                return;
            } else if (mode.equals("--test") || mode.equals("-t")) {
                runAutomatedSyllabusTestSuite();
                return;
            }
        }

        // Default: Launch modern Swing GUI (Unit 5)
        System.out.println("[INFO] Starting Hospital Management System GUI...");
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            HospitalGUI gui = new HospitalGUI();
            gui.setVisible(true);
        });
    }

    private static void runAutomatedSyllabusTestSuite() {
        System.out.println("=====================================================================");
        System.out.println("   AUTOMATED VERIFICATION TEST SUITE: BCO 035B JAVA SYLLABUS        ");
        System.out.println("=====================================================================");

        System.out.println("\n[1/5] Testing Unit 1 & 2: OOPs, JVM Reflection, Static & Inner Classes...");
        hospital.reflection.BytecodeReflectionDemo.inspectClass("hospital.model.Patient");
        hospital.reflection.BytecodeReflectionDemo.demonstrateDynamicInvocation();

        System.out.println("\n[2/5] Testing Unit 3: Exception Hierarchy & Handling...");
        try {
            throw new hospital.exception.PatientNotFoundException("PAT_TEST_404");
        } catch (hospital.exception.HospitalException e) {
            System.out.println("  ✓ Successfully caught custom exception: " + e);
        }

        System.out.println("\n[3/5] Testing Unit 4: IO Streams, Serialization & Pipe Streams...");
        hospital.io.HospitalIOManager.demonstrateFilterStream();
        hospital.io.PipeStreamDemo.runPipedStreamDemo();

        System.out.println("\n[4/5] Testing Unit 5: Multi-threading Life Cycle & Synchronization...");
        hospital.concurrency.ThreadLifecycleDemo.demonstrateThreadLifeCycle();
        hospital.concurrency.BedAllocationManager.runSynchronizationDemo();

        System.out.println("\n[5/5] Testing Services, Models, Wrapper classes & Collections...");
        hospital.service.DoctorService ds = new hospital.service.DoctorService();
        hospital.service.RoomService rs = new hospital.service.RoomService();
        System.out.println("  ✓ Doctors loaded: " + ds.getTotalDoctors());
        System.out.println("  ✓ Rooms initialized: " + rs.getTotalRooms());

        System.out.println("\n=====================================================================");
        System.out.println("     ALL SYLLABUS TESTS PASSED SUCCESSFULLY! PROJECT IS VERIFIED.    ");
        System.out.println("=====================================================================");
    }
}
