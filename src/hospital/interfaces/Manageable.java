package hospital.interfaces;

/**
 * Interface: Manageable
 * Demonstrates: Interface concept, abstract methods, default methods
 * Syllabus Topic: Interfaces in Java
 */
public interface Manageable<T> {
    void add(T item);
    void remove(String id);
    T findById(String id);
    void update(T item);
    void displayAll();
}
