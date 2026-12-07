# Hospital Management System (Java OOP & Swing Architecture)
**Course:** BCO 035B - Programming in Java (3:0:0 [3])  
**Target Environment:** Java SE (Compatible with JDK 8 through JDK 26)  
**Architecture:** Fully Modular Object-Oriented System with Swing GUI, AWT Applet Compatibility, Multi-Threading, Streams/IO, and JVM Reflection

---

## 📋 Comprehensive Syllabus Mapping (BCO 035B)

This project was built to **strictly conform** to all 5 Units of the official Java programming syllabus:

### 🔹 UNIT 1: Java Fundamentals
| Syllabus Topic | Implementation in Project | Source File |
| :--- | :--- | :--- |
| **Features of Java** | Object-Oriented, Platform-Independent Bytecode, Robust Exception handling, Multi-threaded telemetry, Secure encapsulation | Entire codebase |
| **OOPs Concepts** | Encapsulation (`private`/`protected` fields, getters/setters), Abstraction (`Person`, `Manageable`), Inheritance (`Patient`, `Doctor` extending `Person`), Polymorphism (method overriding `toString()`, `calculateSalary()`, `getRole()`, dynamic binding) | `src/hospital/model/` |
| **JVM, Bytecode Interpretation & Reflection** | Runtime class inspection, Constructor/Field/Method discovery, Modifier extraction, Dynamic runtime method invocation via `Class.forName()` | [BytecodeReflectionDemo.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/reflection/BytecodeReflectionDemo.java) |
| **Data Types & Variables** | Primitive data types (`int`, `double`, `boolean`, `long`, `char`, `byte`) and Reference types | `src/hospital/model/` |
| **Arrays (1D & 2D)** | 2D Bed Matrix (`int[][] bedOccupancyMatrix`) representing hospital floors & bed occupancy | [HospitalAnalytics.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/model/HospitalAnalytics.java) |
| **Expressions & Operators** | Arithmetic, Relational, Logical, Ternary (`condition ? a : b`), Assignment, Bitwise | `src/hospital/model/Bill.java`, `Doctor.java` |
| **Control Structures** | `if-else`, `switch-case`, `for`, enhanced for-each, `while`, `do-while`, `break`, `continue` | [HospitalConsoleApp.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/HospitalConsoleApp.java) |
| **Objects & Classes** | Rich domain model: `Person`, `Patient`, `Doctor`, `Nurse`, `Room`, `Appointment`, `Bill`, `MedicalRecord` | `src/hospital/model/` |

---

### 🔹 UNIT 2: Java Classes
| Syllabus Topic | Implementation in Project | Source File |
| :--- | :--- | :--- |
| **Abstract Classes** | `abstract class Person` defines abstract contract methods: `getRole()`, `toFileString()` | [Person.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/model/Person.java) |
| **Static Classes / Nested Classes** | `public static class BedStatistics` encapsulates bed occupancy analytics without requiring outer class instance | [HospitalAnalytics.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/model/HospitalAnalytics.java) |
| **Inner Classes** | 1. **Member Inner Class:** `AuditReport` accessing outer private hospital members<br>2. **Local Inner Class:** `FinancialCalculator` inside method<br>3. **Anonymous Inner Class:** Event listeners and `Comparator<Patient>` sorting | [HospitalAnalytics.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/model/HospitalAnalytics.java), `HospitalGUI.java` |
| **Packages** | Modular package hierarchy: `hospital`, `hospital.model`, `hospital.service`, `hospital.interfaces`, `hospital.exception`, `hospital.util`, `hospital.io`, `hospital.concurrency`, `hospital.reflection`, `hospital.gui` | `src/hospital/` |
| **Wrapper Classes** | `Integer.parseInt()`, `Double.valueOf()`, `Boolean.parseBoolean()`, Autoboxing and Auto-unboxing in collections and billing | [BillingService.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/service/BillingService.java), `RoomService.java` |
| **Interfaces** | `Manageable<T>` (CRUD interface), `Payable` (with interface constant `TAX_RATE = 0.18` & default method `getNetPay()`), `Reportable` (reporting contract) | [Payable.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/interfaces/Payable.java), `Reportable.java`, `Manageable.java` |
| **`this` and `super`** | Constructor chaining (`this(...)`, `super(...)`), accessing superclass constructors and methods (`super.toString()`) | `src/hospital/model/` |
| **Access Control** | Granular encapsulation using `public`, `protected` (inherited state), package-private, and `private` fields | Entire model layer |

---

### 🔹 UNIT 3: Exception Handling
| Syllabus Topic | Implementation in Project | Source File |
| :--- | :--- | :--- |
| **Exception as Objects & Hierarchy** | Rooted in `java.lang.Throwable` -> `Exception` -> Custom `HospitalException` base class | [HospitalException.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/exception/HospitalException.java) |
| **Custom User-Defined Exceptions** | `PatientNotFoundException`, `DoctorNotFoundException`, `RoomNotAvailableException`, `InvalidDataException` with custom error codes and payload fields | `src/hospital/exception/` |
| **`try`, `catch`, `finally`** | Robust error handling, multi-catch blocks (`catch (NumberFormatException \| NullPointerException e)`), guaranteed `finally` cleanup | `PatientService.java`, `HospitalConsoleApp.java` |
| **`throw` and `throws`** | Explicit error raising using `throw new PatientNotFoundException(...)` and method signature contracts via `throws HospitalException` | `AppointmentService.java`, `RoomService.java` |

---

### 🔹 UNIT 4: IO Package
| Syllabus Topic | Implementation in Project | Source File |
| :--- | :--- | :--- |
| **Input Streams & Output Streams** | `FileInputStream`, `FileOutputStream`, `DataInputStream`, `DataOutputStream` for raw binary telemetry data | [HospitalIOManager.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/io/HospitalIOManager.java) |
| **Object Serialization & De-serialization** | `ObjectOutputStream.writeObject()` and `ObjectInputStream.readObject()` preserving object graphs with `Serializable` and `serialVersionUID` | [HospitalIOManager.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/io/HospitalIOManager.java) |
| **Sample Programs on IO Files** | `BufferedReader`, `BufferedWriter`, `FileReader`, `FileWriter`, `PrintWriter` with automatic resource management (`try-with-resources`) | [FileHandler.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/util/FileHandler.java), `HospitalIOManager.java` |
| **Filter & Pipe Streams** | 1. **Filter Stream:** `UpperCaseFilterOutputStream` extending `FilterOutputStream`, `BufferedInputStream` extending `FilterInputStream`<br>2. **Pipe Stream:** `PipedInputStream` and `PipedOutputStream` transmitting ICU patient vital telemetry concurrently across threads | [PipeStreamDemo.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/io/PipeStreamDemo.java), `HospitalIOManager.java` |

---

### 🔹 UNIT 5: Multi-Threading & GUI
| Syllabus Topic | Implementation in Project | Source File |
| :--- | :--- | :--- |
| **Thread Life Cycle** | Explicit demonstration and verification of all 6 Java thread states: `NEW`, `RUNNABLE`, `TIMED_WAITING`, `BLOCKED`, `WAITING`, `TERMINATED` | [ThreadLifecycleDemo.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/concurrency/ThreadLifecycleDemo.java) |
| **Advantages & Issues** | Interactive analysis of responsiveness and throughput vs race conditions, deadlocks, and starvation | [ThreadLifecycleDemo.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/concurrency/ThreadLifecycleDemo.java) |
| **Simple Thread Program** | Two canonical approaches: 1) Extending `Thread` (`HeartRateMonitorThread`), 2) Implementing `Runnable` (`OxygenSensorWorker`) | [VitalSignsMonitor.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/concurrency/VitalSignsMonitor.java) |
| **Thread Synchronization** | Mutual exclusion via `synchronized` methods, fine-grained `synchronized(lock)` blocks, and inter-thread coordination via `wait()`, `notify()`, `notifyAll()` | [BedAllocationManager.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/concurrency/BedAllocationManager.java) |
| **Introduction to AWT Programming** | AWT container hierarchy: `Frame`, `Panel`, `Label`, `TextField`, `Button`, `Graphics`, AWT Color & Font | [HospitalApplet.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/gui/HospitalApplet.java) |
| **Layout & Component Managers** | `BorderLayout`, `FlowLayout`, `GridLayout`, `GridBagLayout`, `CardLayout` demonstrated across GUI and Applet | [HospitalGUI.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/gui/HospitalGUI.java) |
| **Event Handling** | `ActionListener`, `WindowListener`, `WindowAdapter`, `ItemListener`, anonymous inner class event handlers | [HospitalGUI.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/gui/HospitalGUI.java) |
| **Applet Class, Life Cycle & HTML Params** | Complete canonical implementation of Applet life-cycle: `init()`, `start()`, `paint()`, `stop()`, `destroy()`, reading HTML parameters via `<param>` tags | [HospitalApplet.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/gui/HospitalApplet.java), [hospital_applet.html](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/web/hospital_applet.html) |
| **Swing Components & Programs** | Full-fledged modern application utilizing `JFrame`, `JPanel`, `JButton`, `JLabel`, `JTextField`, `JTextArea`, `JTable`, `JComboBox`, `JScrollPane`, `JMenuBar`, `JMenu`, `JMenuItem`, `JTabbedPane`, `JOptionPane` | [HospitalGUI.java](file:///C:/Users/Utkarsh/OneDrive/Desktop/Hospital%20Management%20System/src/hospital/gui/HospitalGUI.java) |

---

## 🚀 How to Run

### 1. Launch Swing GUI (Default Modern UI)
Double-click `run_gui.bat` or run in terminal:
```bash
java -cp bin hospital.Main --gui
```

### 2. Launch Interactive Console Application (CLI Mode)
Double-click `run_console.bat` or run in terminal:
```bash
java -cp bin hospital.Main --console
```

### 3. Run Automated Syllabus Verification Suite
Double-click `run_tests.bat` or run in terminal:
```bash
java -cp bin hospital.Main --test
```

### 4. Recompiling from Source
```bash
javac -d bin "@sources.txt"
```

---

## 📁 Project Directory Structure
```
Hospital Management System/
├── bin/                          # Compiled bytecode (.class files)
├── data/                         # Persistent CSV, binary, and serialized files
│   ├── patients.txt
│   ├── doctors.txt
│   ├── appointments.txt
│   ├── rooms.txt
│   └── bills.txt
├── src/
│   └── hospital/
│       ├── Main.java             # Unified application entry point
│       ├── HospitalConsoleApp.java # Full CLI with interactive menus
│       ├── concurrency/          # UNIT 5: Multi-threading & Synchronization
│       │   ├── BedAllocationManager.java
│       │   ├── ThreadLifecycleDemo.java
│       │   └── VitalSignsMonitor.java
│       ├── exception/            # UNIT 3: Exception Handling & Custom Hierarchy
│       │   ├── DoctorNotFoundException.java
│       │   ├── HospitalException.java
│       │   ├── InvalidDataException.java
│       │   ├── PatientNotFoundException.java
│       │   └── RoomNotAvailableException.java
│       ├── generic/              # Generics & Bounded Type Parameters
│       │   └── Repository.java
│       ├── gui/                  # UNIT 5: AWT & Swing GUI Architecture
│       │   ├── HospitalApplet.java
│       │   └── HospitalGUI.java
│       ├── interfaces/           # UNIT 2: Interfaces, Default Methods & Constants
│       │   ├── Manageable.java
│       │   ├── Payable.java
│       │   └── Reportable.java
│       ├── io/                   # UNIT 4: IO Streams, Serialization, Pipe Streams
│       │   ├── HospitalIOManager.java
│       │   └── PipeStreamDemo.java
│       ├── model/                # UNIT 1 & 2: OOP Models, Abstract & Inner Classes
│       │   ├── Appointment.java
│       │   ├── Bill.java
│       │   ├── Doctor.java
│       │   ├── HospitalAnalytics.java # 2D Array, Static & Inner Classes
│       │   ├── MedicalRecord.java
│       │   ├── Nurse.java
│       │   ├── Patient.java
│       │   ├── Person.java       # Abstract Base Class
│       │   └── Room.java
│       ├── reflection/           # UNIT 1: JVM & Bytecode Reflection API
│       │   └── BytecodeReflectionDemo.java
│       ├── service/              # Business Logic & CRUD Operations
│       │   ├── AppointmentService.java
│       │   ├── BillingService.java
│       │   ├── DoctorService.java
│       │   ├── PatientService.java
│       │   └── RoomService.java
│       └── util/                 # Static Helpers, Formatting & File IO
│           ├── DateUtils.java
│           ├── FileHandler.java
│           └── IDGenerator.java
├── web/
│   └── hospital_applet.html      # UNIT 5: Applet HTML Parameter Embedding
├── sources.txt                   # Compilation file list
├── run_gui.bat                   # 1-Click GUI Runner
├── run_console.bat               # 1-Click CLI Runner
├── run_tests.bat                 # 1-Click Test Suite Runner
└── README.md                     # Comprehensive Syllabus & Architecture Guide
```
