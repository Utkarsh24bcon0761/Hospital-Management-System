package hospital.concurrency;

import java.util.Random;

/**
 * VitalSignsMonitor - Demonstrates Syllabus Unit 5:
 * "Simple thread program: Extending Thread and Implementing Runnable"
 */
public class VitalSignsMonitor {

    // =========================================================================
    // APPROACH 1: Extending Thread class
    // =========================================================================
    public static class HeartRateMonitorThread extends Thread {
        private String patientId;
        private volatile boolean running = true;
        private Random random = new Random();

        public HeartRateMonitorThread(String patientId) {
            super("HeartRateMonitor-" + patientId);
            this.patientId = patientId;
        }

        public void stopMonitoring() {
            this.running = false;
        }

        @Override
        public void run() {
            System.out.println("  [" + getName() + "] Started monitoring patient " + patientId);
            int cycles = 0;
            while (running && cycles < 4) {
                // Heart rate simulation (60 - 100 bpm)
                int heartRate = 65 + random.nextInt(35);
                System.out.println("  [" + getName() + "] Patient " + patientId + " Heart Rate: " + heartRate + " bpm");
                cycles++;
                try {
                    Thread.sleep(300); // 300ms interval
                } catch (InterruptedException e) {
                    System.out.println("  [" + getName() + "] Interrupted.");
                    break;
                }
            }
            System.out.println("  [" + getName() + "] Completed monitoring cycle.");
        }
    }

    // =========================================================================
    // APPROACH 2: Implementing Runnable interface
    // =========================================================================
    public static class OxygenSensorWorker implements Runnable {
        private String patientId;
        private volatile boolean running = true;
        private Random random = new Random();

        public OxygenSensorWorker(String patientId) {
            this.patientId = patientId;
        }

        public void stopWorker() {
            this.running = false;
        }

        @Override
        public void run() {
            String threadName = Thread.currentThread().getName();
            System.out.println("  [" + threadName + "] SpO2 sensor active for patient " + patientId);
            int cycles = 0;
            while (running && cycles < 4) {
                // SpO2 simulation (94 - 100%)
                int spo2 = 95 + random.nextInt(5);
                System.out.println("  [" + threadName + "] Patient " + patientId + " SpO2: " + spo2 + "%");
                cycles++;
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    System.out.println("  [" + threadName + "] Interrupted.");
                    break;
                }
            }
            System.out.println("  [" + threadName + "] Sensor worker completed.");
        }
    }

    public static void runMonitoringDemo(String patientId) {
        System.out.println("\n--- Concurrent Patient Vitals Monitoring ---");
        // Start Thread extension
        HeartRateMonitorThread hrThread = new HeartRateMonitorThread(patientId);

        // Start Runnable implementation wrapped in Thread
        Thread o2Thread = new Thread(new OxygenSensorWorker(patientId), "OxygenWorker-" + patientId);

        hrThread.start();
        o2Thread.start();

        try {
            hrThread.join();
            o2Thread.join();
        } catch (InterruptedException e) {
            System.err.println("Monitoring demo interrupted");
        }
    }
}
