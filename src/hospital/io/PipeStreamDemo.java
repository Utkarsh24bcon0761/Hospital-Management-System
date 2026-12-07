package hospital.io;

import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

/**
 * PipeStreamDemo - Demonstrates Syllabus Unit 4:
 * "Filter and pipe streams" and Unit 5: "Multi threading"
 *
 * Connects a Producer Thread (ICU Sensor Transmitter) to a Consumer Thread
 * (Doctor's ICU Central Monitor) through a PipedOutputStream and PipedInputStream.
 */
public class PipeStreamDemo {

    public static void runPipedStreamDemo() {
        System.out.println("\n==============================================================");
        System.out.println("  UNIT 4 & 5: PIPED STREAMS CONCURRENT DATA TRANSMISSION       ");
        System.out.println("==============================================================");

        try {
            // Create piped pair
            final PipedOutputStream outputStream = new PipedOutputStream();
            final PipedInputStream inputStream = new PipedInputStream(outputStream); // connected!

            // 1. Producer Thread (Writing to PipedOutputStream)
            Thread sensorProducerThread = new Thread(new Runnable() {
                @Override
                public void run() {
                    String[] alerts = {
                        "ICU-Bed-01: HeartRate=78bpm, SpO2=99%",
                        "ICU-Bed-02: HeartRate=115bpm, SpO2=91% [WARNING: Low SpO2]",
                        "ICU-Bed-03: HeartRate=65bpm, SpO2=98% [NORMAL]",
                        "EOF"
                    };

                    try {
                        for (String alert : alerts) {
                            outputStream.write(alert.getBytes());
                            outputStream.write('\n'); // delimiter
                            outputStream.flush();
                            Thread.sleep(300); // simulate periodic telemetry
                        }
                    } catch (IOException | InterruptedException e) {
                        System.err.println("[Sensor Thread Error] " + e.getMessage());
                    } finally {
                        try {
                            outputStream.close();
                        } catch (IOException e) {
                            // ignore
                        }
                    }
                }
            }, "ICU-Sensor-Producer");

            // 2. Consumer Thread (Reading from PipedInputStream)
            Thread monitorConsumerThread = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        StringBuilder buffer = new StringBuilder();
                        int data;
                        while ((data = inputStream.read()) != -1) {
                            char ch = (char) data;
                            if (ch == '\n') {
                                String line = buffer.toString();
                                buffer.setLength(0);
                                if (line.equals("EOF")) break;
                                System.out.println("  [Nurse Central Station Piped Reader] RECEIVED: " + line);
                            } else {
                                buffer.append(ch);
                            }
                        }
                    } catch (IOException e) {
                        System.err.println("[Monitor Thread Error] " + e.getMessage());
                    } finally {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            // ignore
                        }
                    }
                }
            }, "Nurse-Monitor-Consumer");

            // Start threads
            sensorProducerThread.start();
            monitorConsumerThread.start();

            // Wait for both to complete
            sensorProducerThread.join();
            monitorConsumerThread.join();

            System.out.println("[SUCCESS] Piped InputStream & OutputStream communication complete.\n");

        } catch (IOException | InterruptedException e) {
            System.err.println("[ERROR] Pipe stream demo failed: " + e.getMessage());
        }
    }
}
