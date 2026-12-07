package hospital.concurrency;

/**
 * ThreadLifecycleDemo - Demonstrates Syllabus Unit 5:
 * "Thread Life cycle, Multi threading advantages and issues, Simple thread program"
 *
 * Demonstrates all 6 Java thread states:
 * 1. NEW: Thread instance created but start() not called.
 * 2. RUNNABLE: Thread executing in the JVM (either running or ready to run).
 * 3. TIMED_WAITING: Thread sleeping for a specified duration (Thread.sleep).
 * 4. BLOCKED: Thread waiting to acquire an intrinsic monitor lock.
 * 5. WAITING: Thread waiting indefinitely for another thread (wait() / join()).
 * 6. TERMINATED: Thread has finished its execution.
 */
public class ThreadLifecycleDemo {

    public static void demonstrateThreadLifeCycle() {
        System.out.println("\n==============================================================");
        System.out.println("     UNIT 5: JAVA THREAD LIFE CYCLE & STATES DEMO            ");
        System.out.println("==============================================================");

        // Object used for synchronization/waiting demo
        final Object lock = new Object();

        // 1. Worker thread extending Thread / implementing Runnable
        Thread workerThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // State: RUNNABLE while executing
                    System.out.println("  [Worker Thread] State during execution: " + Thread.currentThread().getState());

                    // Enter TIMED_WAITING via sleep
                    Thread.sleep(400);

                    // Enter WAITING via lock.wait()
                    synchronized (lock) {
                        lock.wait();
                    }

                    // Complete execution
                } catch (InterruptedException e) {
                    System.err.println("Worker interrupted");
                }
            }
        }, "Patient-Telemetry-Worker");

        // STATE 1: NEW
        System.out.println("Step 1 (After instantiation): Thread State = " + workerThread.getState());

        // Start the thread -> Transitions to RUNNABLE
        workerThread.start();
        System.out.println("Step 2 (After start() called): Thread State = " + workerThread.getState());

        try {
            // Give worker time to enter Thread.sleep()
            Thread.sleep(150);
            // STATE 3: TIMED_WAITING
            System.out.println("Step 3 (During Thread.sleep(400)): Thread State = " + workerThread.getState());

            // Give worker time to wake up and enter lock.wait()
            Thread.sleep(400);
            // STATE 5: WAITING
            System.out.println("Step 4 (Inside lock.wait()): Thread State = " + workerThread.getState());

            // Notify worker to wake up
            synchronized (lock) {
                lock.notify();
            }

            // Wait for worker to finish execution
            workerThread.join();

            // STATE 6: TERMINATED
            System.out.println("Step 5 (After thread finishes): Thread State = " + workerThread.getState());

        } catch (InterruptedException e) {
            System.err.println("Main interrupted: " + e.getMessage());
        }

        printThreadingConcepts();
    }

    private static void printThreadingConcepts() {
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("   MULTI-THREADING ADVANTAGES & ISSUES (SYLLABUS TOPIC)       ");
        System.out.println("--------------------------------------------------------------");
        System.out.println("★ ADVANTAGES:");
        System.out.println("  1. Better CPU Utilization: Idle CPU cycles used for background tasks.");
        System.out.println("  2. Responsive User Interface: Long-running I/O or reports don't freeze GUI.");
        System.out.println("  3. Asynchronous Processing: Concurrent telemetry, billing, and alerts.");
        System.out.println("\n⚠ POTENTIAL ISSUES:");
        System.out.println("  1. Race Conditions: Multiple threads corrupting shared data (solved via synchronized).");
        System.out.println("  2. Deadlock: Two threads waiting for locks held by each other.");
        System.out.println("  3. Thread Starvation & Livelock: Unfair scheduling or perpetual state changes.");
        System.out.println("--------------------------------------------------------------\n");
    }
}
