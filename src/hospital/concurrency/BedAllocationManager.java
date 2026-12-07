package hospital.concurrency;

import hospital.exception.HospitalException;

/**
 * BedAllocationManager - Demonstrates Syllabus Unit 5:
 * "Thread synchronization, synchronized methods, synchronized blocks, wait/notify"
 *
 * Multiple threads (Emergency Ward, Outpatient Clinic, Surgery Dept)
 * attempt to concurrently reserve beds from a limited ICU bed pool.
 */
public class BedAllocationManager {
    private int availableBeds;
    private final int totalBeds;
    private final Object lock = new Object(); // Custom lock object for synchronized block

    public BedAllocationManager(int initialBeds) {
        this.availableBeds = initialBeds;
        this.totalBeds = initialBeds;
    }

    // =========================================================================
    // 1. SYNCHRONIZED METHOD: Guarantees mutual exclusion across threads
    // =========================================================================
    public synchronized boolean allocateBedSynchronizedMethod(String department, String patientName) {
        System.out.println("  [" + department + "] Requesting bed for " + patientName
                + " (Available before: " + availableBeds + ")");

        if (availableBeds > 0) {
            // Simulate processing time where a race condition would occur if unsynchronized
            try {
                Thread.sleep(80);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            availableBeds--;
            System.out.println("  ✓ [" + department + "] BED ALLOCATED to " + patientName
                    + " (Remaining beds: " + availableBeds + ")");
            return true;
        } else {
            System.out.println("  ✗ [" + department + "] ALLOCATION FAILED for " + patientName + " - NO BEDS AVAILABLE!");
            return false;
        }
    }

    // =========================================================================
    // 2. SYNCHRONIZED BLOCK: Locks on a specific object for fine-grained concurrency
    // =========================================================================
    public void releaseBedSynchronizedBlock(String department, String patientName) {
        synchronized (lock) {
            if (availableBeds < totalBeds) {
                availableBeds++;
                System.out.println("  ↩ [" + department + "] Bed released by " + patientName
                        + " (Available now: " + availableBeds + ")");
                // Notify any waiting threads that a bed is now available
                lock.notifyAll();
            }
        }
    }

    // =========================================================================
    // 3. INTER-THREAD COMMUNICATION (wait() and notify())
    // Wait until a bed becomes free
    // =========================================================================
    public void waitForBedAndAllocate(String department, String patientName) {
        synchronized (lock) {
            while (availableBeds == 0) {
                try {
                    System.out.println("  ⌛ [" + department + "] " + patientName
                            + " is WAITING in emergency queue (0 beds)...");
                    lock.wait(); // Thread releases lock and waits
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            availableBeds--;
            System.out.println("  ★ [" + department + "] WAITING OVER! Bed secured for " + patientName
                    + " (Remaining: " + availableBeds + ")");
        }
    }

    public int getAvailableBeds() {
        return availableBeds;
    }

    // =========================================================================
    // DEMONSTRATION RUNNER
    // =========================================================================
    public static void runSynchronizationDemo() {
        System.out.println("\n==============================================================");
        System.out.println("     UNIT 5: THREAD SYNCHRONIZATION & CONCURRENT BOOKING       ");
        System.out.println("==============================================================");

        // Pool of only 2 beds
        final BedAllocationManager pool = new BedAllocationManager(2);

        // Create 3 concurrent department threads attempting to book 2 beds
        Thread emergencyDept = new Thread(new Runnable() {
            @Override
            public void run() {
                pool.allocateBedSynchronizedMethod("Emergency ICU", "Patient-A");
            }
        }, "Thread-Emergency");

        Thread outpatientDept = new Thread(new Runnable() {
            @Override
            public void run() {
                pool.allocateBedSynchronizedMethod("Outpatient Clinic", "Patient-B");
            }
        }, "Thread-Outpatient");

        Thread surgeryDept = new Thread(new Runnable() {
            @Override
            public void run() {
                pool.allocateBedSynchronizedMethod("Surgery Ward", "Patient-C");
            }
        }, "Thread-Surgery");

        emergencyDept.start();
        outpatientDept.start();
        surgeryDept.start();

        try {
            emergencyDept.join();
            outpatientDept.join();
            surgeryDept.join();
        } catch (InterruptedException e) {
            System.err.println("Demo interrupted");
        }

        System.out.println("[INFO] Thread Synchronization demo successfully executed without race conditions.\n");
    }
}
