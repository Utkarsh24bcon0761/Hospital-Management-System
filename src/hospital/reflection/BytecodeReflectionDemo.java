package hospital.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * BytecodeReflectionDemo - Demonstrates Syllabus Unit 1:
 * "Java virtual machine, Reflection byte codes, Byte code interpretation"
 *
 * This class inspects Java bytecode at runtime using the Java Reflection API:
 * - Dynamically loads compiled bytecode (.class files)
 * - Inspects class metadata: modifiers, superclasses, interfaces
 * - Lists constructors, fields (with access modifiers), and methods
 * - Dynamically invokes methods at runtime without compile-time binding
 */
public class BytecodeReflectionDemo {

    public static void inspectClass(String className) {
        System.out.println("\n==============================================================");
        System.out.println("   BYTECODE INSPECTION (JVM & REFLECTION): " + className);
        System.out.println("==============================================================");

        try {
            // 1. Loading bytecode into JVM ClassLoader
            Class<?> clazz = Class.forName(className);

            System.out.println("Class Name       : " + clazz.getName());
            System.out.println("Simple Name      : " + clazz.getSimpleName());
            System.out.println("Package          : " + (clazz.getPackage() != null ? clazz.getPackage().getName() : "default"));
            System.out.println("Superclass       : " + (clazz.getSuperclass() != null ? clazz.getSuperclass().getName() : "None"));
            System.out.println("Modifiers        : " + Modifier.toString(clazz.getModifiers()));

            // 2. Implemented Interfaces
            Class<?>[] interfaces = clazz.getInterfaces();
            System.out.print("Interfaces (" + interfaces.length + ")  : ");
            if (interfaces.length == 0) {
                System.out.println("None");
            } else {
                for (Class<?> iface : interfaces) {
                    System.out.print(iface.getSimpleName() + " ");
                }
                System.out.println();
            }

            // 3. Constructors in Bytecode
            Constructor<?>[] constructors = clazz.getDeclaredConstructors();
            System.out.println("\nConstructors (" + constructors.length + "):");
            for (Constructor<?> c : constructors) {
                System.out.println("  • " + Modifier.toString(c.getModifiers()) + " " + c.getName() + "(" + formatParams(c.getParameterTypes()) + ")");
            }

            // 4. Declared Fields (Encapsulated state in bytecode)
            Field[] fields = clazz.getDeclaredFields();
            System.out.println("\nDeclared Fields (" + fields.length + "):");
            for (Field f : fields) {
                System.out.println("  • " + Modifier.toString(f.getModifiers()) + " " + f.getType().getSimpleName() + " " + f.getName());
            }

            // 5. Declared Methods
            Method[] methods = clazz.getDeclaredMethods();
            System.out.println("\nDeclared Methods (" + methods.length + "):");
            for (Method m : methods) {
                System.out.println("  • " + Modifier.toString(m.getModifiers()) + " "
                        + m.getReturnType().getSimpleName() + " "
                        + m.getName() + "(" + formatParams(m.getParameterTypes()) + ")");
            }

        } catch (ClassNotFoundException e) {
            System.err.println("[ERROR] Bytecode not found for class: " + className);
        }
    }

    private static String formatParams(Class<?>[] params) {
        if (params.length == 0) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < params.length; i++) {
            sb.append(params[i].getSimpleName());
            if (i < params.length - 1) sb.append(", ");
        }
        return sb.toString();
    }

    /**
     * Demonstrates dynamic invocation of methods via reflection
     */
    public static void demonstrateDynamicInvocation() {
        System.out.println("\n--- Dynamic Method Invocation via Reflection ---");
        try {
            Class<?> patientClass = Class.forName("hospital.model.Patient");
            Object patientObj = patientClass.getDeclaredConstructor().newInstance();

            // Set name dynamically
            Method setNameMethod = patientClass.getMethod("setName", String.class);
            setNameMethod.invoke(patientObj, "Ramesh Kumar (Dynamic)");

            // Invoke getRole
            Method getRoleMethod = patientClass.getMethod("getRole");
            Object role = getRoleMethod.invoke(patientObj);

            // Invoke getName
            Method getNameMethod = patientClass.getMethod("getName");
            Object name = getNameMethod.invoke(patientObj);

            System.out.println("Dynamically Created Object Role: " + role);
            System.out.println("Dynamically Created Object Name: " + name);
            System.out.println("[INFO] Reflection and Bytecode Interpretation test PASSED.");

        } catch (Exception e) {
            System.err.println("[ERROR] Reflection invocation failed: " + e.getMessage());
        }
    }
}
